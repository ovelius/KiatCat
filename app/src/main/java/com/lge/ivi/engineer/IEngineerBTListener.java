package com.lge.ivi.engineer;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IEngineerBTListener extends IInterface {

    public abstract class Stub extends Binder implements IEngineerBTListener {
        public Stub() {
            attachInterface(this, "com.lge.ivi.engineer.IEngineerBTListener");
        }

        public static IEngineerBTListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.engineer.IEngineerBTListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IEngineerBTListener)) ? new C0120d(iBinder) : (IEngineerBTListener) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerBTListener");
                    onBTState(parcel.readString());
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerBTListener");
                    onBTRemoteInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    return true;
                case 3:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerBTListener");
                    onBTRSSIInfo(parcel.readString());
                    return true;
                case 4:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerBTListener");
                    onBTActiveProfInfo(parcel.readString(), parcel.readString());
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.engineer.IEngineerBTListener");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onBTActiveProfInfo(String str, String str2) throws RemoteException;

    void onBTRSSIInfo(String str);

    void onBTRemoteInfo(String str, String str2, String str3, String str4, String str5) throws RemoteException;

    void onBTState(String str);
}
