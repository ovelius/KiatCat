package com.lge.ivi.greencar;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.GreenCar.y */
class C0855y implements ICommonServiceCallback {

    /* renamed from: fU */
    private IBinder f3185fU;

    C0855y(IBinder iBinder) {
        this.f3185fU = iBinder;
    }

    public IBinder asBinder() {
        return this.f3185fU;
    }

    public void onDataChanged() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonServiceCallback");
            this.f3185fU.transact(1, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void onFuelAverageChanged(float f) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonServiceCallback");
            obtain.writeFloat(f);
            this.f3185fU.transact(4, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void onFuelTypeChanged(int i) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonServiceCallback");
            obtain.writeInt(i);
            this.f3185fU.transact(3, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void onGraphClear() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonServiceCallback");
            this.f3185fU.transact(2, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void onHistoryUpdate() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonServiceCallback");
            this.f3185fU.transact(5, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void onIgnStatusChagned() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonServiceCallback");
            this.f3185fU.transact(6, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void onNaviInOutChagned(int i) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.GreenCar.ICommonServiceCallback");
            obtain.writeInt(i);
            this.f3185fU.transact(7, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }
}
