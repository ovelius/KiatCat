package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarGwEvP06ExtraListener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarGwEvP06ExtraListener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarGwEvP06ExtraListener";
        static final int TRANSACTION_onCfVcuLowSocLpChanged = 1;
        static final int TRANSACTION_onCrDatcPtcPwrConWChanged = 2;

        private static class Proxy implements IGreenCarGwEvP06ExtraListener {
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

            public void onCfVcuLowSocLpChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCrDatcPtcPwrConWChanged(int oldValue, int newValue) throws RemoteException {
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
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGreenCarGwEvP06ExtraListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarGwEvP06ExtraListener)) {
                return new Proxy(obj);
            }
            return (IGreenCarGwEvP06ExtraListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCfVcuLowSocLpChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCrDatcPtcPwrConWChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCfVcuLowSocLpChanged(int i, int i2) throws RemoteException;

    void onCrDatcPtcPwrConWChanged(int i, int i2) throws RemoteException;
}
