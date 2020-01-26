package com.lge.ivi.carinfo;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

import java.io.FileDescriptor;

public class FakeICarInfoManager implements ICarInfoManager {
    @Override
    public int getACCInfo() throws RemoteException {
        return 0;
    }

    @Override
    public String getCANIF() throws RemoteException {
        return null;
    }

    /**
     * Normal start:     110001010110001100
     * Engine off start: 010001010110000107
     */
    @Override
    public String getCarIF() throws RemoteException {
        return "fakeCar!asdsadasdasdaadasd";
    }

    @Override
    public int getCarSpeed() throws RemoteException {
        return 0;
    }

    @Override
    public boolean getDrivingLockOut() throws RemoteException {
        return false;
    }

    @Override
    public int getEngineerNoticeDrivingLockOut() throws RemoteException {
        return 0;
    }

    @Override
    public int getILLPWM() throws RemoteException {
        return 0;
    }

    @Override
    public void notifyHeadLampCondition() throws RemoteException {

    }

    @Override
    public void registerCarIFBootListener(ICarIFBootListener iCarIFBootListener) throws RemoteException {

    }

    @Override
    public void registerCarIFListener(ICarIFListener iCarIFListener) throws RemoteException {

    }

    @Override
    public void registerCarInfoListener(ICarInfoListener iCarInfoListener) throws RemoteException {

    }

    @Override
    public void setEngineerNoticeDrivingLockOut(int i) throws RemoteException {

    }

    @Override
    public void unRegisterCarIFBootListener(ICarIFBootListener iCarIFBootListener) throws RemoteException {

    }

    @Override
    public void unRegisterCarIFListener(ICarIFListener iCarIFListener) throws RemoteException {

    }

    @Override
    public void unRegisterCarInfoListener(ICarInfoListener iCarInfoListener) throws RemoteException {

    }

    @Override
    public IBinder asBinder() {
        return new IBinder() {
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

            @Override
            public IInterface queryLocalInterface(String descriptor) {
                return null;
            }

            @Override
            public void dump(FileDescriptor fd, String[] args) throws RemoteException {

            }

            @Override
            public void dumpAsync(FileDescriptor fd, String[] args) throws RemoteException {

            }

            @Override
            public boolean transact(int code,  Parcel data, Parcel reply, int flags) throws RemoteException {
                return false;
            }

            @Override
            public void linkToDeath( IBinder.DeathRecipient recipient, int flags) throws RemoteException {

            }

            @Override
            public boolean unlinkToDeath( IBinder.DeathRecipient recipient, int flags) {
                return false;
            }
        };
    }
}
