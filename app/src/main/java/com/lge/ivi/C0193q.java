package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.q */
class C0193q implements IModeChangeListener {

    /* renamed from: a */
    private IBinder f730a;

    C0193q(IBinder iBinder) {
        this.f730a = iBinder;
    }

    public IBinder asBinder() {
        return this.f730a;
    }

    public void onModeChanged(int i, int i2) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IModeChangeListener");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            this.f730a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
