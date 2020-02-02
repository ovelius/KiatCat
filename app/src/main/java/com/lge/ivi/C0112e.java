package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.e */
class C0112e implements IIVIMessageReadyListener {

    /* renamed from: a */
    private IBinder f375a;

    C0112e(IBinder iBinder) {
        this.f375a = iBinder;
    }

    public IBinder asBinder() {
        return this.f375a;
    }

    public void onIVIMessageReady() throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageReadyListener");
            this.f375a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
