package com.lge.ivi.tms;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.lge.ivi.IVIMessage;

public interface ITmsManager extends IInterface {

    public static abstract class Stub extends Binder implements ITmsManager {
        private static final String DESCRIPTOR = "com.lge.ivi.tms.ITmsManager";
        static final int TRANSACTION_getACC = 1;
        static final int TRANSACTION_getAskCarIf = 62;
        static final int TRANSACTION_getBootStatus = 21;
        static final int TRANSACTION_getCanCluP00 = 29;
        static final int TRANSACTION_getCanCluPe00 = 25;
        static final int TRANSACTION_getCanCluPe01 = 26;
        static final int TRANSACTION_getCanCluPe02 = 27;
        static final int TRANSACTION_getCanCluPe03 = 28;
        static final int TRANSACTION_getCarIf = 20;
        static final int TRANSACTION_getCarType = 70;
        static final int TRANSACTION_getCfCluDisplaySpeed = 9;
        static final int TRANSACTION_getCfCluOdometer = 6;
        static final int TRANSACTION_getCfCluSpeedUnit = 8;
        static final int TRANSACTION_getCfCluVanz = 7;
        static final int TRANSACTION_getCfHcuHevRdy2Vcrm = 11;
        static final int TRANSACTION_getCfHcuRdy = 10;
        static final int TRANSACTION_getDatcP2 = 23;
        static final int TRANSACTION_getDatcPe06 = 24;
        static final int TRANSACTION_getDisplayState = 65;
        static final int TRANSACTION_getEVStatus = 78;
        static final int TRANSACTION_getEtcStatusChangeEvent = 63;
        static final int TRANSACTION_getGpsHead = 15;
        static final int TRANSACTION_getGpsLat = 12;
        static final int TRANSACTION_getGpsLon = 13;
        static final int TRANSACTION_getGpsType = 14;
        static final int TRANSACTION_getGwDatcP5 = 22;
        static final int TRANSACTION_getGwEvP03 = 30;
        static final int TRANSACTION_getGwEvP04 = 31;
        static final int TRANSACTION_getGwEvP05 = 32;
        static final int TRANSACTION_getGwEvP06 = 33;
        static final int TRANSACTION_getGwEvP07 = 34;
        static final int TRANSACTION_getGwEvP08 = 35;
        static final int TRANSACTION_getGwEvP10 = 36;
        static final int TRANSACTION_getGwPhevP01 = 37;
        static final int TRANSACTION_getIGN = 2;
        static final int TRANSACTION_getIGNAfter85s = 3;
        static final int TRANSACTION_getKeyInfo = 69;
        static final int TRANSACTION_getLocReport = 79;
        static final int TRANSACTION_getModemConnected = 68;
        static final int TRANSACTION_getMofCategoryValue = 17;
        static final int TRANSACTION_getMoving = 5;
        static final int TRANSACTION_getPowerState = 64;
        static final int TRANSACTION_getProvisionCategoryValue = 18;
        static final int TRANSACTION_getServiceActivation = 19;
        static final int TRANSACTION_getServiceCategoryValue = 16;
        static final int TRANSACTION_getSetupDataCall = 67;
        static final int TRANSACTION_getStationary = 4;
        static final int TRANSACTION_getTmuEventBCanDataBCMmsg17 = 59;
        static final int TRANSACTION_getTmuEventCCanDataBMS5 = 54;
        static final int TRANSACTION_getTmuEventCCanDataBMS9 = 55;
        static final int TRANSACTION_getTmuEventCCanDataDATC1 = 46;
        static final int TRANSACTION_getTmuEventCCanDataDATC3 = 47;
        static final int TRANSACTION_getTmuEventCCanDataHCU1 = 60;
        static final int TRANSACTION_getTmuEventCCanDataHCU13 = 61;
        static final int TRANSACTION_getTmuEventCCanDataHEV_CP5 = 41;
        static final int TRANSACTION_getTmuEventCCanDataTpms11 = 39;
        static final int TRANSACTION_getTmuEventHSCanDataBMS22 = 56;
        static final int TRANSACTION_getTmuEventHSCanDataBMS23 = 57;
        static final int TRANSACTION_getTmuEventHSCanDataBMS24 = 58;
        static final int TRANSACTION_getTmuEventHSCanDataDATC1 = 50;
        static final int TRANSACTION_getTmuEventHSCanDataDatcHuPe01 = 52;
        static final int TRANSACTION_getTmuEventHSCanDataDatcHuPe02 = 53;
        static final int TRANSACTION_getTmuEventHSCanDataEVCP5 = 38;
        static final int TRANSACTION_getTmuEventHSCanDataVCU1 = 51;
        static final int TRANSACTION_getTmuEventPCanDataCGWCP5 = 42;
        static final int TRANSACTION_getTmuEventPCanDataCLU13 = 43;
        static final int TRANSACTION_getTmuEventPCanDataCgwTpms11 = 40;
        static final int TRANSACTION_getTmuEventPCanDataDATC12 = 48;
        static final int TRANSACTION_getTmuEventPCanDataDATC13 = 49;
        static final int TRANSACTION_getTmuEventRemoteServiceTeleHeat_Def = 44;
        static final int TRANSACTION_getTmuEventRemoteServiceTeleHeat_Str = 45;
        static final int TRANSACTION_getURobotConnect = 66;
        static final int TRANSACTION_getVehicleStatus = 76;
        static final int TRANSACTION_registerTelematicsServiceListener = 82;
        static final int TRANSACTION_sendCANMessage = 80;
        static final int TRANSACTION_setVICancelPOPUP = 81;
        static final int TRANSACTION_syncEVStatus = 77;
        static final int TRANSACTION_syncMessageCGWCP5 = 72;
        static final int TRANSACTION_syncMessageDATC = 74;
        static final int TRANSACTION_syncMessageRemoteService = 71;
        static final int TRANSACTION_syncMessageTPMS11 = 73;
        static final int TRANSACTION_syncVehicleStatus = 75;
        static final int TRANSACTION_unRegisterTelematicsServiceListener = 83;

