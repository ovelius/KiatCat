package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IChargeReservationListener extends IInterface {

    public static abstract class Stub extends Binder implements IChargeReservationListener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IChargeReservationListener";
        static final int TRANSACTION_onEVProgCharSet1Changed = 57;
        static final int TRANSACTION_onEVProgCharSet1FriChanged = 55;
        static final int TRANSACTION_onEVProgCharSet1MonChanged = 51;
        static final int TRANSACTION_onEVProgCharSet1SatChanged = 56;
        static final int TRANSACTION_onEVProgCharSet1StartHourChanged = 45;
        static final int TRANSACTION_onEVProgCharSet1StartMinChanged = 44;
        static final int TRANSACTION_onEVProgCharSet1StopDataChanged = 48;
        static final int TRANSACTION_onEVProgCharSet1StopHourChanged = 47;
        static final int TRANSACTION_onEVProgCharSet1StopMinChanged = 46;
        static final int TRANSACTION_onEVProgCharSet1StopOptChanged = 49;
        static final int TRANSACTION_onEVProgCharSet1SunChanged = 50;
        static final int TRANSACTION_onEVProgCharSet1ThuChanged = 54;
        static final int TRANSACTION_onEVProgCharSet1TueChanged = 52;
        static final int TRANSACTION_onEVProgCharSet1WedChanged = 53;
        static final int TRANSACTION_onEVProgCharSet2Changed = 71;
        static final int TRANSACTION_onEVProgCharSet2FriChanged = 69;
        static final int TRANSACTION_onEVProgCharSet2MonChanged = 65;
        static final int TRANSACTION_onEVProgCharSet2SatChanged = 70;
        static final int TRANSACTION_onEVProgCharSet2StartHourChanged = 59;
        static final int TRANSACTION_onEVProgCharSet2StartMinChanged = 58;
        static final int TRANSACTION_onEVProgCharSet2StopDataChanged = 62;
        static final int TRANSACTION_onEVProgCharSet2StopHourChanged = 61;
        static final int TRANSACTION_onEVProgCharSet2StopMinChanged = 60;
        static final int TRANSACTION_onEVProgCharSet2StopOptChanged = 63;
        static final int TRANSACTION_onEVProgCharSet2SunChanged = 64;
        static final int TRANSACTION_onEVProgCharSet2ThuChanged = 68;
        static final int TRANSACTION_onEVProgCharSet2TueChanged = 66;
        static final int TRANSACTION_onEVProgCharSet2WedChanged = 67;
        static final int TRANSACTION_onProgCharSet1Changed = 16;
        static final int TRANSACTION_onProgCharSet1FriChanged = 14;
        static final int TRANSACTION_onProgCharSet1ModeChanged = 17;
        static final int TRANSACTION_onProgCharSet1MonChanged = 10;
        static final int TRANSACTION_onProgCharSet1SatChanged = 15;
        static final int TRANSACTION_onProgCharSet1StartHourChanged = 2;
        static final int TRANSACTION_onProgCharSet1StartMinChanged = 1;
        static final int TRANSACTION_onProgCharSet1StopDataChanged = 5;
        static final int TRANSACTION_onProgCharSet1StopHourChanged = 4;
        static final int TRANSACTION_onProgCharSet1StopMinChanged = 3;
        static final int TRANSACTION_onProgCharSet1StopOptChanged = 6;
        static final int TRANSACTION_onProgCharSet1SunChanged = 9;
        static final int TRANSACTION_onProgCharSet1ThuChanged = 13;
        static final int TRANSACTION_onProgCharSet1TueChanged = 11;
        static final int TRANSACTION_onProgCharSet1WedChanged = 12;
        static final int TRANSACTION_onProgCharSet4Changed = 7;
        static final int TRANSACTION_onProgCharSet4MonChanged = 8;
        static final int TRANSACTION_onProgConSet1Changed = 25;
        static final int TRANSACTION_onProgConSet1FriChanged = 23;
        static final int TRANSACTION_onProgConSet1MonChanged = 19;
        static final int TRANSACTION_onProgConSet1SatChanged = 24;
        static final int TRANSACTION_onProgConSet1StartHourChanged = 27;
        static final int TRANSACTION_onProgConSet1StartMinChanged = 26;
        static final int TRANSACTION_onProgConSet1SunChanged = 18;
        static final int TRANSACTION_onProgConSet1ThuChanged = 22;
        static final int TRANSACTION_onProgConSet1TueChanged = 20;
        static final int TRANSACTION_onProgConSet1WedChanged = 21;
        static final int TRANSACTION_onProgConSet2Changed = 38;
        static final int TRANSACTION_onProgConSet2FriChanged = 36;
        static final int TRANSACTION_onProgConSet2MonChanged = 32;
        static final int TRANSACTION_onProgConSet2SatChanged = 37;
        static final int TRANSACTION_onProgConSet2StartHourChanged = 40;
        static final int TRANSACTION_onProgConSet2StartMinChanged = 39;
        static final int TRANSACTION_onProgConSet2SunChanged = 31;
        static final int TRANSACTION_onProgConSet2ThuChanged = 35;
        static final int TRANSACTION_onProgConSet2TueChanged = 33;
        static final int TRANSACTION_onProgConSet2WedChanged = 34;
        static final int TRANSACTION_onTmuDefrostCtr1Changed = 29;
        static final int TRANSACTION_onTmuDefrostCtr2Changed = 42;
        static final int TRANSACTION_onTmuTempMd1Changed = 28;
        static final int TRANSACTION_onTmuTempMd2Changed = 41;
        static final int TRANSACTION_onTmuTempSet1Changed = 30;
        static final int TRANSACTION_onTmuTempSet2Changed = 43;

        private static class Proxy implements IChargeReservationListener {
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

            public void onProgCharSet1StartMinChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1StartHourChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1StopMinChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1StopHourChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1StopDataChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1StopOptChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet4Changed(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet4MonChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1SunChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1MonChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1TueChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1WedChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgCharSet1ThuChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1FriChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgCharSet1SatChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1Changed(int oldValue, int newValue) throws RemoteException {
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

            public void onProgCharSet1ModeChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1SunChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(18, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1MonChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(19, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1TueChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(20, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1WedChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(21, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1ThuChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(22, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1FriChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(23, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1SatChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(24, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(25, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1StartMinChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(26, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet1StartHourChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(27, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onTmuTempMd1Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(28, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onTmuDefrostCtr1Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(29, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onTmuTempSet1Changed(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(30, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2SunChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(31, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2MonChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(32, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2TueChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(33, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2WedChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(34, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2ThuChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(35, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2FriChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(36, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2SatChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(37, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(38, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2StartMinChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(39, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onProgConSet2StartHourChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(40, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onTmuTempMd2Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(41, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onTmuDefrostCtr2Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(42, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onTmuTempSet2Changed(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(43, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1StartMinChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(44, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1StartHourChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(45, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1StopMinChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(46, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1StopHourChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(47, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1StopDataChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(48, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1StopOptChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(49, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1SunChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(50, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1MonChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(51, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1TueChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(52, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1WedChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(53, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1ThuChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(54, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1FriChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(55, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1SatChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(56, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet1Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(57, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2StartMinChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(58, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2StartHourChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(59, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2StopMinChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(60, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2StopHourChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(61, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2StopDataChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(62, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2StopOptChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(63, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2SunChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(64, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2MonChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(65, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2TueChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(66, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2WedChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(67, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2ThuChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(68, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2FriChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(69, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2SatChanged(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(70, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onEVProgCharSet2Changed(int oldValue, int newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldValue);
                    _data.writeInt(newValue);
                    this.mRemote.transact(71, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IChargeReservationListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IChargeReservationListener)) {
                return new Proxy(obj);
            }
            return (IChargeReservationListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1StartMinChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1StartHourChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1StopMinChanged(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1StopHourChanged(data.readInt(), data.readInt());
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1StopDataChanged(data.readInt(), data.readInt());
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1StopOptChanged(data.readInt(), data.readInt());
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet4Changed(data.readInt(), data.readInt());
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet4MonChanged(data.readInt(), data.readInt());
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1SunChanged(data.readInt(), data.readInt());
                    return true;
                case 10:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1MonChanged(data.readInt(), data.readInt());
                    return true;
                case 11:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1TueChanged(data.readInt(), data.readInt());
                    return true;
                case 12:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1WedChanged(data.readInt(), data.readInt());
                    return true;
                case 13:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1ThuChanged(data.readInt(), data.readInt());
                    return true;
                case 14:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1FriChanged(data.readInt(), data.readInt());
                    return true;
                case 15:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1SatChanged(data.readInt(), data.readInt());
                    return true;
                case 16:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1Changed(data.readInt(), data.readInt());
                    return true;
                case 17:
                    data.enforceInterface(DESCRIPTOR);
                    onProgCharSet1ModeChanged(data.readInt(), data.readInt());
                    return true;
                case 18:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1SunChanged(data.readInt(), data.readInt());
                    return true;
                case 19:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1MonChanged(data.readInt(), data.readInt());
                    return true;
                case 20:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1TueChanged(data.readInt(), data.readInt());
                    return true;
                case 21:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1WedChanged(data.readInt(), data.readInt());
                    return true;
                case 22:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1ThuChanged(data.readInt(), data.readInt());
                    return true;
                case 23:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1FriChanged(data.readInt(), data.readInt());
                    return true;
                case 24:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1SatChanged(data.readInt(), data.readInt());
                    return true;
                case 25:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1Changed(data.readInt(), data.readInt());
                    return true;
                case 26:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1StartMinChanged(data.readInt(), data.readInt());
                    return true;
                case 27:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet1StartHourChanged(data.readInt(), data.readInt());
                    return true;
                case 28:
                    data.enforceInterface(DESCRIPTOR);
                    onTmuTempMd1Changed(data.readInt(), data.readInt());
                    return true;
                case 29:
                    data.enforceInterface(DESCRIPTOR);
                    onTmuDefrostCtr1Changed(data.readInt(), data.readInt());
                    return true;
                case 30:
                    data.enforceInterface(DESCRIPTOR);
                    onTmuTempSet1Changed(data.readFloat(), data.readFloat());
                    return true;
                case 31:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2SunChanged(data.readInt(), data.readInt());
                    return true;
                case 32:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2MonChanged(data.readInt(), data.readInt());
                    return true;
                case 33:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2TueChanged(data.readInt(), data.readInt());
                    return true;
                case 34:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2WedChanged(data.readInt(), data.readInt());
                    return true;
                case 35:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2ThuChanged(data.readInt(), data.readInt());
                    return true;
                case 36:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2FriChanged(data.readInt(), data.readInt());
                    return true;
                case 37:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2SatChanged(data.readInt(), data.readInt());
                    return true;
                case 38:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2Changed(data.readInt(), data.readInt());
                    return true;
                case 39:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2StartMinChanged(data.readInt(), data.readInt());
                    return true;
                case 40:
                    data.enforceInterface(DESCRIPTOR);
                    onProgConSet2StartHourChanged(data.readInt(), data.readInt());
                    return true;
                case 41:
                    data.enforceInterface(DESCRIPTOR);
                    onTmuTempMd2Changed(data.readInt(), data.readInt());
                    return true;
                case 42:
                    data.enforceInterface(DESCRIPTOR);
                    onTmuDefrostCtr2Changed(data.readInt(), data.readInt());
                    return true;
                case 43:
                    data.enforceInterface(DESCRIPTOR);
                    onTmuTempSet2Changed(data.readFloat(), data.readFloat());
                    return true;
                case 44:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1StartMinChanged(data.readInt(), data.readInt());
                    return true;
                case 45:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1StartHourChanged(data.readInt(), data.readInt());
                    return true;
                case 46:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1StopMinChanged(data.readInt(), data.readInt());
                    return true;
                case 47:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1StopHourChanged(data.readInt(), data.readInt());
                    return true;
                case 48:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1StopDataChanged(data.readInt(), data.readInt());
                    return true;
                case 49:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1StopOptChanged(data.readInt(), data.readInt());
                    return true;
                case 50:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1SunChanged(data.readInt(), data.readInt());
                    return true;
                case 51:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1MonChanged(data.readInt(), data.readInt());
                    return true;
                case 52:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1TueChanged(data.readInt(), data.readInt());
                    return true;
                case 53:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1WedChanged(data.readInt(), data.readInt());
                    return true;
                case 54:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1ThuChanged(data.readInt(), data.readInt());
                    return true;
                case 55:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1FriChanged(data.readInt(), data.readInt());
                    return true;
                case 56:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1SatChanged(data.readInt(), data.readInt());
                    return true;
                case 57:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet1Changed(data.readInt(), data.readInt());
                    return true;
                case 58:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2StartMinChanged(data.readInt(), data.readInt());
                    return true;
                case 59:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2StartHourChanged(data.readInt(), data.readInt());
                    return true;
                case 60:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2StopMinChanged(data.readInt(), data.readInt());
                    return true;
                case 61:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2StopHourChanged(data.readInt(), data.readInt());
                    return true;
                case 62:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2StopDataChanged(data.readInt(), data.readInt());
                    return true;
                case 63:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2StopOptChanged(data.readInt(), data.readInt());
                    return true;
                case 64:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2SunChanged(data.readInt(), data.readInt());
                    return true;
                case 65:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2MonChanged(data.readInt(), data.readInt());
                    return true;
                case 66:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2TueChanged(data.readInt(), data.readInt());
                    return true;
                case 67:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2WedChanged(data.readInt(), data.readInt());
                    return true;
                case 68:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2ThuChanged(data.readInt(), data.readInt());
                    return true;
                case 69:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2FriChanged(data.readInt(), data.readInt());
                    return true;
                case 70:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2SatChanged(data.readInt(), data.readInt());
                    return true;
                case 71:
                    data.enforceInterface(DESCRIPTOR);
                    onEVProgCharSet2Changed(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onEVProgCharSet1Changed(int i, int i2) throws RemoteException;

    void onEVProgCharSet1FriChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1MonChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1SatChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1StartHourChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1StartMinChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1StopDataChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1StopHourChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1StopMinChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1StopOptChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1SunChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1ThuChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1TueChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet1WedChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2Changed(int i, int i2) throws RemoteException;

    void onEVProgCharSet2FriChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2MonChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2SatChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2StartHourChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2StartMinChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2StopDataChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2StopHourChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2StopMinChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2StopOptChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2SunChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2ThuChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2TueChanged(int i, int i2) throws RemoteException;

    void onEVProgCharSet2WedChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1Changed(int i, int i2) throws RemoteException;

    void onProgCharSet1FriChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1ModeChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1MonChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1SatChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1StartHourChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1StartMinChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1StopDataChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1StopHourChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1StopMinChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1StopOptChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1SunChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1ThuChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1TueChanged(int i, int i2) throws RemoteException;

    void onProgCharSet1WedChanged(int i, int i2) throws RemoteException;

    void onProgCharSet4Changed(int i, int i2) throws RemoteException;

    void onProgCharSet4MonChanged(int i, int i2) throws RemoteException;

    void onProgConSet1Changed(int i, int i2) throws RemoteException;

    void onProgConSet1FriChanged(int i, int i2) throws RemoteException;

    void onProgConSet1MonChanged(int i, int i2) throws RemoteException;

    void onProgConSet1SatChanged(int i, int i2) throws RemoteException;

    void onProgConSet1StartHourChanged(int i, int i2) throws RemoteException;

    void onProgConSet1StartMinChanged(int i, int i2) throws RemoteException;

    void onProgConSet1SunChanged(int i, int i2) throws RemoteException;

    void onProgConSet1ThuChanged(int i, int i2) throws RemoteException;

    void onProgConSet1TueChanged(int i, int i2) throws RemoteException;

    void onProgConSet1WedChanged(int i, int i2) throws RemoteException;

    void onProgConSet2Changed(int i, int i2) throws RemoteException;

    void onProgConSet2FriChanged(int i, int i2) throws RemoteException;

    void onProgConSet2MonChanged(int i, int i2) throws RemoteException;

    void onProgConSet2SatChanged(int i, int i2) throws RemoteException;

    void onProgConSet2StartHourChanged(int i, int i2) throws RemoteException;

    void onProgConSet2StartMinChanged(int i, int i2) throws RemoteException;

    void onProgConSet2SunChanged(int i, int i2) throws RemoteException;

    void onProgConSet2ThuChanged(int i, int i2) throws RemoteException;

    void onProgConSet2TueChanged(int i, int i2) throws RemoteException;

    void onProgConSet2WedChanged(int i, int i2) throws RemoteException;

    void onTmuDefrostCtr1Changed(int i, int i2) throws RemoteException;

    void onTmuDefrostCtr2Changed(int i, int i2) throws RemoteException;

    void onTmuTempMd1Changed(int i, int i2) throws RemoteException;

    void onTmuTempMd2Changed(int i, int i2) throws RemoteException;

    void onTmuTempSet1Changed(float f, float f2) throws RemoteException;

    void onTmuTempSet2Changed(float f, float f2) throws RemoteException;
}
