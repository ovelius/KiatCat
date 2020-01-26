package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface ICommonService extends IInterface {

    public abstract class Stub extends Binder implements ICommonService {
        public Stub() {
            attachInterface(this, "com.lge.ivi.GreenCar.ICommonService");
        }

        public static ICommonService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.GreenCar.ICommonService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ICommonService)) ? new C0854x(iBinder) : (ICommonService) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonService");
                    registerCallback(com.lge.ivi.greencar.ICommonServiceCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.GreenCar.ICommonService");
                    unregisterCallback(com.lge.ivi.greencar.ICommonServiceCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.GreenCar.ICommonService");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void registerCallback(ICommonServiceCallback iCommonServiceCallback);

    void unregisterCallback(ICommonServiceCallback iCommonServiceCallback);
}
