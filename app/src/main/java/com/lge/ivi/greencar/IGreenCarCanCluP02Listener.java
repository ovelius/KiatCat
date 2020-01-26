package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGreenCarCanCluP02Listener extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCarCanCluP02Listener {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCarCanCluP02Listener";
        static final int TRANSACTION_onCanCluP02CfVcuPgmRun5Changed = 1;
        static final int TRANSACTION_onCanCluP02CrVcuEcoScoChanged = 2;
        static final int TRANSACTION_onCfClu1DCPwrCspDrvHisChanged = 3;

        private static class Proxy implements IGreenCarCanCluP02Listener {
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

            public void onCanCluP02CfVcuPgmRun5Changed(int oldValue, int newValue) throws RemoteException {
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

            public void onCanCluP02CrVcuEcoScoChanged(int oldValue, int newValue) throws RemoteException {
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

            public void onCfClu1DCPwrCspDrvHisChanged(int oldValue, int newValue) throws RemoteException {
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

        public static IGreenCarCanCluP02Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCarCanCluP02Listener)) {
                return new Proxy(obj);
            }
            return (IGreenCarCanCluP02Listener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onCanCluP02CfVcuPgmRun5Changed(data.readInt(), data.readInt());
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onCanCluP02CrVcuEcoScoChanged(data.readInt(), data.readInt());
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onCfClu1DCPwrCspDrvHisChanged(data.readInt(), data.readInt());
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCanCluP02CfVcuPgmRun5Changed(int i, int i2) throws RemoteException;

    void onCanCluP02CrVcuEcoScoChanged(int i, int i2) throws RemoteException;

    void onCfClu1DCPwrCspDrvHisChanged(int i, int i2) throws RemoteException;
}
