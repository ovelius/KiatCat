package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.r */
class C0194r implements IModeResponse {

    /* renamed from: a */
    private IBinder f731a;

    C0194r(IBinder iBinder) {
        this.f731a = iBinder;
    }

    public IBinder asBinder() {
        return this.f731a;
    }

    public void onReject(int i, int i2) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IModeResponse");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            this.f731a.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void onSuccess(int i) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IModeResponse");
            obtain.writeInt(i);
            this.f731a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
