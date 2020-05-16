package com.lge.ivi.engineer;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IEngineerListener extends IInterface {

    public abstract class Stub extends Binder implements IEngineerListener {
        public Stub() {
            attachInterface(this, "com.lge.ivi.engineer.IEngineerListener");
        }

        public static IEngineerListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.lge.ivi.engineer.IEngineerListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IEngineerListener)) ? new C0121e(iBinder) : (IEngineerListener) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getAMInfo(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 2:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getFMInfo(parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getGainInfo(parcel.createByteArray());
                    return true;
                case 4:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getBeepVolInfo(parcel.readInt());
                    return true;
                case 5:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getBeepFreqInfo(parcel.readInt());
                    return true;
                case 6:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getCanDbVersionInfo(parcel.readString());
                    return true;
                case 7:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getMKBDMONVerInfo(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 8:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getExternalAMPVerInfo(parcel.readString());
                    return true;
                case 9:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getWatchdogInfo(parcel.readInt());
                    return true;
                case 10:
                    parcel.enforceInterface("com.lge.ivi.engineer.IEngineerListener");
                    getDSPVersionInfo(parcel.readString());
                    return true;
                case 1598968902:
                    parcel2.writeString("com.lge.ivi.engineer.IEngineerListener");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void getAMInfo(int i, int i2, int i3, int i4, int i5, int i6) throws RemoteException;

    void getBeepFreqInfo(int i);

    void getBeepVolInfo(int i) throws RemoteException;

    void getCanDbVersionInfo(String str);

    void getDSPVersionInfo(String str) throws RemoteException;

    void getExternalAMPVerInfo(String str);

    void getFMInfo(double d, int i, int i2, int i3, int i4, int i5, int i6) throws RemoteException;

    void getGainInfo(byte[] bArr);

    void getMKBDMONVerInfo(int i, int i2, int i3, int i4, int i5, int i6) throws RemoteException;

    void getWatchdogInfo(int i);
}
