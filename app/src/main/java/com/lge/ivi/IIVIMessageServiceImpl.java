package com.lge.ivi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

import java.util.List;

/* renamed from: com.lge.ivi.f */
class IIVIMessageServiceImpl implements IIVIMessageService {

    /* renamed from: a */
    private IBinder iBinder;

    IIVIMessageServiceImpl(IBinder iBinder) {
        this.iBinder = iBinder;
    }

    public IBinder asBinder() {
        return this.iBinder;
    }

    public void disableWatchdog(int i) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeInt(i);
            this.iBinder.transact(10, obtain, obtain2, 0);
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
            this.iBinder.transact(9, obtain, obtain2, 0);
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
            this.iBinder.transact(5, obtain, obtain2, 0);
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

    public void registerIVIMessageDispatcher(int[] iArr, IIVIMessageDispatcher iIVIMessageDispatcher, String listenerKey) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.lge.ivi.IIVIMessageService");
            obtain.writeIntArray(iArr);
            obtain.writeStrongBinder(iIVIMessageDispatcher != null ? iIVIMessageDispatcher.asBinder() : null);
            obtain.writeString(listenerKey);
            this.iBinder.transact(1, obtain, obtain2, 0);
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
            this.iBinder.transact(3, obtain, obtain2, 0);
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
            this.iBinder.transact(7, obtain, obtain2, 0);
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
            this.iBinder.transact(8, obtain, obtain2, 0);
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
            this.iBinder.transact(6, obtain, obtain2, 0);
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
            this.iBinder.transact(2, obtain, obtain2, 0);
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
            this.iBinder.transact(4, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
