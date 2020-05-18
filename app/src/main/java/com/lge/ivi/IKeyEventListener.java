package com.lge.ivi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.KeyEvent;

public interface IKeyEventListener extends IInterface {

    public abstract class Stub extends Binder implements IKeyEventListener {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IKeyEventListener");
        }

        public static IKeyEventListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IKeyEventListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IKeyEventListener)) ? new C0170n(iBinder) : (IKeyEventListener) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IKeyEventListener");
                    onKeyEvent(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IKeyEventListener");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onKeyEvent(KeyEvent keyEvent) throws RemoteException;
}
