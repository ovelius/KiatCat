package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.lge.ivi.IVIMessage;

public interface IGreenCarIVIMessageListener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarIVIMessageListener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarIVIMessageListener";
        static final int TRANSACTION_onHuEvP01Changed = 1;
        static final int TRANSACTION_onHuEvP02Changed = 2;
        static final int TRANSACTION_onHuGwE00Changed = 3;
        static final int TRANSACTION_onHuPhevP00Changed = 4;

        private static class Proxy implements IGreenCarIVIMessageListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            public void onHuEvP01Changed(IVIMessage message) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (message != null) {
                        _data.writeInt(1);
                        message.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHuEvP02Changed(IVIMessage message) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (message != null) {
                        _data.writeInt(1);
                        message.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHuGwE00Changed(IVIMessage message) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (message != null) {
                        _data.writeInt(1);
                        message.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHuPhevP00Changed(IVIMessage message) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (message != null) {
                        _data.writeInt(1);
                        message.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGreenCarIVIMessageListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarIVIMessageListener)) {
                return new Proxy(obj);
            }
            return (IGreenCarIVIMessageListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            IVIMessage _arg0;
            IVIMessage _arg02;
            IVIMessage _arg03;
            IVIMessage _arg04;
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg04 = (IVIMessage) IVIMessage.CREATOR.createFromParcel(data);
                    } else {
                        _arg04 = null;
                    }
                    onHuEvP01Changed(_arg04);
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg03 = (IVIMessage) IVIMessage.CREATOR.createFromParcel(data);
                    } else {
                        _arg03 = null;
                    }
                    onHuEvP02Changed(_arg03);
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg02 = (IVIMessage) IVIMessage.CREATOR.createFromParcel(data);
                    } else {
                        _arg02 = null;
                    }
                    onHuGwE00Changed(_arg02);
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg0 = (IVIMessage) IVIMessage.CREATOR.createFromParcel(data);
                    } else {
                        _arg0 = null;
                    }
                    onHuPhevP00Changed(_arg0);
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onHuEvP01Changed(IVIMessage iVIMessage) throws RemoteException;

    void onHuEvP02Changed(IVIMessage iVIMessage) throws RemoteException;

    void onHuGwE00Changed(IVIMessage iVIMessage) throws RemoteException;

    void onHuPhevP00Changed(IVIMessage iVIMessage) throws RemoteException;
}
