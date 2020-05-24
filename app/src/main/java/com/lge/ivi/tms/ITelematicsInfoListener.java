package com.lge.ivi.tms;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.lge.ivi.IVIMessage;

public interface ITelematicsInfoListener extends IInterface {

    public static abstract class Stub extends Binder implements ITelematicsInfoListener {
        private static final String DESCRIPTOR = "com.lge.ivi.tms.ITelematicsInfoListener";
        static final int TRANSACTION_onCanMessageReceive = 1;

        private static class Proxy implements ITelematicsInfoListener {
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

            public void onCanMessageReceive(IVIMessage iviMessage) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iviMessage != null) {
                        _data.writeInt(1);
                        iviMessage.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ITelematicsInfoListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof ITelematicsInfoListener)) {
                return new Proxy(obj);
            }
            return (ITelematicsInfoListener) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            IVIMessage _arg0;
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg0 = (IVIMessage) IVIMessage.CREATOR.createFromParcel(data);
                    } else {
                        _arg0 = null;
                    }
                    onCanMessageReceive(_arg0);
                    reply.writeNoException();
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void onCanMessageReceive(IVIMessage iVIMessage) throws RemoteException;
}
