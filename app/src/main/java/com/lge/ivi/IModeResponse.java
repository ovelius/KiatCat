package com.lge.ivi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IModeResponse extends IInterface {

    public abstract class Stub extends Binder implements IModeResponse {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IModeResponse");
        }

        public static IModeResponse asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IModeResponse");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IModeResponse)) ? new C0194r(iBinder) : (IModeResponse) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IModeResponse");
                    onSuccess(parcel.readInt());
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.IModeResponse");
                    onReject(parcel.readInt(), parcel.readInt());
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IModeResponse");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onReject(int i, int i2) throws RemoteException;

    void onSuccess(int i) throws RemoteException;
}
