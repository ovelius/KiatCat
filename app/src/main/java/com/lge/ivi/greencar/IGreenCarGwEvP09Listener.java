package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarGwEvP09Listener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarGwEvP09Listener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarGwEvP09Listener";
        static final int TRANSACTION_onCrDatcClimatePowSumWhChanged = 2;
        static final int TRANSACTION_onCrLdcLoadPwrSumChanged = 4;
        static final int TRANSACTION_onCrMcuGenPowerWhChanged = 3;
        static final int TRANSACTION_onCrMcuMotPowerWhChanged = 1;

        private static class Proxy implements IGreenCarGwEvP09Listener {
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

            public void onCrMcuMotPowerWhChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrDatcClimatePowSumWhChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrMcuGenPowerWhChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrLdcLoadPwrSumChanged(int oldValue, int newValue) throws RemoteException {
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

        public static IGreenCarGwEvP09Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarGwEvP09Listener)) {
                return new Proxy(obj);
            }
            return (IGreenCarGwEvP09Listener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCrMcuMotPowerWhChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCrDatcClimatePowSumWhChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCrMcuGenPowerWhChanged(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onCrLdcLoadPwrSumChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCrDatcClimatePowSumWhChanged(int i, int i2) throws RemoteException;

    void onCrLdcLoadPwrSumChanged(int i, int i2) throws RemoteException;

    void onCrMcuGenPowerWhChanged(int i, int i2) throws RemoteException;

    void onCrMcuMotPowerWhChanged(int i, int i2) throws RemoteException;
}
