package com.lge.ivi

import android.os.IBinder
import android.os.IInterface
import android.os.Parcel
import android.os.RemoteException
import com.lge.ivi.message.GwEvP05
import com.lge.ivi.message.PeriodicAvnStatus
import java.io.FileDescriptor
import java.util.concurrent.ConcurrentHashMap

class FakeIIVIMessageService : IIVIMessageService {
    override fun disableWatchdog(i: Int) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    val lastMessages = ConcurrentHashMap<Int, IVIMessage>()

    var fakeDispatcher : Thread? = null

    fun putMessage(i: Int, msg: IVIMessage) {
        lastMessages[i] = msg
    }

    override fun getLastMessage(i: Int): IVIMessage {
        check(lastMessages.containsKey(i)) { "No IVIMessage message for id $i" }
        return lastMessages[i]!!
    }

    override fun isIVIMessageReady(): Boolean {
       return true
    }

    val listenerMap = HashMap<String, IIVIMessageDispatcher>()
    val subscriptionMap = HashMap<String, ArrayList<Int>>()

    override fun registerIVIMessageDispatcher(
        iArr: IntArray?,
        iIVIMessageDispatcher: IIVIMessageDispatcher?,
        str: String?
    ) {
        check(iArr != null && iIVIMessageDispatcher != null && str != null) {"Invalid arguments!"}
        System.err.println("Registered listener for ${iArr[0]} and others of type $str")
        listenerMap[str] = iIVIMessageDispatcher!!
        subscriptionMap[str] = ArrayList()
        for (i in iArr) {
            subscriptionMap[str]?.add(i)
        }

        // Fake some messages for testing purposes.
        if (fakeDispatcher == null) {
            fakeDispatcher = Thread {
                var sleepTime = 0
                while (listenerMap.isNotEmpty() && sleepTime < 120) {
                    Thread.sleep(1000)
                    sleepTime+=1
                }
                if (listenerMap.isNotEmpty()) {
                    val gwEvP05 = GwEvP05()
                    gwEvP05.loadDefaults()
                    gwEvP05.crVcuDistEmptyKm = 1233

                    testDispatchIVIMessage(gwEvP05.messageID, gwEvP05.compose())

                    val periodicAvnStatus = PeriodicAvnStatus()
                    periodicAvnStatus.speed = 55
                    periodicAvnStatus.battVoltagAd = 2634

                    testDispatchIVIMessage(periodicAvnStatus.messageID, periodicAvnStatus.compose())
                }
            }
            fakeDispatcher!!.start()
        }
    }

    @Throws(RemoteException::class)
    fun testDispatchIVIMessage(input: Int, bArr: ByteArray?, failIfNoListener : Boolean = true) {
        var found = false
        for (entry in subscriptionMap.entries) {
            for (i in entry.value) {
                if (input == i) {
                    val disp = listenerMap[entry.key]!!
                    disp.dispatchIVIMessage(input, bArr)
                    found = true
                }
            }
        }
        if (!found) {
            if (failIfNoListener) {
                throw IllegalArgumentException("No listener for $input, have $subscriptionMap")
            }
            System.err.println("WARNING NO LISTENER FOR $input")
        }
    }

    override fun registerIVIMessageReadyListener(iIVIMessageReadyListener: IIVIMessageReadyListener?) {
    }

    private val objectsReceived = ArrayList<IVIMessage>()
    private val rawMessagesReceived = ArrayList<Int>()

    override fun sendObject(iVIMessage: IVIMessage?) {
        requireNotNull(iVIMessage) { "Null message not allowed!" }
        synchronized(objectsReceived) {
            objectsReceived.add(iVIMessage)
        }
    }

    fun getReievedObjects() : List<IVIMessage> {
        synchronized(objectsReceived) {
            return ArrayList<IVIMessage>(objectsReceived)
        }
    }

    fun getRawMessages() : List<Int> {
        synchronized(rawMessagesReceived) {
            return ArrayList<Int>(rawMessagesReceived)
        }
    }

    override fun sendObjects(list: MutableList<Any?>?) {

    }

    override fun sendRaw(i: Int, bArr: ByteArray?) {
        val msg = IVIMessageFactory.getInstance(i)
        if (msg == null) {
            rawMessagesReceived.add(i)
            check(bArr == null || bArr.isEmpty()) { "Expect empty data array?" }
        } else {
            if (bArr != null) {
                check(msg.parse(bArr, bArr.size)) { "Unable to parse raw message!" }
            }
            synchronized(objectsReceived) {
                objectsReceived.add(msg)
            }
        }
    }

    override fun unregisterIVIMessageDispatcher(
        iIVIMessageDispatcher: IIVIMessageDispatcher?,
        str: String?
    ) {
        check(str != null) {"Invalid arguments!"}
        System.err.println("Unregister listener for $str")
        listenerMap.remove(str)
        subscriptionMap.remove(str)
    }

    override fun unregisterIVIMessageReadyListener(iIVIMessageReadyListener: IIVIMessageReadyListener?) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun asBinder(): IBinder {
        return object : IBinder{
            override fun isBinderAlive(): Boolean {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }

            override fun linkToDeath(recipient: IBinder.DeathRecipient, flags: Int) {

            }

            override fun queryLocalInterface(descriptor: String): IInterface? {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }

            override fun transact(code: Int, data: Parcel, reply: Parcel?, flags: Int): Boolean {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }

            override fun dumpAsync(fd: FileDescriptor, args: Array<String>?) {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }

            override fun dump(fd: FileDescriptor, args: Array<String>?) {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }

            override fun unlinkToDeath(recipient: IBinder.DeathRecipient, flags: Int): Boolean {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }

            override fun pingBinder(): Boolean {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }

            override fun getInterfaceDescriptor(): String? {
                TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
            }
        }
    }

    fun clearMessages() {
        this.objectsReceived.clear()
        this.rawMessagesReceived.clear()
    }
}