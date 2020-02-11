package com.lge.ivi

import android.os.IBinder
import android.os.IInterface
import android.os.Parcel
import android.util.Log
import java.io.FileDescriptor
import java.lang.IllegalArgumentException
import java.lang.IllegalStateException
import java.util.concurrent.ConcurrentHashMap

class FakeIIVIMessageService : IIVIMessageService {
    override fun disableWatchdog(i: Int) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    val lastMessages = ConcurrentHashMap<Int, IVIMessage>()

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

    override fun registerIVIMessageDispatcher(
        iArr: IntArray?,
        iIVIMessageDispatcher: IIVIMessageDispatcher?,
        str: String?
    ) {
        System.err.println("Register listener i: $iArr s: $str l: $iIVIMessageDispatcher")
    }

    override fun registerIVIMessageReadyListener(iIVIMessageReadyListener: IIVIMessageReadyListener?) {
    }

    private val objectsReceived = ArrayList<IVIMessage>()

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

    override fun sendObjects(list: MutableList<Any?>?) {

    }

    override fun sendRaw(i: Int, bArr: ByteArray?) {
        val msg = IVIMessageFactory.getInstance(i)
        if (bArr != null) {
            check(msg.parse(bArr, bArr.size)) { "Unable to parse raw message!" }
        }
        synchronized(objectsReceived) {
            objectsReceived.add(msg)
        }
    }

    override fun unregisterIVIMessageDispatcher(
        iIVIMessageDispatcher: IIVIMessageDispatcher?,
        str: String?
    ) {
        System.err.println("Unregister listener $str l $iIVIMessageDispatcher")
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
}