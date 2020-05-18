package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.a */
class C0009a implements IAppTypeChangeListener {

    /* renamed from: a */
    private IBinder f131a;

    C0009a(IBinder iBinder) {
        this.f131a = iBinder;
    }

    public IBinder asBinder() {
        return this.f131a;
    }

    public void onTopAppTypeChanged(String str, String str2) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IAppTypeChangeListener");
            obtain.writeString(str);
            obtain.writeString(str2);
            this.f131a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
