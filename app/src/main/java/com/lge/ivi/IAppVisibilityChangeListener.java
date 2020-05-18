package com.lge.ivi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IAppVisibilityChangeListener extends IInterface {

    public abstract class Stub extends Binder implements IAppVisibilityChangeListener {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IAppVisibilityChangeListener");
        }

        public static IAppVisibilityChangeListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IAppVisibilityChangeListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAppVisibilityChangeListener)) ? new C0053b(iBinder) : (IAppVisibilityChangeListener) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IAppVisibilityChangeListener");
                    onAppVisibilityChanged(parcel.readString(), parcel.readInt());
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IAppVisibilityChangeListener");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onAppVisibilityChanged(String str, int i) throws RemoteException;
}
