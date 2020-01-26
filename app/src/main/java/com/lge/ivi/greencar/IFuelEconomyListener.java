package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IFuelEconomyListener extends IInterface {

    public static abstract class Stub extends Binder implements IFuelEconomyListener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IFuelEconomyListener";
        static final int TRANSACTION_onCfCluAvgFclDrvInfo = 8;
        static final int TRANSACTION_onCfCluAvgFclDrvInfoReset = 7;
        static final int TRANSACTION_onHEVAverageFuelEfficiencyChanged = 2;
        static final int TRANSACTION_onHEVFuelConsumptionTypeChanged = 1;
        static final int TRANSACTION_onHEVGraphEelctricMotorChanged = 6;
        static final int TRANSACTION_onHEVGraphFuelEfficiencyChanged = 5;
        static final int TRANSACTION_onHEVUsedEelctricMotorChanged = 4;
        static final int TRANSACTION_onHEVUsedFuelEfficiencyChanged = 3;

        private static class Proxy implements IFuelEconomyListener {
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

            public void onHEVFuelConsumptionTypeChanged(int oldType, int newType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(oldType);
                    _data.writeInt(newType);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHEVAverageFuelEfficiencyChanged(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHEVUsedFuelEfficiencyChanged(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHEVUsedEelctricMotorChanged(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHEVGraphFuelEfficiencyChanged(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            public void onHEVGraphEelctricMotorChanged(float oldValue, float newValue) throws RemoteException {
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

            public void onCfCluAvgFclDrvInfoReset(int oldValue, int newValue) throws RemoteException {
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

            public void onCfCluAvgFclDrvInfo(float oldValue, float newValue) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(oldValue);
                    _data.writeFloat(newValue);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IFuelEconomyListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IFuelEconomyListener)) {
                return new Proxy(obj);
            }
            return (IFuelEconomyListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onHEVFuelConsumptionTypeChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onHEVAverageFuelEfficiencyChanged(data.readFloat(), data.readFloat());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onHEVUsedFuelEfficiencyChanged(data.readFloat(), data.readFloat());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onHEVUsedEelctricMotorChanged(data.readFloat(), data.readFloat());
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onHEVGraphFuelEfficiencyChanged(data.readFloat(), data.readFloat());
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    onHEVGraphEelctricMotorChanged(data.readFloat(), data.readFloat());
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onCfCluAvgFclDrvInfoReset(data.readInt(), data.readInt());
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onCfCluAvgFclDrvInfo(data.readFloat(), data.readFloat());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCfCluAvgFclDrvInfo(float f, float f2) throws RemoteException;

    void onCfCluAvgFclDrvInfoReset(int i, int i2) throws RemoteException;

    void onHEVAverageFuelEfficiencyChanged(float f, float f2) throws RemoteException;

    void onHEVFuelConsumptionTypeChanged(int i, int i2) throws RemoteException;

    void onHEVGraphEelctricMotorChanged(float f, float f2) throws RemoteException;

    void onHEVGraphFuelEfficiencyChanged(float f, float f2) throws RemoteException;

    void onHEVUsedEelctricMotorChanged(float f, float f2) throws RemoteException;

    void onHEVUsedFuelEfficiencyChanged(float f, float f2) throws RemoteException;
}
