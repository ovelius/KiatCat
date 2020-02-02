package com.lge.ivi

import android.os.IBinder
import android.os.IInterface
import android.os.Parcel
import java.io.FileDescriptor

class FakeIIVIMessageService : IIVIMessageService {
    override fun disableWatchdog(i: Int) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun getLastMessage(i: Int): IVIMessage {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun isIVIMessageReady(): Boolean {
       return false
    }

    override fun registerIVIMessageDispatcher(
        iArr: IntArray?,
        iIVIMessageDispatcher: IIVIMessageDispatcher?,
        str: String?
    ) {

    }

    override fun registerIVIMessageReadyListener(iIVIMessageReadyListener: IIVIMessageReadyListener?) {
    }

    override fun sendObject(iVIMessage: IVIMessage?) {

    }

    override fun sendObjects(list: MutableList<Any?>?) {

    }

    override fun sendRaw(i: Int, bArr: ByteArray?) {

    }

    override fun unregisterIVIMessageDispatcher(
        iIVIMessageDispatcher: IIVIMessageDispatcher?,
        str: String?
    ) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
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