package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.b */
class C0053b implements IAppVisibilityChangeListener {

    /* renamed from: a */
    private IBinder f233a;

    C0053b(IBinder iBinder) {
        this.f233a = iBinder;
    }

    public IBinder asBinder() {
        return this.f233a;
    }

    public void onAppVisibilityChanged(String str, int i) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IAppVisibilityChangeListener");
            obtain.writeString(str);
            obtain.writeInt(i);
            this.f233a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
