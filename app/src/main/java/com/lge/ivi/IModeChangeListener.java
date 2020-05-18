package com.lge.ivi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IModeChangeListener extends IInterface {

    public abstract class Stub extends Binder implements IModeChangeListener {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IModeChangeListener");
        }

        public static IModeChangeListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IModeChangeListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IModeChangeListener)) ? new C0193q(iBinder) : (IModeChangeListener) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IModeChangeListener");
                    onModeChanged(parcel.readInt(), parcel.readInt());
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IModeChangeListener");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onModeChanged(int i, int i2) throws RemoteException;
}
