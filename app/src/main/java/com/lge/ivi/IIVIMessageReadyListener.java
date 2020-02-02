package com.lge.ivi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IIVIMessageReadyListener extends IInterface {

    public abstract class Stub extends Binder implements IIVIMessageReadyListener {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IIVIMessageReadyListener");
        }

        public static IIVIMessageReadyListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IIVIMessageReadyListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IIVIMessageReadyListener)) ? new C0112e(iBinder) : (IIVIMessageReadyListener) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageReadyListener");
                    onIVIMessageReady();
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IIVIMessageReadyListener");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onIVIMessageReady() throws RemoteException;
}
