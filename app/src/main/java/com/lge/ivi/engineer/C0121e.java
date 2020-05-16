package com.lge.ivi.engineer;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.lge.ivi.engineer.e */
class C0121e implements IEngineerListener {

    /* renamed from: a */
    private IBinder f413a;

    C0121e(IBinder iBinder) {
        this.f413a = iBinder;
    }

    public IBinder asBinder() {
        return this.f413a;
    }

    public void getAMInfo(int i, int i2, int i3, int i4, int i5, int i6) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            obtain.writeInt(i4);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f413a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void getBeepFreqInfo(int i) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeInt(i);
            this.f413a.transact(5, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void getBeepVolInfo(int i) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeInt(i);
            this.f413a.transact(4, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void getCanDbVersionInfo(String str) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeString(str);
            this.f413a.transact(6, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void getDSPVersionInfo(String str) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeString(str);
            this.f413a.transact(10, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void getExternalAMPVerInfo(String str) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeString(str);
            this.f413a.transact(8, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void getFMInfo(double d, int i, int i2, int i3, int i4, int i5, int i6) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeDouble(d);
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            obtain.writeInt(i4);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f413a.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void getGainInfo(byte[] bArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeByteArray(bArr);
            this.f413a.transact(3, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }

    public void getMKBDMONVerInfo(int i, int i2, int i3, int i4, int i5, int i6) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            obtain.writeInt(i4);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f413a.transact(7, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void getWatchdogInfo(int i) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.engineer.IEngineerListener");
            obtain.writeInt(i);
            this.f413a.transact(9, obtain, null, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        } finally {
            obtain.recycle();
        }
    }
}
