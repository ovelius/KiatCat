package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IEVEcoInterfaceListener extends IInterface {

    public static abstract class Stub extends Binder implements IEVEcoInterfaceListener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IEVEcoInterfaceListener";
        static final int TRANSACTION_onCfVcuAirconCtrChanged = 16;
        static final int TRANSACTION_onCfVcuAvnDteCalcChanged = 14;
        static final int TRANSACTION_onCrVcuFatcCstChanged = 15;
        static final int TRANSACTION_onDriveModeChanged = 17;
        static final int TRANSACTION_onEVEcoClimateLimitStatusChanged = 12;
        static final int TRANSACTION_onEVNormalClimateLimitStatusChanged = 11;
        static final int TRANSACTION_onEVSEFaultFlagChanged = 13;
        static final int TRANSACTION_onEVSportClimateLimitStatusChanged = 10;
        static final int TRANSACTION_onEcoPotentialEcoChanged = 3;
        static final int TRANSACTION_onEcoPotentialNormalChanged = 2;
        static final int TRANSACTION_onEcoPotentialSportChanged = 1;
        static final int TRANSACTION_onRegenLevelEcoChanged = 8;
        static final int TRANSACTION_onRegenLevelNormalChanged = 7;
        static final int TRANSACTION_onRegenLevelSportChanged = 6;
        static final int TRANSACTION_onSpeedLimitStatuChanged = 5;
        static final int TRANSACTION_onVCUInvalidStatusChanged = 9;
        static final int TRANSACTION_onVehicleMaxSpeedChanged = 4;

        private static class Proxy implements IEVEcoInterfaceListener {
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

            public void onEcoPotentialSportChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onEcoPotentialNormalChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onEcoPotentialEcoChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onVehicleMaxSpeedChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onSpeedLimitStatuChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onRegenLevelSportChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onRegenLevelNormalChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onRegenLevelEcoChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onVCUInvalidStatusChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onEVSportClimateLimitStatusChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onEVNormalClimateLimitStatusChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onEVEcoClimateLimitStatusChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onEVSEFaultFlagChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfVcuAvnDteCalcChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrVcuFatcCstChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfVcuAirconCtrChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onDriveModeChanged(int oldValue, int newValue) throws RemoteException {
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
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IEVEcoInterfaceListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IEVEcoInterfaceListener)) {
                return new Proxy(obj);
            }
            return (IEVEcoInterfaceListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onEcoPotentialSportChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onEcoPotentialNormalChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onEcoPotentialEcoChanged(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onVehicleMaxSpeedChanged(data.readInt(), data.readInt());
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onSpeedLimitStatuChanged(data.readInt(), data.readInt());
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    onRegenLevelSportChanged(data.readInt(), data.readInt());
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onRegenLevelNormalChanged(data.readInt(), data.readInt());
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onRegenLevelEcoChanged(data.readInt(), data.readInt());
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    onVCUInvalidStatusChanged(data.readInt(), data.readInt());
                    return true;
                case 10:
                    data.enforceInterface(DESCRIPTOR);
                    onEVSportClimateLimitStatusChanged(data.readInt(), data.readInt());
                    return true;
                case 11:
                    data.enforceInterface(DESCRIPTOR);
                    onEVNormalClimateLimitStatusChanged(data.readInt(), data.readInt());
                    return true;
                case 12:
                    data.enforceInterface(DESCRIPTOR);
                    onEVEcoClimateLimitStatusChanged(data.readInt(), data.readInt());
                    return true;
                case 13:
                    data.enforceInterface(DESCRIPTOR);
                    onEVSEFaultFlagChanged(data.readInt(), data.readInt());
                    return true;
                case 14:
                    data.enforceInterface(DESCRIPTOR);
                    onCfVcuAvnDteCalcChanged(data.readInt(), data.readInt());
                    return true;
                case 15:
                    data.enforceInterface(DESCRIPTOR);
                    onCrVcuFatcCstChanged(data.readInt(), data.readInt());
                    return true;
                case 16:
                    data.enforceInterface(DESCRIPTOR);
                    onCfVcuAirconCtrChanged(data.readInt(), data.readInt());
                    return true;
                case 17:
                    data.enforceInterface(DESCRIPTOR);
                    onDriveModeChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCfVcuAirconCtrChanged(int i, int i2) throws RemoteException;

    void onCfVcuAvnDteCalcChanged(int i, int i2) throws RemoteException;

    void onCrVcuFatcCstChanged(int i, int i2) throws RemoteException;

    void onDriveModeChanged(int i, int i2) throws RemoteException;

    void onEVEcoClimateLimitStatusChanged(int i, int i2) throws RemoteException;

    void onEVNormalClimateLimitStatusChanged(int i, int i2) throws RemoteException;

    void onEVSEFaultFlagChanged(int i, int i2) throws RemoteException;

    void onEVSportClimateLimitStatusChanged(int i, int i2) throws RemoteException;

    void onEcoPotentialEcoChanged(int i, int i2) throws RemoteException;

    void onEcoPotentialNormalChanged(int i, int i2) throws RemoteException;

    void onEcoPotentialSportChanged(int i, int i2) throws RemoteException;

    void onRegenLevelEcoChanged(int i, int i2) throws RemoteException;

    void onRegenLevelNormalChanged(int i, int i2) throws RemoteException;

    void onRegenLevelSportChanged(int i, int i2) throws RemoteException;

    void onSpeedLimitStatuChanged(int i, int i2) throws RemoteException;

    void onVCUInvalidStatusChanged(int i, int i2) throws RemoteException;

    void onVehicleMaxSpeedChanged(int i, int i2) throws RemoteException;
}
