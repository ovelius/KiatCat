package com.lge.ivi;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.KeyEvent;
import com.lge.ivi.app.ISystemPopup;

public interface IModeService extends IInterface {

    public abstract class Stub extends Binder implements IModeService {
        public Stub() {
            attachInterface(this, "com.lge.ivi.IModeService");
        }

        public static IModeService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return new FakeModeService();
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.IModeService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IModeService)) ? new C0201s(iBinder) : (IModeService) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            boolean z = false;
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    requestMediaMode(parcel.readInt(), parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, com.lge.ivi.IModeResponse.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    int avMode = getAvMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(avMode);
                    return true;
                case 3:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    registerAppTypeChangeListener(com.lge.ivi.IAppTypeChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    unregisterAppTypeChangeListener(com.lge.ivi.IAppTypeChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    registerModeChangeListener(com.lge.ivi.IModeChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    unregisterModeChangeListener(com.lge.ivi.IModeChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    boolean dispatchFallbackKey = dispatchFallbackKey(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(dispatchFallbackKey ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    registerKeyEventListener(parcel.createIntArray(), com.lge.ivi.IKeyEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    unregisterKeyEventListener(com.lge.ivi.IKeyEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    String topAppType = getTopAppType();
                    parcel2.writeNoException();
                    parcel2.writeString(topAppType);
                    return true;
                case 11:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    int connectedDevices = getConnectedDevices();
                    parcel2.writeNoException();
                    parcel2.writeInt(connectedDevices);
                    return true;
                case 12:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    int availableDevices = getAvailableDevices();
                    parcel2.writeNoException();
                    parcel2.writeInt(availableDevices);
                    return true;
                case 13:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    int volume = getVolume(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(volume);
                    return true;
                case 14:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    String readString = parcel.readString();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    setKeepAlive(readString, z);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    setMute(z);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    setMicMute(z);
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    registerSystemPopup(com.lge.ivi.app.ISystemPopup.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    unregisterSystemPopup(com.lge.ivi.app.ISystemPopup.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    closeSystemPopupOnActivitySwitching(com.lge.ivi.app.ISystemPopup.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    launchUtility(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    registerAppVisibilityChangeListener(parcel.readString(), com.lge.ivi.IAppVisibilityChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    unregisterAppVisibilityChangeListener(com.lge.ivi.IAppVisibilityChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    int appVisibility = getAppVisibility(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(appVisibility);
                    return true;
                case 24:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    requestPrevMediaMode();
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    int callType = getCallType();
                    parcel2.writeNoException();
                    parcel2.writeInt(callType);
                    return true;
                case 26:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    boolean isCalling = isCalling();
                    parcel2.writeNoException();
                    if (isCalling) {
                        z = true;
                    }
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                case 27:
                    parcel.enforceInterface("com.lge.ivi.IModeService");
                    int launchApplication = launchApplication(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(launchApplication);
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.IModeService");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void closeSystemPopupOnActivitySwitching(ISystemPopup iSystemPopup, ComponentName componentName) throws RemoteException;

    boolean dispatchFallbackKey(KeyEvent keyEvent) throws RemoteException;

    int getAppVisibility(String str) throws RemoteException;

    int getAvMode() throws RemoteException;

    int getAvailableDevices() throws RemoteException;

    int getCallType() throws RemoteException;

    int getConnectedDevices() throws RemoteException;

    String getTopAppType() throws RemoteException;

    int getVolume(int i) throws RemoteException;

    boolean isCalling() throws RemoteException;

    int launchApplication(Intent intent) throws RemoteException;

    void launchUtility(Intent intent, int i) throws RemoteException;

    void registerAppTypeChangeListener(IAppTypeChangeListener iAppTypeChangeListener) throws RemoteException;

    void registerAppVisibilityChangeListener(String str, IAppVisibilityChangeListener iAppVisibilityChangeListener) throws RemoteException;

    void registerKeyEventListener(int[] iArr, IKeyEventListener iKeyEventListener) throws RemoteException;

    void registerModeChangeListener(IModeChangeListener iModeChangeListener) throws RemoteException;

    void registerSystemPopup(ISystemPopup iSystemPopup, int i, int i2, long j) throws RemoteException;

    void requestMediaMode(int i, Intent intent, Bundle bundle, IModeResponse iModeResponse) throws RemoteException;

    void requestPrevMediaMode() throws RemoteException;

    void setKeepAlive(String str, boolean z) throws RemoteException;

    void setMicMute(boolean z) throws RemoteException;

    void setMute(boolean z) throws RemoteException;

    void unregisterAppTypeChangeListener(IAppTypeChangeListener iAppTypeChangeListener) throws RemoteException;

    void unregisterAppVisibilityChangeListener(IAppVisibilityChangeListener iAppVisibilityChangeListener) throws RemoteException;

    void unregisterKeyEventListener(IKeyEventListener iKeyEventListener) throws RemoteException;

    void unregisterModeChangeListener(IModeChangeListener iModeChangeListener) throws RemoteException;

    void unregisterSystemPopup(ISystemPopup iSystemPopup) throws RemoteException;
}
