package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IEVPowerDisplayListener extends IInterface {

    public static abstract class Stub extends Binder implements IEVPowerDisplayListener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IEVPowerDisplayListener";
        static final int TRANSACTION_onCfBmsFstChaChanged = 3;
        static final int TRANSACTION_onCfBmsFstEvseFltAlramChanged = 9;
        static final int TRANSACTION_onCfVcuDteOffChanged = 2;
        static final int TRANSACTION_onCrBmsQcChgRemainedTimeMinChanged = 4;
        static final int TRANSACTION_onCrDatcAcnCompPwrConWChanged = 8;
        static final int TRANSACTION_onCrLdcPwrMonWChanged = 7;
        static final int TRANSACTION_onCrMcuMotPwrAvnKwChanged = 6;
        static final int TRANSACTION_onCrVcuDistEmptyAddKmChanged = 5;
        static final int TRANSACTION_onCrVcuDistEmptyKmChanged = 1;

        private static class Proxy implements IEVPowerDisplayListener {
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

            public void onCrVcuDistEmptyKmChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfVcuDteOffChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfBmsFstChaChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrBmsQcChgRemainedTimeMinChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrVcuDistEmptyAddKmChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrMcuMotPwrAvnKwChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrLdcPwrMonWChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrDatcAcnCompPwrConWChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfBmsFstEvseFltAlramChanged(int oldValue, int newValue) throws RemoteException {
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

        public static IEVPowerDisplayListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IEVPowerDisplayListener)) {
                return new Proxy(obj);
            }
            return (IEVPowerDisplayListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCrVcuDistEmptyKmChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCfVcuDteOffChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCfBmsFstChaChanged(data.readInt(), data.readInt());
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onCrBmsQcChgRemainedTimeMinChanged(data.readInt(), data.readInt());
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onCrVcuDistEmptyAddKmChanged(data.readInt(), data.readInt());
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    onCrMcuMotPwrAvnKwChanged(data.readInt(), data.readInt());
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onCrLdcPwrMonWChanged(data.readInt(), data.readInt());
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onCrDatcAcnCompPwrConWChanged(data.readInt(), data.readInt());
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    onCfBmsFstEvseFltAlramChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCfBmsFstChaChanged(int i, int i2) throws RemoteException;

    void onCfBmsFstEvseFltAlramChanged(int i, int i2) throws RemoteException;

    void onCfVcuDteOffChanged(int i, int i2) throws RemoteException;

    void onCrBmsQcChgRemainedTimeMinChanged(int i, int i2) throws RemoteException;

    void onCrDatcAcnCompPwrConWChanged(int i, int i2) throws RemoteException;

    void onCrLdcPwrMonWChanged(int i, int i2) throws RemoteException;

    void onCrMcuMotPwrAvnKwChanged(int i, int i2) throws RemoteException;

    void onCrVcuDistEmptyAddKmChanged(int i, int i2) throws RemoteException;

    void onCrVcuDistEmptyKmChanged(int i, int i2) throws RemoteException;
}
