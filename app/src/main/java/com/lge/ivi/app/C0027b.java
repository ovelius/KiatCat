package com.lge.ivi.app;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.app.b */
class C0027b implements ISystemPopup {

    /* renamed from: a */
    private IBinder f177a;

    C0027b(IBinder iBinder) {
        this.f177a = iBinder;
    }

    public IBinder asBinder() {
        return this.f177a;
    }

    public void dismiss() throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.app.ISystemPopup");
            this.f177a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
