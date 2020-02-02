package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

import java.util.List;

/* renamed from: com.lge.ivi.f */
class C0123f implements IIVIMessageService {

    /* renamed from: a */
    private IBinder f415a;

    C0123f(IBinder iBinder) {
        this.f415a = iBinder;
    }

    public IBinder asBinder() {
        return this.f415a;
    }

    public void disableWatchdog(int i) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeInt(i);
            this.f415a.transact(10, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public IVIMessage getLastMessage(int i) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeInt(i);
            this.f415a.transact(9, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0 ? (IVIMessage) IVIMessage.CREATOR.createFromParcel(obtain2) : null;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public boolean isIVIMessageReady() throws RemoteException {
        boolean z = false;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            this.f415a.transact(5, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void registerIVIMessageDispatcher(int[] iArr, IIVIMessageDispatcher iIVIMessageDispatcher, String str) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeIntArray(iArr);
            obtain.writeStrongBinder(iIVIMessageDispatcher != null ? iIVIMessageDispatcher.asBinder() : null);
            obtain.writeString(str);
            this.f415a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void registerIVIMessageReadyListener(IIVIMessageReadyListener iIVIMessageReadyListener) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeStrongBinder(iIVIMessageReadyListener != null ? iIVIMessageReadyListener.asBinder() : null);
            this.f415a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void sendObject(IVIMessage iVIMessage) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            if (iVIMessage != null) {
                obtain.writeInt(1);
                iVIMessage.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f415a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void sendObjects(List list) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeTypedList(list);
            this.f415a.transact(8, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void sendRaw(int i, byte[] bArr) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeInt(i);
            obtain.writeByteArray(bArr);
            this.f415a.transact(6, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void unregisterIVIMessageDispatcher(IIVIMessageDispatcher iIVIMessageDispatcher, String str) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeStrongBinder(iIVIMessageDispatcher != null ? iIVIMessageDispatcher.asBinder() : null);
            obtain.writeString(str);
            this.f415a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public void unregisterIVIMessageReadyListener(IIVIMessageReadyListener iIVIMessageReadyListener) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeStrongBinder(iIVIMessageReadyListener != null ? iIVIMessageReadyListener.asBinder() : null);
            this.f415a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
