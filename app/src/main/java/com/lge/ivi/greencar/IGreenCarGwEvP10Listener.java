package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarGwEvP10Listener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarGwEvP10Listener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarGwEvP10Listener";
        static final int TRANSACTION_onCfVcuGpsSchedUpdateRqChanged = 7;
        static final int TRANSACTION_onCrBmsWinterModeChanged = 8;
        static final int TRANSACTION_onCrEvSchedChgEndDayChanged = 5;
        static final int TRANSACTION_onCrEvSchedChgEndHrChanged = 4;
        static final int TRANSACTION_onCrEvSchedChgEndMinChanged = 3;
        static final int TRANSACTION_onCrEvSchedChgStDayChanged = 2;
        static final int TRANSACTION_onCrEvSchedChgStHrChanged = 1;
        static final int TRANSACTION_onCrEvSchedChgStMinChanged = 6;
        static final int TRANSACTION_onCrMcuMotPwrAvnKw10Changed = 9;

        private static class Proxy implements IGreenCarGwEvP10Listener {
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

            public void onCrEvSchedChgStHrChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvSchedChgStDayChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvSchedChgEndMinChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvSchedChgEndHrChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvSchedChgEndDayChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCrEvSchedChgStMinChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCfVcuGpsSchedUpdateRqChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCrBmsWinterModeChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCrMcuMotPwrAvnKw10Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGreenCarGwEvP10Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarGwEvP10Listener)) {
                return new Proxy(obj);
            }
            return (IGreenCarGwEvP10Listener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvSchedChgStHrChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvSchedChgStDayChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvSchedChgEndMinChanged(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvSchedChgEndHrChanged(data.readInt(), data.readInt());
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvSchedChgEndDayChanged(data.readInt(), data.readInt());
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvSchedChgStMinChanged(data.readInt(), data.readInt());
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onCfVcuGpsSchedUpdateRqChanged(data.readInt(), data.readInt());
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onCrBmsWinterModeChanged(data.readInt(), data.readInt());
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    onCrMcuMotPwrAvnKw10Changed(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCfVcuGpsSchedUpdateRqChanged(int i, int i2) throws RemoteException;

    void onCrBmsWinterModeChanged(int i, int i2) throws RemoteException;

    void onCrEvSchedChgEndDayChanged(int i, int i2) throws RemoteException;

    void onCrEvSchedChgEndHrChanged(int i, int i2) throws RemoteException;

    void onCrEvSchedChgEndMinChanged(int i, int i2) throws RemoteException;

    void onCrEvSchedChgStDayChanged(int i, int i2) throws RemoteException;

    void onCrEvSchedChgStHrChanged(int i, int i2) throws RemoteException;

    void onCrEvSchedChgStMinChanged(int i, int i2) throws RemoteException;

    void onCrMcuMotPwrAvnKw10Changed(int i, int i2) throws RemoteException;
}
