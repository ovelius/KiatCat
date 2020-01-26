package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarCanCluPe00Listener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarCanCluPe00Listener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarCanCluPe00Listener";
        static final int TRANSACTION_onCanCluPe00CfVcuEvRdyChanged = 3;
        static final int TRANSACTION_onCanCluPe00CfVcuLdx12VChargeChanged = 2;
        static final int TRANSACTION_onCanCluPe00CfVcuRdyChanged = 1;

        private static class Proxy implements IGreenCarCanCluPe00Listener {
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

            public void onCanCluPe00CfVcuRdyChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCanCluPe00CfVcuLdx12VChargeChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCanCluPe00CfVcuEvRdyChanged(int oldValue, int newValue) throws RemoteException {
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
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGreenCarCanCluPe00Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarCanCluPe00Listener)) {
                return new Proxy(obj);
            }
            return (IGreenCarCanCluPe00Listener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCanCluPe00CfVcuRdyChanged(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCanCluPe00CfVcuLdx12VChargeChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCanCluPe00CfVcuEvRdyChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCanCluPe00CfVcuEvRdyChanged(int i, int i2) throws RemoteException;

    void onCanCluPe00CfVcuLdx12VChargeChanged(int i, int i2) throws RemoteException;

    void onCanCluPe00CfVcuRdyChanged(int i, int i2) throws RemoteException;
}