        private static class Proxy implements ITmsManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            public int getACC() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getIGN() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getIGNAfter85s() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getStationary() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getMoving() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfCluOdometer() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfCluVanz() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfCluSpeedUnit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfCluDisplaySpeed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfHcuRdy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfHcuHevRdy2Vcrm() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public double getGpsLat() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readDouble();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public double getGpsLon() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readDouble();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getGpsType() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getGpsHead() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getServiceCategoryValue(String parameter, String category) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(parameter);
                    _data.writeString(category);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public String getMofCategoryValue(String parameter, String category) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(parameter);
                    _data.writeString(category);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readString();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public String getProvisionCategoryValue(String parameter, String category) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(parameter);
                    _data.writeString(category);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readString();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getServiceActivation() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getCarIf() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            // TmuEventServiceBootStatus ?
            public IVIMessage getBootStatus() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwDatcP5() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getDatcP2() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getDatcPe06() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getCanCluPe00() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getCanCluPe01() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getCanCluPe02() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getCanCluPe03() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getCanCluP00() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwEvP03() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwEvP04() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwEvP05() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwEvP06() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwEvP07() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwEvP08() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwEvP10() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getGwPhevP01() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataEVCP5() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataTpms11() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventPCanDataCgwTpms11() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataHEV_CP5() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventPCanDataCGWCP5() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventPCanDataCLU13() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventRemoteServiceTeleHeat_Def() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventRemoteServiceTeleHeat_Str() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataDATC1() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataDATC3() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventPCanDataDATC12() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventPCanDataDATC13() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataDATC1() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataVCU1() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataDatcHuPe01() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataDatcHuPe02() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataBMS5() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataBMS9() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataBMS22() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataBMS23() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventHSCanDataBMS24() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventBCanDataBCMmsg17() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataHCU1() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getTmuEventCCanDataHCU13() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getAskCarIf() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getEtcStatusChangeEvent() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = (IVIMessage) IVIMessage.CREATOR.createFromParcel(_reply);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public boolean getPowerState() throws RemoteException {
                boolean _result = false;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = true;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public boolean getDisplayState() throws RemoteException {
                boolean _result = false;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = true;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public boolean getURobotConnect() throws RemoteException {
                boolean _result = false;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = true;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public boolean getSetupDataCall() throws RemoteException {
                boolean _result = false;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = true;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public boolean getModemConnected() throws RemoteException {
                boolean _result = false;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = true;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public boolean getKeyInfo() throws RemoteException {
                boolean _result = false;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        _result = true;
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public String getCarType() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readString();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void syncMessageRemoteService() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void syncMessageCGWCP5() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void syncMessageTPMS11() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void syncMessageDATC() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void syncVehicleStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public String getVehicleStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readString();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void syncEVStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public String getEVStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readString();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public String getLocReport() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readString();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendCANMessage(IVIMessage message) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (message != null) {
                        _data.writeInt(1);
                        message.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void setVICancelPOPUP() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerTelematicsServiceListener(int[] ids, ITelematicsInfoListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(ids);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unRegisterTelematicsServiceListener(ITelematicsInfoListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ITmsManager asInterface(IBinder obj) {
            if (obj == null) {
                return new FakeITmsManager();
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof ITmsManager)) {
                return new Proxy(obj);
            }
            return (ITmsManager) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            IVIMessage _arg0;
            int i = 0;
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    int _result = getACC();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    int _result2 = getIGN();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    int _result3 = getIGNAfter85s();
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    int _result4 = getStationary();
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    int _result5 = getMoving();
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    int _result6 = getCfCluOdometer();
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    int _result7 = getCfCluVanz();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    int _result8 = getCfCluSpeedUnit();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    int _result9 = getCfCluDisplaySpeed();
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 10:
                    data.enforceInterface(DESCRIPTOR);
                    int _result10 = getCfHcuRdy();
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 11:
                    data.enforceInterface(DESCRIPTOR);
                    int _result11 = getCfHcuHevRdy2Vcrm();
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 12:
                    data.enforceInterface(DESCRIPTOR);
                    double _result12 = getGpsLat();
                    reply.writeNoException();
                    reply.writeDouble(_result12);
                    return true;
                case 13:
                    data.enforceInterface(DESCRIPTOR);
                    double _result13 = getGpsLon();
                    reply.writeNoException();
                    reply.writeDouble(_result13);
                    return true;
                case 14:
                    data.enforceInterface(DESCRIPTOR);
                    int _result14 = getGpsType();
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 15:
                    data.enforceInterface(DESCRIPTOR);
                    int _result15 = getGpsHead();
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 16:
                    data.enforceInterface(DESCRIPTOR);
                    int _result16 = getServiceCategoryValue(data.readString(), data.readString());
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 17:
                    data.enforceInterface(DESCRIPTOR);
                    String _result17 = getMofCategoryValue(data.readString(), data.readString());
                    reply.writeNoException();
                    reply.writeString(_result17);
                    return true;
                case 18:
                    data.enforceInterface(DESCRIPTOR);
                    String _result18 = getProvisionCategoryValue(data.readString(), data.readString());
                    reply.writeNoException();
                    reply.writeString(_result18);
                    return true;
                case 19:
                    data.enforceInterface(DESCRIPTOR);
                    int _result19 = getServiceActivation();
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 20:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result20 = getCarIf();
                    reply.writeNoException();
                    if (_result20 != null) {
                        reply.writeInt(1);
                        _result20.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 21:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result21 = getBootStatus();
                    reply.writeNoException();
                    if (_result21 != null) {
                        reply.writeInt(1);
                        _result21.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 22:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result22 = getGwDatcP5();
                    reply.writeNoException();
                    if (_result22 != null) {
                        reply.writeInt(1);
                        _result22.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 23:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result23 = getDatcP2();
                    reply.writeNoException();
                    if (_result23 != null) {
                        reply.writeInt(1);
                        _result23.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 24:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result24 = getDatcPe06();
                    reply.writeNoException();
                    if (_result24 != null) {
                        reply.writeInt(1);
                        _result24.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 25:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result25 = getCanCluPe00();
                    reply.writeNoException();
                    if (_result25 != null) {
                        reply.writeInt(1);
                        _result25.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 26:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result26 = getCanCluPe01();
                    reply.writeNoException();
                    if (_result26 != null) {
                        reply.writeInt(1);
                        _result26.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 27:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result27 = getCanCluPe02();
                    reply.writeNoException();
                    if (_result27 != null) {
                        reply.writeInt(1);
                        _result27.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 28:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result28 = getCanCluPe03();
                    reply.writeNoException();
                    if (_result28 != null) {
                        reply.writeInt(1);
                        _result28.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 29:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result29 = getCanCluP00();
                    reply.writeNoException();
                    if (_result29 != null) {
                        reply.writeInt(1);
                        _result29.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 30:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result30 = getGwEvP03();
                    reply.writeNoException();
                    if (_result30 != null) {
                        reply.writeInt(1);
                        _result30.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 31:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result31 = getGwEvP04();
                    reply.writeNoException();
                    if (_result31 != null) {
                        reply.writeInt(1);
                        _result31.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 32:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result32 = getGwEvP05();
                    reply.writeNoException();
                    if (_result32 != null) {
                        reply.writeInt(1);
                        _result32.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 33:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result33 = getGwEvP06();
                    reply.writeNoException();
                    if (_result33 != null) {
                        reply.writeInt(1);
                        _result33.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 34:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result34 = getGwEvP07();
                    reply.writeNoException();
                    if (_result34 != null) {
                        reply.writeInt(1);
                        _result34.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 35:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result35 = getGwEvP08();
                    reply.writeNoException();
                    if (_result35 != null) {
                        reply.writeInt(1);
                        _result35.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 36:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result36 = getGwEvP10();
                    reply.writeNoException();
                    if (_result36 != null) {
                        reply.writeInt(1);
                        _result36.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 37:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result37 = getGwPhevP01();
                    reply.writeNoException();
                    if (_result37 != null) {
                        reply.writeInt(1);
                        _result37.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 38:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result38 = getTmuEventHSCanDataEVCP5();
                    reply.writeNoException();
                    if (_result38 != null) {
                        reply.writeInt(1);
                        _result38.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 39:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result39 = getTmuEventCCanDataTpms11();
                    reply.writeNoException();
                    if (_result39 != null) {
                        reply.writeInt(1);
                        _result39.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 40:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result40 = getTmuEventPCanDataCgwTpms11();
                    reply.writeNoException();
                    if (_result40 != null) {
                        reply.writeInt(1);
                        _result40.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 41:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result41 = getTmuEventCCanDataHEV_CP5();
                    reply.writeNoException();
                    if (_result41 != null) {
                        reply.writeInt(1);
                        _result41.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 42:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result42 = getTmuEventPCanDataCGWCP5();
                    reply.writeNoException();
                    if (_result42 != null) {
                        reply.writeInt(1);
                        _result42.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 43:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result43 = getTmuEventPCanDataCLU13();
                    reply.writeNoException();
                    if (_result43 != null) {
                        reply.writeInt(1);
                        _result43.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 44:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result44 = getTmuEventRemoteServiceTeleHeat_Def();
                    reply.writeNoException();
                    if (_result44 != null) {
                        reply.writeInt(1);
                        _result44.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 45:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result45 = getTmuEventRemoteServiceTeleHeat_Str();
                    reply.writeNoException();
                    if (_result45 != null) {
                        reply.writeInt(1);
                        _result45.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 46:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result46 = getTmuEventCCanDataDATC1();
                    reply.writeNoException();
                    if (_result46 != null) {
                        reply.writeInt(1);
                        _result46.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 47:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result47 = getTmuEventCCanDataDATC3();
                    reply.writeNoException();
                    if (_result47 != null) {
                        reply.writeInt(1);
                        _result47.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 48:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result48 = getTmuEventPCanDataDATC12();
                    reply.writeNoException();
                    if (_result48 != null) {
                        reply.writeInt(1);
                        _result48.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 49:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result49 = getTmuEventPCanDataDATC13();
                    reply.writeNoException();
                    if (_result49 != null) {
                        reply.writeInt(1);
                        _result49.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 50:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result50 = getTmuEventHSCanDataDATC1();
                    reply.writeNoException();
                    if (_result50 != null) {
                        reply.writeInt(1);
                        _result50.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 51:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result51 = getTmuEventHSCanDataVCU1();
                    reply.writeNoException();
                    if (_result51 != null) {
                        reply.writeInt(1);
                        _result51.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 52:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result52 = getTmuEventHSCanDataDatcHuPe01();
                    reply.writeNoException();
                    if (_result52 != null) {
                        reply.writeInt(1);
                        _result52.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 53:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result53 = getTmuEventHSCanDataDatcHuPe02();
                    reply.writeNoException();
                    if (_result53 != null) {
                        reply.writeInt(1);
                        _result53.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 54:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result54 = getTmuEventCCanDataBMS5();
                    reply.writeNoException();
                    if (_result54 != null) {
                        reply.writeInt(1);
                        _result54.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 55:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result55 = getTmuEventCCanDataBMS9();
                    reply.writeNoException();
                    if (_result55 != null) {
                        reply.writeInt(1);
                        _result55.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 56:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result56 = getTmuEventHSCanDataBMS22();
                    reply.writeNoException();
                    if (_result56 != null) {
                        reply.writeInt(1);
                        _result56.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 57:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result57 = getTmuEventHSCanDataBMS23();
                    reply.writeNoException();
                    if (_result57 != null) {
                        reply.writeInt(1);
                        _result57.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 58:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result58 = getTmuEventHSCanDataBMS24();
                    reply.writeNoException();
                    if (_result58 != null) {
                        reply.writeInt(1);
                        _result58.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 59:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result59 = getTmuEventBCanDataBCMmsg17();
                    reply.writeNoException();
                    if (_result59 != null) {
                        reply.writeInt(1);
                        _result59.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 60:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result60 = getTmuEventCCanDataHCU1();
                    reply.writeNoException();
                    if (_result60 != null) {
                        reply.writeInt(1);
                        _result60.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 61:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result61 = getTmuEventCCanDataHCU13();
                    reply.writeNoException();
                    if (_result61 != null) {
                        reply.writeInt(1);
                        _result61.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 62:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result62 = getAskCarIf();
                    reply.writeNoException();
                    if (_result62 != null) {
                        reply.writeInt(1);
                        _result62.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 63:
                    data.enforceInterface(DESCRIPTOR);
                    IVIMessage _result63 = getEtcStatusChangeEvent();
                    reply.writeNoException();
                    if (_result63 != null) {
                        reply.writeInt(1);
                        _result63.writeToParcel(reply, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    reply.writeInt(0);
                    return true;
                case 64:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _result64 = getPowerState();
                    reply.writeNoException();
                    if (_result64) {
                        i = 1;
                    }
                    reply.writeInt(i);
                    return true;
                case 65:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _result65 = getDisplayState();
                    reply.writeNoException();
                    if (_result65) {
                        i = 1;
                    }
                    reply.writeInt(i);
                    return true;
                case 66:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _result66 = getURobotConnect();
                    reply.writeNoException();
                    if (_result66) {
                        i = 1;
                    }
                    reply.writeInt(i);
                    return true;
                case 67:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _result67 = getSetupDataCall();
                    reply.writeNoException();
                    if (_result67) {
                        i = 1;
                    }
                    reply.writeInt(i);
                    return true;
                case 68:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _result68 = getModemConnected();
                    reply.writeNoException();
                    if (_result68) {
                        i = 1;
                    }
                    reply.writeInt(i);
                    return true;
                case 69:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _result69 = getKeyInfo();
                    reply.writeNoException();
                    if (_result69) {
                        i = 1;
                    }
                    reply.writeInt(i);
                    return true;
                case 70:
                    data.enforceInterface(DESCRIPTOR);
                    String _result70 = getCarType();
                    reply.writeNoException();
                    reply.writeString(_result70);
                    return true;
                case 71:
                    data.enforceInterface(DESCRIPTOR);
                    syncMessageRemoteService();
                    reply.writeNoException();
                    return true;
                case 72:
                    data.enforceInterface(DESCRIPTOR);
                    syncMessageCGWCP5();
                    reply.writeNoException();
                    return true;
                case 73:
                    data.enforceInterface(DESCRIPTOR);
                    syncMessageTPMS11();
                    reply.writeNoException();
                    return true;
                case 74:
                    data.enforceInterface(DESCRIPTOR);
                    syncMessageDATC();
                    reply.writeNoException();
                    return true;
                case 75:
                    data.enforceInterface(DESCRIPTOR);
                    syncVehicleStatus();
                    reply.writeNoException();
                    return true;
                case 76:
                    data.enforceInterface(DESCRIPTOR);
                    String _result71 = getVehicleStatus();
                    reply.writeNoException();
                    reply.writeString(_result71);
                    return true;
                case 77:
                    data.enforceInterface(DESCRIPTOR);
                    syncEVStatus();
                    reply.writeNoException();
                    return true;
                case 78:
                    data.enforceInterface(DESCRIPTOR);
                    String _result72 = getEVStatus();
                    reply.writeNoException();
                    reply.writeString(_result72);
                    return true;
                case 79:
                    data.enforceInterface(DESCRIPTOR);
                    String _result73 = getLocReport();
                    reply.writeNoException();
                    reply.writeString(_result73);
                    return true;
                case 80:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg0 = (IVIMessage) IVIMessage.CREATOR.createFromParcel(data);
                    } else {
                        _arg0 = null;
                    }
                    sendCANMessage(_arg0);
                    reply.writeNoException();
                    return true;
                case 81:
                    data.enforceInterface(DESCRIPTOR);
                    setVICancelPOPUP();
                    reply.writeNoException();
                    return true;
                case 82:
                    data.enforceInterface(DESCRIPTOR);
                    registerTelematicsServiceListener(data.createIntArray(), com.lge.ivi.tms.ITelematicsInfoListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 83:
                    data.enforceInterface(DESCRIPTOR);
                    unRegisterTelematicsServiceListener(com.lge.ivi.tms.ITelematicsInfoListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    int getACC() throws RemoteException;

    IVIMessage getAskCarIf() throws RemoteException;

    IVIMessage getBootStatus() throws RemoteException;

    IVIMessage getCanCluP00() throws RemoteException;

    IVIMessage getCanCluPe00() throws RemoteException;

    IVIMessage getCanCluPe01() throws RemoteException;

    IVIMessage getCanCluPe02() throws RemoteException;

    IVIMessage getCanCluPe03() throws RemoteException;

    //TMU_EVENT_B_CAN_CAR_IF ?
    IVIMessage getCarIf() throws RemoteException;

    String getCarType() throws RemoteException;

    int getCfCluDisplaySpeed() throws RemoteException;

    int getCfCluOdometer() throws RemoteException;

    int getCfCluSpeedUnit() throws RemoteException;

    int getCfCluVanz() throws RemoteException;

    int getCfHcuHevRdy2Vcrm() throws RemoteException;

    int getCfHcuRdy() throws RemoteException;

    IVIMessage getDatcP2() throws RemoteException;

    IVIMessage getDatcPe06() throws RemoteException;

    boolean getDisplayState() throws RemoteException;

    String getEVStatus() throws RemoteException;

    IVIMessage getEtcStatusChangeEvent() throws RemoteException;

    int getGpsHead() throws RemoteException;

    double getGpsLat() throws RemoteException;

    double getGpsLon() throws RemoteException;

    int getGpsType() throws RemoteException;

    IVIMessage getGwDatcP5() throws RemoteException;

    IVIMessage getGwEvP03() throws RemoteException;

    IVIMessage getGwEvP04() throws RemoteException;

    IVIMessage getGwEvP05() throws RemoteException;

    IVIMessage getGwEvP06() throws RemoteException;

    IVIMessage getGwEvP07() throws RemoteException;

    IVIMessage getGwEvP08() throws RemoteException;

    IVIMessage getGwEvP10() throws RemoteException;

    IVIMessage getGwPhevP01() throws RemoteException;

    int getIGN() throws RemoteException;

    int getIGNAfter85s() throws RemoteException;

    boolean getKeyInfo() throws RemoteException;

    String getLocReport() throws RemoteException;

    boolean getModemConnected() throws RemoteException;

    String getMofCategoryValue(String str, String str2) throws RemoteException;

    int getMoving() throws RemoteException;

    boolean getPowerState() throws RemoteException;

    String getProvisionCategoryValue(String str, String str2) throws RemoteException;

    int getServiceActivation() throws RemoteException;

    int getServiceCategoryValue(String str, String str2) throws RemoteException;

    boolean getSetupDataCall() throws RemoteException;

    int getStationary() throws RemoteException;

    IVIMessage getTmuEventBCanDataBCMmsg17() throws RemoteException;

    IVIMessage getTmuEventCCanDataBMS5() throws RemoteException;

    IVIMessage getTmuEventCCanDataBMS9() throws RemoteException;

    IVIMessage getTmuEventCCanDataDATC1() throws RemoteException;

    IVIMessage getTmuEventCCanDataDATC3() throws RemoteException;

    IVIMessage getTmuEventCCanDataHCU1() throws RemoteException;

    IVIMessage getTmuEventCCanDataHCU13() throws RemoteException;

    IVIMessage getTmuEventCCanDataHEV_CP5() throws RemoteException;

    IVIMessage getTmuEventCCanDataTpms11() throws RemoteException;

    IVIMessage getTmuEventHSCanDataBMS22() throws RemoteException;

    IVIMessage getTmuEventHSCanDataBMS23() throws RemoteException;

    IVIMessage getTmuEventHSCanDataBMS24() throws RemoteException;

    IVIMessage getTmuEventHSCanDataDATC1() throws RemoteException;

    IVIMessage getTmuEventHSCanDataDatcHuPe01() throws RemoteException;

    IVIMessage getTmuEventHSCanDataDatcHuPe02() throws RemoteException;

    IVIMessage getTmuEventHSCanDataEVCP5() throws RemoteException;

    IVIMessage getTmuEventHSCanDataVCU1() throws RemoteException;

    IVIMessage getTmuEventPCanDataCGWCP5() throws RemoteException;

    IVIMessage getTmuEventPCanDataCLU13() throws RemoteException;

    IVIMessage getTmuEventPCanDataCgwTpms11() throws RemoteException;

    IVIMessage getTmuEventPCanDataDATC12() throws RemoteException;

    IVIMessage getTmuEventPCanDataDATC13() throws RemoteException;

    IVIMessage getTmuEventRemoteServiceTeleHeat_Def() throws RemoteException;

    IVIMessage getTmuEventRemoteServiceTeleHeat_Str() throws RemoteException;

    boolean getURobotConnect() throws RemoteException;

    String getVehicleStatus() throws RemoteException;

    void registerTelematicsServiceListener(int[] iArr, ITelematicsInfoListener iTelematicsInfoListener) throws RemoteException;

    void sendCANMessage(IVIMessage iVIMessage) throws RemoteException;

    void setVICancelPOPUP() throws RemoteException;

    void syncEVStatus() throws RemoteException;

    void syncMessageCGWCP5() throws RemoteException;

    void syncMessageDATC() throws RemoteException;

    void syncMessageRemoteService() throws RemoteException;

    void syncMessageTPMS11() throws RemoteException;

    void syncVehicleStatus() throws RemoteException;

    void unRegisterTelematicsServiceListener(ITelematicsInfoListener iTelematicsInfoListener) throws RemoteException;
}
