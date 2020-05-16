package com.lge.ivi.engineer;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.engineer.d */
class C0120d implements IEngineerBTListener {

    /* renamed from: a */
    private IBinder f412a;

    C0120d(IBinder iBinder) {
        this.f412a = iBinder;
    }

    public IBinder asBinder() {
        return this.f412a;
    }

    public void onBTActiveProfInfo(String str, String str2) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerBTListener");
            obtain.writeString(str);
            obtain.writeString(str2);
            this.f412a.transact(4, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void onBTRSSIInfo(String str) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerBTListener");
            obtain.writeString(str);
            this.f412a.transact(3, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void onBTRemoteInfo(String str, String str2, String str3, String str4, String str5) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerBTListener");
            obtain.writeString(str);
            obtain.writeString(str2);
            obtain.writeString(str3);
            obtain.writeString(str4);
            obtain.writeString(str5);
            this.f412a.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void onBTState(String str) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerBTListener");
            obtain.writeString(str);
            this.f412a.transact(1, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }
}
