package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.KeyEvent;

/* renamed from: com.lge.ivi.n */
class C0170n implements IKeyEventListener {

    /* renamed from: a */
    private IBinder f685a;

    C0170n(IBinder iBinder) {
        this.f685a = iBinder;
    }

    public IBinder asBinder() {
        return this.f685a;
    }

    public void onKeyEvent(KeyEvent keyEvent) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IKeyEventListener");
            if (keyEvent != null) {
                obtain.writeInt(1);
                keyEvent.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f685a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
