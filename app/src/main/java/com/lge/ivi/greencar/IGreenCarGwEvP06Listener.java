package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarGwEvP06Listener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarGwEvP06Listener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarGwEvP06Listener";
        static final int TRANSACTION_onCfVcuLowSocAlertChanged = 10;
        static final int TRANSACTION_onCrEvChgCtrModeChanged = 9;
        static final int TRANSACTION_onCrEvEconEndHrWeekDayChanged = 4;
        static final int TRANSACTION_onCrEvEconEndHrWeekEndChanged = 8;
        static final int TRANSACTION_onCrEvEconEndMinWeekDayChanged = 3;
        static final int TRANSACTION_onCrEvEconEndMinWeekEndChanged = 7;
        static final int TRANSACTION_onCrEvEconStHrWeekDayChanged = 2;
        static final int TRANSACTION_onCrEvEconStHrWeekEndChanged = 6;
        static final int TRANSACTION_onCrEvEconStMinWeekDayChanged = 1;
        static final int TRANSACTION_onCrEvEconStMinWeekEndChanged = 5;

        private static class Proxy implements IGreenCarGwEvP06Listener {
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

            public void onCrEvEconStMinWeekDayChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvEconStHrWeekDayChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvEconEndMinWeekDayChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvEconEndHrWeekDayChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvEconStMinWeekEndChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvEconStHrWeekEndChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvEconEndMinWeekEndChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvEconEndHrWeekEndChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvChgCtrModeChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfVcuLowSocAlertChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGreenCarGwEvP06Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarGwEvP06Listener)) {
                return new Proxy(obj);
            }
            return (IGreenCarGwEvP06Listener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconStMinWeekDayChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconStHrWeekDayChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconEndMinWeekDayChanged(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconEndHrWeekDayChanged(data.readInt(), data.readInt());
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconStMinWeekEndChanged(data.readInt(), data.readInt());
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconStHrWeekEndChanged(data.readInt(), data.readInt());
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconEndMinWeekEndChanged(data.readInt(), data.readInt());
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvEconEndHrWeekEndChanged(data.readInt(), data.readInt());
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvChgCtrModeChanged(data.readInt(), data.readInt());
                    return true;
                case 10:
                    data.enforceInterface(DESCRIPTOR);
                    onCfVcuLowSocAlertChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCfVcuLowSocAlertChanged(int i, int i2) throws RemoteException;

    void onCrEvChgCtrModeChanged(int i, int i2) throws RemoteException;

    void onCrEvEconEndHrWeekDayChanged(int i, int i2) throws RemoteException;

    void onCrEvEconEndHrWeekEndChanged(int i, int i2) throws RemoteException;

    void onCrEvEconEndMinWeekDayChanged(int i, int i2) throws RemoteException;

    void onCrEvEconEndMinWeekEndChanged(int i, int i2) throws RemoteException;

    void onCrEvEconStHrWeekDayChanged(int i, int i2) throws RemoteException;

    void onCrEvEconStHrWeekEndChanged(int i, int i2) throws RemoteException;

    void onCrEvEconStMinWeekDayChanged(int i, int i2) throws RemoteException;

    void onCrEvEconStMinWeekEndChanged(int i, int i2) throws RemoteException;
}
