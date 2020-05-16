package com.lge.ivi.engineer;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IEngineerManager extends IInterface {

    public abstract class Stub extends Binder implements IEngineerManager {
        public Stub() {
            attachInterface(this, "com.lge.ivi.engineer.IEngineerManager");
        }

        public static IEngineerManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return new FakeEngineeringManager();
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.engineer.IEngineerManager");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IEngineerManager)) ? new C0122f(iBinder) : (IEngineerManager) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            boolean z = false;
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    sendMicomMsg(parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    String[] bTSystemInfo = getBTSystemInfo();
                    parcel2.writeNoException();
                    parcel2.writeStringArray(bTSystemInfo);
                    return true;
                case 3:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    String[] bTModuleInfo = getBTModuleInfo();
                    parcel2.writeNoException();
                    parcel2.writeStringArray(bTModuleInfo);
                    return true;
                case 4:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    String aDBConnectType = getADBConnectType();
                    parcel2.writeNoException();
                    parcel2.writeString(aDBConnectType);
                    return true;
                case 5:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    boolean aDBConnectType2 = setADBConnectType(parcel.readString());
                    parcel2.writeNoException();
                    if (aDBConnectType2) {
                        z = true;
                    }
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    boolean powerSleepMode = getPowerSleepMode();
                    parcel2.writeNoException();
                    if (powerSleepMode) {
                        z = true;
                    }
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    setMediaScannerCheckMode(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    dataFactoryReset();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    int[] badCount = getBadCount();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(badCount);
                    return true;
                case 10:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    String bTActiveProfInfo = getBTActiveProfInfo();
                    parcel2.writeNoException();
                    parcel2.writeString(bTActiveProfInfo);
                    return true;
                case 11:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    boolean bTMode = getBTMode(parcel.readInt());
                    parcel2.writeNoException();
                    if (bTMode) {
                        z = true;
                    }
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                case 12:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    int readInt = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    setBTMode(readInt, z);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    startDramTest();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    readRawRssi();
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    stopRawRssi();
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    changeHvacDisp();
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    setUpgradeCheckCarType(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    int upgradeCheckCarType = getUpgradeCheckCarType();
                    parcel2.writeNoException();
                    parcel2.writeInt(upgradeCheckCarType);
                    return true;
                case 19:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    String mKBDMONVersion = getMKBDMONVersion();
                    parcel2.writeNoException();
                    parcel2.writeString(mKBDMONVersion);
                    return true;
                case 20:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    requestExternalAMPVersion();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    setDevConnectivity(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    int devConnectivity = getDevConnectivity(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(devConnectivity);
                    return true;
                case 23:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    setANRCrashDialog(z);
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    boolean aNRCrashDialog = getANRCrashDialog();
                    parcel2.writeNoException();
                    if (aNRCrashDialog) {
                        z = true;
                    }
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                case 25:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    setRoboOnOff(z);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    boolean roboOnOff = getRoboOnOff();
                    parcel2.writeNoException();
                    if (roboOnOff) {
                        z = true;
                    }
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                case 27:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    setAutoToolOnOff(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 28:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    int autoToolOnOff = getAutoToolOnOff();
                    parcel2.writeNoException();
                    parcel2.writeInt(autoToolOnOff);
                    return true;
                case 29:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    setResourcePath(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 30:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    registerEngineerListener(com.lge.ivi.engineer.IEngineerListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 31:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    unregisterEngineerListener();
                    parcel2.writeNoException();
                    return true;
                case 32:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    registerEngineerBTListener(com.lge.ivi.engineer.IEngineerBTListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 33:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerManager");
                    unregisterEngineerBTListener();
                    parcel2.writeNoException();
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.engineer.IEngineerManager");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void changeHvacDisp() throws RemoteException;

    void dataFactoryReset();

    String getADBConnectType() throws RemoteException;

    boolean getANRCrashDialog();

    int getAutoToolOnOff() throws RemoteException;

    String getBTActiveProfInfo();

    boolean getBTMode(int i) throws RemoteException;

    String[] getBTModuleInfo();

    String[] getBTSystemInfo() throws RemoteException;

    int[] getBadCount();

    int getDevConnectivity(String str) throws RemoteException;

    String getMKBDMONVersion();

    boolean getPowerSleepMode() throws RemoteException;

    boolean getRoboOnOff();

    int getUpgradeCheckCarType() throws RemoteException;

    void readRawRssi() throws RemoteException;

    void registerEngineerBTListener(IEngineerBTListener iEngineerBTListener);

    void registerEngineerListener(IEngineerListener iEngineerListener);

    void requestExternalAMPVersion();

    void sendMicomMsg(int i, byte[] bArr) throws RemoteException;

    boolean setADBConnectType(String str);

    void setANRCrashDialog(boolean z) throws RemoteException;

    void setAutoToolOnOff(int i);

    void setBTMode(int i, boolean z) throws RemoteException;

    void setDevConnectivity(String str, int i);

    void setMediaScannerCheckMode(String str) throws RemoteException;

    void setResourcePath(String str);

    void setRoboOnOff(boolean z) throws RemoteException;

    void setUpgradeCheckCarType(int i);

    void startDramTest() throws RemoteException;

    void stopRawRssi() throws RemoteException;

    void unregisterEngineerBTListener() throws RemoteException;

    void unregisterEngineerListener();
}
