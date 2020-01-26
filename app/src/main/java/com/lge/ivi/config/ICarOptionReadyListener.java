package com.lge.ivi.config;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface ICarOptionReadyListener extends IInterface {

    public static abstract class Stub extends Binder implements ICarOptionReadyListener {
        private static final String DESCRIPTOR = "com.lge.ivi.config.ICarOptionReadyListener";
        static final int TRANSACTION_onCarOptionReady = 1;

        private static class Proxy implements ICarOptionReadyListener {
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

            public void onCarOptionReady(CarOption co) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (co != null) {
                        _data.writeInt(1);
                        co.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICarOptionReadyListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof ICarOptionReadyListener)) {
                return new Proxy(obj);
            }
            return (ICarOptionReadyListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            CarOption _arg0;
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg0 = (CarOption) CarOption.CREATOR.createFromParcel(data);
                    } else {
                        _arg0 = null;
                    }
                    onCarOptionReady(_arg0);
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCarOptionReady(CarOption carOption) throws RemoteException;
}
