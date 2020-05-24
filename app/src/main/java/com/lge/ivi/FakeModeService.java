package com.lge.ivi;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.KeyEvent;

import com.lge.ivi.app.ISystemPopup;

import java.io.FileDescriptor;

public class FakeModeService implements IModeService {
    @Override
    public void closeSystemPopupOnActivitySwitching(ISystemPopup iSystemPopup, ComponentName componentName) throws RemoteException {

    }

    @Override
    public boolean dispatchFallbackKey(KeyEvent keyEvent) throws RemoteException {
        return false;
    }

    @Override
    public int getAppVisibility(String str) throws RemoteException {
        return 0;
    }

    @Override
    public int getAvMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getAvailableDevices() throws RemoteException {
        return 0;
    }

    @Override
    public int getCallType() throws RemoteException {
        return 0;
    }

    @Override
    public int getConnectedDevices() throws RemoteException {
        return 0;
    }

    @Override
    public String getTopAppType() throws RemoteException {
        return null;
    }

    @Override
    public int getVolume(int i) throws RemoteException {
        return 0;
    }

    @Override
    public boolean isCalling() throws RemoteException {
        return false;
    }

    @Override
    public int launchApplication(Intent intent) throws RemoteException {
        return 0;
    }

    @Override
    public void launchUtility(Intent intent, int i) throws RemoteException {

    }

    @Override
    public void registerAppTypeChangeListener(IAppTypeChangeListener iAppTypeChangeListener) throws RemoteException {

    }

    @Override
    public void registerAppVisibilityChangeListener(String str, IAppVisibilityChangeListener iAppVisibilityChangeListener) throws RemoteException {

    }

    @Override
    public void registerKeyEventListener(int[] iArr, IKeyEventListener iKeyEventListener) throws RemoteException {

    }

    @Override
    public void registerModeChangeListener(IModeChangeListener iModeChangeListener) throws RemoteException {

    }

    @Override
    public void registerSystemPopup(ISystemPopup iSystemPopup, int i, int i2, long j) throws RemoteException {

    }

    @Override
    public void requestMediaMode(int i, Intent intent, Bundle bundle, IModeResponse iModeResponse) throws RemoteException {

    }

    @Override
    public void requestPrevMediaMode() throws RemoteException {

    }

    @Override
    public void setKeepAlive(String str, boolean z) throws RemoteException {

    }

    @Override
    public void setMicMute(boolean z) throws RemoteException {

    }

    @Override
    public void setMute(boolean z) throws RemoteException {

    }

    @Override
    public void unregisterAppTypeChangeListener(IAppTypeChangeListener iAppTypeChangeListener) throws RemoteException {

    }

    @Override
    public void unregisterAppVisibilityChangeListener(IAppVisibilityChangeListener iAppVisibilityChangeListener) throws RemoteException {

    }

    @Override
    public void unregisterKeyEventListener(IKeyEventListener iKeyEventListener) throws RemoteException {

    }

    @Override
    public void unregisterModeChangeListener(IModeChangeListener iModeChangeListener) throws RemoteException {

    }

    @Override
    public void unregisterSystemPopup(ISystemPopup iSystemPopup) throws RemoteException {

    }

    @Override
    public IBinder asBinder() {
        return new IBinder() {
            @Nullable
            @Override
            public String getInterfaceDescriptor() throws RemoteException {
                return null;
            }

            @Override
            public boolean pingBinder() {
                return false;
            }

            @Override
            public boolean isBinderAlive() {
                return false;
            }

            @Nullable
            @Override
            public IInterface queryLocalInterface(@NonNull String descriptor) {
                return null;
            }

            @Override
            public void dump(@NonNull FileDescriptor fd, @Nullable String[] args) throws RemoteException {

            }

            @Override
            public void dumpAsync(@NonNull FileDescriptor fd, @Nullable String[] args) throws RemoteException {

            }

            @Override
            public boolean transact(int code, @NonNull Parcel data, @Nullable Parcel reply, int flags) throws RemoteException {
                return false;
            }

            @Override
            public void linkToDeath(@NonNull DeathRecipient recipient, int flags) throws RemoteException {

            }

            @Override
            public boolean unlinkToDeath(@NonNull DeathRecipient recipient, int flags) {
                return false;
            }
        };
    }
}
