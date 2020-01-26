package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarGwEvP08Listener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarGwEvP08Listener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarGwEvP08Listener";
        static final int TRANSACTION_onCrBmsEvEnergyCapaChanged = 4;
        static final int TRANSACTION_onCrBmsRealScChgRemTime = 3;
        static final int TRANSACTION_onCrBmsScChgRemTimeICCBDom = 1;
        static final int TRANSACTION_onCrBmsScChgRemTimeICCBEuro = 2;

        private static class Proxy implements IGreenCarGwEvP08Listener {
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

            public void onCrBmsScChgRemTimeICCBDom(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCrBmsScChgRemTimeICCBEuro(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCrBmsRealScChgRemTime(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCrBmsEvEnergyCapaChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGreenCarGwEvP08Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarGwEvP08Listener)) {
                return new Proxy(obj);
            }
            return (IGreenCarGwEvP08Listener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCrBmsScChgRemTimeICCBDom(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCrBmsScChgRemTimeICCBEuro(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCrBmsRealScChgRemTime(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onCrBmsEvEnergyCapaChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCrBmsEvEnergyCapaChanged(int i, int i2) throws RemoteException;

    void onCrBmsRealScChgRemTime(int i, int i2) throws RemoteException;

    void onCrBmsScChgRemTimeICCBDom(int i, int i2) throws RemoteException;

    void onCrBmsScChgRemTimeICCBEuro(int i, int i2) throws RemoteException;
}
