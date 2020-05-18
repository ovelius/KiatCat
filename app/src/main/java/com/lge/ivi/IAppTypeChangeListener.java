package com.lge.ivi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IAppTypeChangeListener extends IInterface {

    public abstract class Stub extends Binder implements IAppTypeChangeListener {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IAppTypeChangeListener");
        }

        public static IAppTypeChangeListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IAppTypeChangeListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAppTypeChangeListener)) ? new C0009a(iBinder) : (IAppTypeChangeListener) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IAppTypeChangeListener");
                    onTopAppTypeChanged(parcel.readString(), parcel.readString());
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IAppTypeChangeListener");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onTopAppTypeChanged(String str, String str2) throws RemoteException;
}
