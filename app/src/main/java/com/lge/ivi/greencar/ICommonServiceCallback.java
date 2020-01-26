package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface ICommonServiceCallback extends IInterface {

    public abstract class Stub extends Binder implements ICommonServiceCallback {
        public Stub() {
            attachInterface(this, "com.lge.ivi.GreenCar.ICommonServiceCallback");
        }

        public static ICommonServiceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ICommonServiceCallback)) ? new C0855y(iBinder) : (ICommonServiceCallback) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    onDataChanged();
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    onGraphClear();
                    return true;
                case 3:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    onFuelTypeChanged(parcel.readInt());
                    return true;
                case 4:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    onFuelAverageChanged(parcel.readFloat());
                    return true;
                case 5:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    onHistoryUpdate();
                    return true;
                case 6:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    onIgnStatusChagned();
                    return true;
                case 7:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    onNaviInOutChagned(parcel.readInt());
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.GreenCar.ICommonServiceCallback");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onDataChanged();

    void onFuelAverageChanged(float f);

    void onFuelTypeChanged(int i);

    void onGraphClear();

    void onHistoryUpdate();

    void onIgnStatusChagned();

    void onNaviInOutChagned(int i);
}
