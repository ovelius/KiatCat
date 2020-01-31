package com.lge.ivi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

import java.io.FileDescriptor;

public class FakePowerStateService implements  IPowerStateService {
    @Override
    public void acquireLCDWakeLock(int i, IBinder iBinder, String str) throws RemoteException {

    }

    @Override
    public void acquirePowerKeyLock(int i, IBinder iBinder, String str) throws RemoteException {

    }

    @Override
    public boolean getIdleScreenStatus() throws RemoteException {
        return false;
    }

    @Override
    public boolean getLCDEnabledInPowerOff() throws RemoteException {
        return false;
    }

    @Override
    public int getPowerState() throws RemoteException {
        return 1;
    }

    @Override
    public boolean isDisplayOff() throws RemoteException {
        return false;
    }

    @Override
    public void reboot() throws RemoteException {

    }

    @Override
    public void registerPowerStateListener(IPowerStateChangeListener iPowerStateChangeListener) throws RemoteException {

    }

    @Override
    public void registerShutdownListener(IShutdownListener iShutdownListener) throws RemoteException {

    }

    @Override
    public void releaseLCDWakeLock(IBinder iBinder) throws RemoteException {

    }

    @Override
    public void releasePowerKeyLock(IBinder iBinder) throws RemoteException {

    }

    @Override
    public void requestDisplayOff() throws RemoteException {

    }

    @Override
    public void requestDisplayOn() throws RemoteException {

    }

    @Override
    public void requestNormalOn() throws RemoteException {

    }

    @Override
    public void setACNCallTriggerState(boolean z) throws RemoteException {

    }

    @Override
    public void setLCDEnabledInPowerOff(boolean z) throws RemoteException {

    }

    @Override
    public void setUserAction(int i) throws RemoteException {

    }

    @Override
    public void unregisterPowerStateListener(IPowerStateChangeListener iPowerStateChangeListener) throws RemoteException {

    }

    @Override
    public void unregisterShutdownListener(IShutdownListener iShutdownListener) throws RemoteException {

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
