package com.lge.ivi.greencar;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.GreenCar.x */
class C0854x implements ICommonService {

    /* renamed from: fU */
    private IBinder f3184fU;

    C0854x(IBinder iBinder) {
        this.f3184fU = iBinder;
    }

    public IBinder asBinder() {
        return this.f3184fU;
    }

    public void registerCallback(ICommonServiceCallback iCommonServiceCallback) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonService");
            obtain.writeStrongBinder(iCommonServiceCallback != null ? iCommonServiceCallback.asBinder() : null);
            this.f3184fU.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void unregisterCallback(ICommonServiceCallback iCommonServiceCallback) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonService");
            obtain.writeStrongBinder(iCommonServiceCallback != null ? iCommonServiceCallback.asBinder() : null);
            this.f3184fU.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
