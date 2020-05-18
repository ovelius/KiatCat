package com.lge.ivi.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface ISystemPopup extends IInterface {

    public abstract class Stub extends Binder implements ISystemPopup {
        public Stub() {
            attachInterface(this, "com.lge.ivi.app.ISystemPopup");
        }

        public static ISystemPopup asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.app.ISystemPopup");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ISystemPopup)) ? new com.lge.ivi.app.C0027b(iBinder) : (ISystemPopup) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.app.ISystemPopup");
                    dismiss();
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.app.ISystemPopup");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void dismiss() throws RemoteException;
}
