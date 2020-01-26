package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarGwEvP07Listener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarGwEvP07Listener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarGwEvP07Listener";
        static final int TRANSACTION_onCfEvDepartSet1DefrostCtrChanged = 8;
        static final int TRANSACTION_onCfEvDepartSet1EnableChanged = 3;
        static final int TRANSACTION_onCfEvDepartSet1PreCondSetChanged = 7;
        static final int TRANSACTION_onCfEvDepartSet1TempUnitChanged = 5;
        static final int TRANSACTION_onCfEvDepartSet1WeekChanged = 4;
        static final int TRANSACTION_onCfEvDepartSet2DefrostCtrChanged = 16;
        static final int TRANSACTION_onCfEvDepartSet2EnableChanged = 11;
        static final int TRANSACTION_onCfEvDepartSet2PreCondSetChanged = 15;
        static final int TRANSACTION_onCfEvDepartSet2TempUnitChanged = 13;
        static final int TRANSACTION_onCfEvDepartSet2WeekChanged = 12;
        static final int TRANSACTION_onCrEvDepartSet1HourChanged = 2;
        static final int TRANSACTION_onCrEvDepartSet1MinChanged = 1;
        static final int TRANSACTION_onCrEvDepartSet1TempSetChanged = 6;
        static final int TRANSACTION_onCrEvDepartSet2HourChanged = 10;
        static final int TRANSACTION_onCrEvDepartSet2MinChanged = 9;
        static final int TRANSACTION_onCrEvDepartSet2TempSetChanged = 14;

        private static class Proxy implements IGreenCarGwEvP07Listener {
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

            public void onCrEvDepartSet1MinChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvDepartSet1HourChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfEvDepartSet1EnableChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfEvDepartSet1WeekChanged(int mWeekSun, int mWeekMon, int mWeekTue, int mWeekWed, int mWeekThu, int mWeekFri, int mWeekSat) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mWeekSun);
                    _data.writeInt(mWeekMon);
                    _data.writeInt(mWeekTue);
                    _data.writeInt(mWeekWed);
                    _data.writeInt(mWeekThu);
                    _data.writeInt(mWeekFri);
                    _data.writeInt(mWeekSat);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCfEvDepartSet1TempUnitChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvDepartSet1TempSetChanged(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCfEvDepartSet1PreCondSetChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfEvDepartSet1DefrostCtrChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvDepartSet2MinChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrEvDepartSet2HourChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfEvDepartSet2EnableChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCfEvDepartSet2WeekChanged(int mWeekSun, int mWeekMon, int mWeekTue, int mWeekWed, int mWeekThu, int mWeekFri, int mWeekSat) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mWeekSun);
                    _data.writeInt(mWeekMon);
                    _data.writeInt(mWeekTue);
                    _data.writeInt(mWeekWed);
                    _data.writeInt(mWeekThu);
                    _data.writeInt(mWeekFri);
                    _data.writeInt(mWeekSat);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCfEvDepartSet2TempUnitChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCrEvDepartSet2TempSetChanged(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCfEvDepartSet2PreCondSetChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onCfEvDepartSet2DefrostCtrChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGreenCarGwEvP07Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarGwEvP07Listener)) {
                return new Proxy(obj);
            }
            return (IGreenCarGwEvP07Listener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvDepartSet1MinChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvDepartSet1HourChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet1EnableChanged(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet1WeekChanged(data.readInt(), data.readInt(), data.readInt(), data.readInt(), data.readInt(), data.readInt(), data.readInt());
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet1TempUnitChanged(data.readInt(), data.readInt());
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvDepartSet1TempSetChanged(data.readFloat(), data.readFloat());
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet1PreCondSetChanged(data.readInt(), data.readInt());
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet1DefrostCtrChanged(data.readInt(), data.readInt());
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvDepartSet2MinChanged(data.readInt(), data.readInt());
                    return true;
                case 10:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvDepartSet2HourChanged(data.readInt(), data.readInt());
                    return true;
                case 11:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet2EnableChanged(data.readInt(), data.readInt());
                    return true;
                case 12:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet2WeekChanged(data.readInt(), data.readInt(), data.readInt(), data.readInt(), data.readInt(), data.readInt(), data.readInt());
                    return true;
                case 13:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet2TempUnitChanged(data.readInt(), data.readInt());
                    return true;
                case 14:
                    data.enforceInterface(DESCRIPTOR);
                    onCrEvDepartSet2TempSetChanged(data.readFloat(), data.readFloat());
                    return true;
                case 15:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet2PreCondSetChanged(data.readInt(), data.readInt());
                    return true;
                case 16:
                    data.enforceInterface(DESCRIPTOR);
                    onCfEvDepartSet2DefrostCtrChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCfEvDepartSet1DefrostCtrChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet1EnableChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet1PreCondSetChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet1TempUnitChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet1WeekChanged(int i, int i2, int i3, int i4, int i5, int i6, int i7) throws RemoteException;

    void onCfEvDepartSet2DefrostCtrChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet2EnableChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet2PreCondSetChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet2TempUnitChanged(int i, int i2) throws RemoteException;

    void onCfEvDepartSet2WeekChanged(int i, int i2, int i3, int i4, int i5, int i6, int i7) throws RemoteException;

    void onCrEvDepartSet1HourChanged(int i, int i2) throws RemoteException;

    void onCrEvDepartSet1MinChanged(int i, int i2) throws RemoteException;

    void onCrEvDepartSet1TempSetChanged(float f, float f2) throws RemoteException;

    void onCrEvDepartSet2HourChanged(int i, int i2) throws RemoteException;

    void onCrEvDepartSet2MinChanged(int i, int i2) throws RemoteException;

    void onCrEvDepartSet2TempSetChanged(float f, float f2) throws RemoteException;
}
