package com.lge.ivi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

import java.util.List;

public interface IIVIMessageService extends IInterface {

    public abstract class Stub extends Binder implements IIVIMessageService {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IIVIMessageService");
        }

        public static IIVIMessageService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return new FakeIIVIMessageService();
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IIVIMessageService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IIVIMessageService)) ? new IIVIMessageServiceImpl(iBinder) : (IIVIMessageService) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            int i3 = 0;
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    registerIVIMessageDispatcher(parcel.createIntArray(), com.lge.ivi.IIVIMessageDispatcher.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    unregisterIVIMessageDispatcher(com.lge.ivi.IIVIMessageDispatcher.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    registerIVIMessageReadyListener(com.lge.ivi.IIVIMessageReadyListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    unregisterIVIMessageReadyListener(com.lge.ivi.IIVIMessageReadyListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    boolean isIVIMessageReady = isIVIMessageReady();
                    parcel2.writeNoException();
                    if (isIVIMessageReady) {
                        i3 = 1;
                    }
                    parcel2.writeInt(i3);
                    return true;
                case 6:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    sendRaw(parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    sendObject(parcel.readInt() != 0 ? (IVIMessage) IVIMessage.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    sendObjects(parcel.createTypedArrayList(IVIMessage.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    IVIMessage lastMessage = getLastMessage(parcel.readInt());
                    parcel2.writeNoException();
                    if (lastMessage != null) {
                        parcel2.writeInt(1);
                        lastMessage.writeToParcel(parcel2, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 10:
                    parcel.enforceInterface("com.lge.ivi.IIVIMessageService");
                    disableWatchdog(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IIVIMessageService");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void disableWatchdog(int i) throws RemoteException;

    IVIMessage getLastMessage(int i) throws RemoteException;

    boolean isIVIMessageReady() throws RemoteException;

    void registerIVIMessageDispatcher(int[] iArr, IIVIMessageDispatcher iIVIMessageDispatcher, String str) throws RemoteException;

    void registerIVIMessageReadyListener(IIVIMessageReadyListener iIVIMessageReadyListener) throws RemoteException;

    void sendObject(IVIMessage iVIMessage) throws RemoteException;

    void sendObjects(List list) throws RemoteException;

    void sendRaw(int i, byte[] bArr) throws RemoteException;

    void unregisterIVIMessageDispatcher(IIVIMessageDispatcher iIVIMessageDispatcher, String str) throws RemoteException;

    void unregisterIVIMessageReadyListener(IIVIMessageReadyListener iIVIMessageReadyListener) throws RemoteException;
}
