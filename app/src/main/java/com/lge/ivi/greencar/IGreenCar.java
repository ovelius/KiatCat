package com.lge.ivi.greencar;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.lge.ivi.IVIMessage;

public interface IGreenCar extends IInterface {

    public static abstract class Stub extends Binder implements IGreenCar {
        private static final String DESCRIPTOR = "com.lge.ivi.greencar.IGreenCar";
        static final int TRANSACTION_InitGreeCarService = 260;
        static final int TRANSACTION_dismissPopup = 2;
        static final int TRANSACTION_getAverageFuelEfficiency = 10;
        static final int TRANSACTION_getBatteryChargePersent = 67;
        static final int TRANSACTION_getBatteryChargeTime120V = 68;
        static final int TRANSACTION_getBatteryChargeTime240V = 69;
        static final int TRANSACTION_getBatteryLevel = 4;
        static final int TRANSACTION_getBatteryPersent = 5;
        static final int TRANSACTION_getBootingType = 1;
        static final int TRANSACTION_getCFObcChgStopAlram = 126;
        static final int TRANSACTION_getCFObcGpsChgInCurMode = 127;
        static final int TRANSACTION_getCFVcuCO2Rdc = 181;
        static final int TRANSACTION_getCFVcuCO2RdcTripDist = 180;
        static final int TRANSACTION_getCFVcuEcoSco = 116;
        static final int TRANSACTION_getCFVcuFueEffStat = 117;
        static final int TRANSACTION_getCFVcuGpsSchedChgAir = 125;
        static final int TRANSACTION_getCFVcuHighFueEffPc = 118;
        static final int TRANSACTION_getCFVcuLowFueEffPc = 120;
        static final int TRANSACTION_getCFVcuNorFueEffPc = 119;
        static final int TRANSACTION_getCOdometer = 64;
        static final int TRANSACTION_getCRBmsHeatPwrMonConW = 182;
        static final int TRANSACTION_getCRBmsHeatPwrSumWh = 183;
        static final int TRANSACTION_getCRDatcBatteryCompPwrConW = 81;
        static final int TRANSACTION_getCRDatcBatteryPowSumWh = 82;
        static final int TRANSACTION_getCanCluP02CrVcuEcoSco = 111;
        static final int TRANSACTION_getCanCluPe00CfVcuEvRdy = 115;
        static final int TRANSACTION_getCanCluPe00CfVcuLdx12VCharge = 114;
        static final int TRANSACTION_getCanCluPe00CfVcuRdy = 113;
        static final int TRANSACTION_getCfBmsFstCha = 102;
        static final int TRANSACTION_getCfBmsFstEvseFltAlram = 108;
        static final int TRANSACTION_getCfClu1DCPwrCspDrvHis = 112;
        static final int TRANSACTION_getCfCluAvgFclDrvInfo = 9;
        static final int TRANSACTION_getCfCluAvgFclDrvInfoReset = 8;
        static final int TRANSACTION_getCfEvDepartSet1DefrostCtr = 147;
        static final int TRANSACTION_getCfEvDepartSet1Enable = 142;
        static final int TRANSACTION_getCfEvDepartSet1PreCondSet = 146;
        static final int TRANSACTION_getCfEvDepartSet1TempUnit = 144;
        static final int TRANSACTION_getCfEvDepartSet1Week = 143;
        static final int TRANSACTION_getCfEvDepartSet2DefrostCtr = 155;
        static final int TRANSACTION_getCfEvDepartSet2Enable = 150;
        static final int TRANSACTION_getCfEvDepartSet2PreCondSet = 154;
        static final int TRANSACTION_getCfEvDepartSet2TempUnit = 152;
        static final int TRANSACTION_getCfEvDepartSet2Week = 151;
        static final int TRANSACTION_getCfHcuHevRdy = 59;
        static final int TRANSACTION_getCfHcuRdy = 58;
        static final int TRANSACTION_getCfObcDCChargingStat = 123;
        static final int TRANSACTION_getCfObcEvseInCurMode = 121;
        static final int TRANSACTION_getCfObcIccbInCurMode = 122;
        static final int TRANSACTION_getCfObcRdy = 124;
        static final int TRANSACTION_getCfVcuAirconCtr = 98;
        static final int TRANSACTION_getCfVcuAvnDteCalc = 96;
        static final int TRANSACTION_getCfVcuDteOff = 101;
        static final int TRANSACTION_getCfVcuGpsSchedUpdateRq = 170;
        static final int TRANSACTION_getCfVcuLowSocAlert = 139;
        static final int TRANSACTION_getCfVcuLowSocLp = 137;
        static final int TRANSACTION_getChargeRemainedTimemin = 73;
        static final int TRANSACTION_getChargeStatus = 70;
        static final int TRANSACTION_getCluOdometer = 65;
        static final int TRANSACTION_getCluP02CfVcuPgmRun5 = 110;
        static final int TRANSACTION_getCluTripUnit = 66;
        static final int TRANSACTION_getCrBmsEvEnergyCapa = 159;
        static final int TRANSACTION_getCrBmsQcChgRemainedTimeMin = 103;
        static final int TRANSACTION_getCrBmsRealScChgRemTime = 158;
        static final int TRANSACTION_getCrBmsScChgRemTimeICCBDom = 156;
        static final int TRANSACTION_getCrBmsScChgRemTimeICCBEuro = 157;
        static final int TRANSACTION_getCrBmsTgSocGpsChg = 109;
        static final int TRANSACTION_getCrBmsTgSocQcChg = 74;
        static final int TRANSACTION_getCrBmsTgSocScChg = 75;
        static final int TRANSACTION_getCrBmsWinterMode = 171;
        static final int TRANSACTION_getCrDatcAcnCompPwrConW = 107;
        static final int TRANSACTION_getCrDatcClimatePowSumWh = 161;
        static final int TRANSACTION_getCrDatcPtcPwrConW = 138;
        static final int TRANSACTION_getCrEvChgCtrMode = 136;
        static final int TRANSACTION_getCrEvDepartSet1Hour = 141;
        static final int TRANSACTION_getCrEvDepartSet1Min = 140;
        static final int TRANSACTION_getCrEvDepartSet1TempSet = 145;
        static final int TRANSACTION_getCrEvDepartSet2Hour = 149;
        static final int TRANSACTION_getCrEvDepartSet2Min = 148;
        static final int TRANSACTION_getCrEvDepartSet2TempSet = 153;
        static final int TRANSACTION_getCrEvEconEndHrWeekDay = 131;
        static final int TRANSACTION_getCrEvEconEndHrWeekEnd = 135;
        static final int TRANSACTION_getCrEvEconEndMinWeekDay = 130;
        static final int TRANSACTION_getCrEvEconEndMinWeekEnd = 134;
        static final int TRANSACTION_getCrEvEconStHrWeekDay = 129;
        static final int TRANSACTION_getCrEvEconStHrWeekEnd = 133;
        static final int TRANSACTION_getCrEvEconStMinWeekDay = 128;
        static final int TRANSACTION_getCrEvEconStMinWeekEnd = 132;
        static final int TRANSACTION_getCrEvSchedChgEndDay = 168;
        static final int TRANSACTION_getCrEvSchedChgEndHr = 167;
        static final int TRANSACTION_getCrEvSchedChgEndMin = 166;
        static final int TRANSACTION_getCrEvSchedChgStDay = 165;
        static final int TRANSACTION_getCrEvSchedChgStHr = 164;
        static final int TRANSACTION_getCrEvSchedChgStMin = 169;
        static final int TRANSACTION_getCrLdcLoadPwrSum = 163;
        static final int TRANSACTION_getCrLdcPwrMonW = 106;
        static final int TRANSACTION_getCrMcuGenPowerWh = 162;
        static final int TRANSACTION_getCrMcuMotPowerWh = 160;
        static final int TRANSACTION_getCrMcuMotPwrAvnKw = 105;
        static final int TRANSACTION_getCrMcuMotPwrAvnKw10 = 172;
        static final int TRANSACTION_getCrVcuDistEmptyAddKm = 104;
        static final int TRANSACTION_getCrVcuDistEmptyKm = 100;
        static final int TRANSACTION_getCrVcuFatcCst = 97;
        static final int TRANSACTION_getCrVcuTgSocDteQcChg = 76;
        static final int TRANSACTION_getCrVcuTgSocDteScChg = 77;
        static final int TRANSACTION_getCurrentEcoLevel = 3;
        static final int TRANSACTION_getCurrentEnergyFlow = 6;
        static final int TRANSACTION_getDatcEvScnDisp = 80;
        static final int TRANSACTION_getDatcMainBlowerDisp = 78;
        static final int TRANSACTION_getDriveMode = 99;
        static final int TRANSACTION_getEVEcoClimateLimitStatus = 94;
        static final int TRANSACTION_getEVNormalClimateLimitStatus = 93;
        static final int TRANSACTION_getEVOdometry = 60;
        static final int TRANSACTION_getEVProgCharSet1 = 48;
        static final int TRANSACTION_getEVProgCharSet1StartHour = 42;
        static final int TRANSACTION_getEVProgCharSet1StartMin = 41;
        static final int TRANSACTION_getEVProgCharSet1StopData = 45;
        static final int TRANSACTION_getEVProgCharSet1StopHour = 44;
        static final int TRANSACTION_getEVProgCharSet1StopMin = 43;
        static final int TRANSACTION_getEVProgCharSet1StopOpt = 46;
        static final int TRANSACTION_getEVProgCharSet1Week = 47;
        static final int TRANSACTION_getEVProgCharSet2 = 56;
        static final int TRANSACTION_getEVProgCharSet2StartHour = 50;
        static final int TRANSACTION_getEVProgCharSet2StartMin = 49;
        static final int TRANSACTION_getEVProgCharSet2StopData = 53;
        static final int TRANSACTION_getEVProgCharSet2StopHour = 52;
        static final int TRANSACTION_getEVProgCharSet2StopMin = 51;
        static final int TRANSACTION_getEVProgCharSet2StopOpt = 54;
        static final int TRANSACTION_getEVProgCharSet2Week = 55;
        static final int TRANSACTION_getEVSEFaultFlag = 95;
        static final int TRANSACTION_getEVSportClimateLimitStatus = 92;
        static final int TRANSACTION_getEVVCUInvalidStatus = 173;
        static final int TRANSACTION_getEcoPotentialEco = 85;
        static final int TRANSACTION_getEcoPotentialNormal = 84;
        static final int TRANSACTION_getEcoPotentialSport = 83;
        static final int TRANSACTION_getFuelConsumptionType = 7;
        static final int TRANSACTION_getGasOdometry = 61;
        static final int TRANSACTION_getGraphEelctricMotor = 14;
        static final int TRANSACTION_getGraphFuelEfficiency = 13;
        static final int TRANSACTION_getHcuRdy = 57;
        static final int TRANSACTION_getHuEvP01 = 184;
        static final int TRANSACTION_getHuEvP01CrHuChgCtrMode = 239;
        static final int TRANSACTION_getHuEvP01CrHuEconEndHrWeekDay = 234;
        static final int TRANSACTION_getHuEvP01CrHuEconEndHrWeekEnd = 238;
        static final int TRANSACTION_getHuEvP01CrHuEconEndMinWeekDay = 233;
        static final int TRANSACTION_getHuEvP01CrHuEconEndMinWeekEnd = 237;
        static final int TRANSACTION_getHuEvP01CrHuEconStHrWeekDay = 232;
        static final int TRANSACTION_getHuEvP01CrHuEconStHrWeekEnd = 236;
        static final int TRANSACTION_getHuEvP01CrHuEconStMinWeekDay = 231;
        static final int TRANSACTION_getHuEvP01CrHuEconStMinWeekEnd = 235;
        static final int TRANSACTION_getHuEvP02 = 185;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet1DefrostCtr = 247;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet1Enable = 242;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet1PreCondSet = 246;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet1TempUnit = 244;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet1Week = 243;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet2DefrostCtr = 255;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet2Enable = 250;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet2PreCondSet = 254;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet2TempUnit = 252;
        static final int TRANSACTION_getHuEvP02CfHuDepartSet2Week = 251;
        static final int TRANSACTION_getHuEvP02CrHuDepartSet1Hour = 241;
        static final int TRANSACTION_getHuEvP02CrHuDepartSet1Min = 240;
        static final int TRANSACTION_getHuEvP02CrHuDepartSet1TempSet = 245;
        static final int TRANSACTION_getHuEvP02CrHuDepartSet2Hour = 249;
        static final int TRANSACTION_getHuEvP02CrHuDepartSet2Min = 248;
        static final int TRANSACTION_getHuEvP02CrHuDepartSet2TempSet = 253;
        static final int TRANSACTION_getHuEvPe00CEvClimateScnOnOff = 217;
        static final int TRANSACTION_getHuEvPe00CEvEcoClimateLimit = 213;
        static final int TRANSACTION_getHuEvPe00CEvEcoRegenrationLevel = 216;
        static final int TRANSACTION_getHuEvPe00CEvMaxSpeed = 218;
        static final int TRANSACTION_getHuEvPe00CEvNormalClimateLimit = 211;
        static final int TRANSACTION_getHuEvPe00CEvNormalRegenrationLevel = 214;
        static final int TRANSACTION_getHuEvPe00CEvSpeedLimitOnOff = 210;
        static final int TRANSACTION_getHuEvPe00CEvSportClimateLimit = 212;
        static final int TRANSACTION_getHuEvPe00CEvSportRegenrationLevel = 215;
        static final int TRANSACTION_getHuEvPe00CfObcEvseInCurModeState = 219;
        static final int TRANSACTION_getHuEvPe00CfObcIccbInCurModeState = 220;
        static final int TRANSACTION_getHuEvPe00CfTmuGpsChgInCurModeState = 178;
        static final int TRANSACTION_getHuEvPe00HuEvGpsSchedChgAir = 179;
        static final int TRANSACTION_getHuEvPe00HuEvGpsSchedState = 177;
        static final int TRANSACTION_getHuEvPe00HuEvGpsSchedUpdateRes = 176;
        static final int TRANSACTION_getHuGwE00 = 186;
        static final int TRANSACTION_getHuGwE00HuEvWinterMode = 175;
        static final int TRANSACTION_getHuGwE00HuTgSocGpsChgSet = 174;
        static final int TRANSACTION_getHuGwE00HuTgSocQcChgSet = 258;
        static final int TRANSACTION_getHuGwE00HuTgSocScChgSet = 259;
        static final int TRANSACTION_getHuGwP02CfTmuProgCharSet1 = 208;
        static final int TRANSACTION_getHuGwP02CfTmuProgCharSet2 = 209;
        static final int TRANSACTION_getHuGwP03CfTmuRoadType = 256;
        static final int TRANSACTION_getHuGwP03CrTmuDrvDistance = 257;
        static final int TRANSACTION_getHuGwP05CfTmuRdy = 221;
        static final int TRANSACTION_getHuPhevP00 = 187;
        static final int TRANSACTION_getHuPhevP00CfTmuProgCharSet1 = 222;
        static final int TRANSACTION_getHuPhevP00CfTmuProgCharSet1Mode = 223;
        static final int TRANSACTION_getHuPhevP00CfTmuProgCharSet1StopOpt = 229;
        static final int TRANSACTION_getHuPhevP00CfTmuProgCharSet1Week = 228;
        static final int TRANSACTION_getHuPhevP00CrTmuProgCharSet1StartHour = 224;
        static final int TRANSACTION_getHuPhevP00CrTmuProgCharSet1StartMin = 225;
        static final int TRANSACTION_getHuPhevP00CrTmuProgCharSet1StopData = 230;
        static final int TRANSACTION_getHuPhevP00CrTmuProgCharSet1StopHour = 226;
        static final int TRANSACTION_getHuPhevP00CrTmuProgCharSet1StopMin = 227;
        static final int TRANSACTION_getProgCharSet1 = 25;
        static final int TRANSACTION_getProgCharSet1Mode = 26;
        static final int TRANSACTION_getProgCharSet1StartHour = 17;
        static final int TRANSACTION_getProgCharSet1StartMin = 16;
        static final int TRANSACTION_getProgCharSet1StopData = 20;
        static final int TRANSACTION_getProgCharSet1StopHour = 19;
        static final int TRANSACTION_getProgCharSet1StopMin = 18;
        static final int TRANSACTION_getProgCharSet1StopOpt = 21;
        static final int TRANSACTION_getProgCharSet1Week = 24;
        static final int TRANSACTION_getProgCharSet4 = 22;
        static final int TRANSACTION_getProgCharSet4Mon = 23;
        static final int TRANSACTION_getProgConSet1 = 28;
        static final int TRANSACTION_getProgConSet1StartHour = 30;
        static final int TRANSACTION_getProgConSet1StartMin = 29;
        static final int TRANSACTION_getProgConSet1Week = 27;
        static final int TRANSACTION_getProgConSet2 = 35;
        static final int TRANSACTION_getProgConSet2StartHour = 37;
        static final int TRANSACTION_getProgConSet2StartMin = 36;
        static final int TRANSACTION_getProgConSet2Week = 34;
        static final int TRANSACTION_getRegenLevelEco = 90;
        static final int TRANSACTION_getRegenLevelNormal = 89;
        static final int TRANSACTION_getRegenLevelSport = 88;
        static final int TRANSACTION_getReservedclimateState = 79;
        static final int TRANSACTION_getSpeedLimitStatu = 87;
        static final int TRANSACTION_getStandardCharge = 71;
        static final int TRANSACTION_getStandardCharge120V = 72;
        static final int TRANSACTION_getTmuDefrostCtr1 = 32;
        static final int TRANSACTION_getTmuDefrostCtr2 = 39;
        static final int TRANSACTION_getTmuTempMd1 = 31;
        static final int TRANSACTION_getTmuTempMd2 = 38;
        static final int TRANSACTION_getTmuTempSet1 = 33;
        static final int TRANSACTION_getTmuTempSet2 = 40;
        static final int TRANSACTION_getTotalOdometry = 62;
        static final int TRANSACTION_getTripUnit = 63;
        static final int TRANSACTION_getUsedEelctricMotor = 12;
        static final int TRANSACTION_getUsedFuelEfficiency = 11;
        static final int TRANSACTION_getVCUInvalidStatus = 91;
        static final int TRANSACTION_getVehicleMaxSpeed = 86;
        static final int TRANSACTION_registerBatteryChargeListener = 275;
        static final int TRANSACTION_registerBatteryLevelListener = 263;
        static final int TRANSACTION_registerChargeReadyListener = 271;
        static final int TRANSACTION_registerChargeReservationListener = 269;
        static final int TRANSACTION_registerEVEcoInterfaceListener = 279;
        static final int TRANSACTION_registerEVEcoVCUInvalidStatusListener = 305;
        static final int TRANSACTION_registerEVPowerDisplayListener = 281;
        static final int TRANSACTION_registerEVScanDisplayListener = 277;
        static final int TRANSACTION_registerEcoLevelListener = 261;
        static final int TRANSACTION_registerEnergyFlowListener = 265;
        static final int TRANSACTION_registerFuelEconomyListener = 267;
        static final int TRANSACTION_registerGreenCarCanCluP02Listener = 283;
        static final int TRANSACTION_registerGreenCarCanCluPe00Listener = 285;
        static final int TRANSACTION_registerGreenCarGwEvP02Listener = 287;
        static final int TRANSACTION_registerGreenCarGwEvP06ExtraListener = 291;
        static final int TRANSACTION_registerGreenCarGwEvP06Listener = 289;
        static final int TRANSACTION_registerGreenCarGwEvP07Listener = 293;
        static final int TRANSACTION_registerGreenCarGwEvP08Listener = 295;
        static final int TRANSACTION_registerGreenCarGwEvP09Listener = 297;
        static final int TRANSACTION_registerGreenCarGwEvP10Listener = 299;
        static final int TRANSACTION_registerGreenCarGwEvP11Listener = 301;
        static final int TRANSACTION_registerGreenCarIVIMessageListener = 303;
        static final int TRANSACTION_registerOdometryListener = 273;
        static final int TRANSACTION_sendChargeReservationSet = 192;
        static final int TRANSACTION_sendChargeReservationSet01 = 193;
        static final int TRANSACTION_sendChargeReservationSet02 = 194;
        static final int TRANSACTION_sendCooperateReservationSet = 195;
        static final int TRANSACTION_sendCooperateReservationSet01 = 196;
        static final int TRANSACTION_sendCooperateReservationSet02 = 197;
        static final int TRANSACTION_sendEVLimitSetting = 200;
        static final int TRANSACTION_sendEVModeStateSetting = 201;
        static final int TRANSACTION_sendGraphresetResult = 15;
        static final int TRANSACTION_sendHuEvP01 = 188;
        static final int TRANSACTION_sendHuEvP01Setting = 202;
        static final int TRANSACTION_sendHuEvP02 = 189;
        static final int TRANSACTION_sendHuEvP02Setting = 203;
        static final int TRANSACTION_sendHuEvPe00MessageSetting = 207;
        static final int TRANSACTION_sendHuGwE00 = 190;
        static final int TRANSACTION_sendHuGwE00MessageSetting = 206;
        static final int TRANSACTION_sendHuGwE00Setting = 205;
        static final int TRANSACTION_sendHuGwP03Setting = 204;
        static final int TRANSACTION_sendHuPhevP00 = 191;
        static final int TRANSACTION_sendPHEVBatteryChargeSet = 199;
        static final int TRANSACTION_sendPHEVBatteryChargeTime = 198;
        static final int TRANSACTION_unregisterBatteryChargeListener = 276;
        static final int TRANSACTION_unregisterBatteryLevelListener = 264;
        static final int TRANSACTION_unregisterChargeReadyListener = 272;
        static final int TRANSACTION_unregisterChargeReservationListener = 270;
        static final int TRANSACTION_unregisterEVEcoInterfaceListener = 280;
        static final int TRANSACTION_unregisterEVEcoVCUInvalidStatusListener = 306;
        static final int TRANSACTION_unregisterEVPowerDisplayListener = 282;
        static final int TRANSACTION_unregisterEVScanDisplayListener = 278;
        static final int TRANSACTION_unregisterEcoLevelListener = 262;
        static final int TRANSACTION_unregisterEnergyFlowListener = 266;
        static final int TRANSACTION_unregisterFuelEconomyListener = 268;
        static final int TRANSACTION_unregisterGreenCarCanCluP02Listener = 284;
        static final int TRANSACTION_unregisterGreenCarCanCluPe00Listener = 286;
        static final int TRANSACTION_unregisterGreenCarGwEvP02Listener = 288;
        static final int TRANSACTION_unregisterGreenCarGwEvP06ExtraListener = 292;
        static final int TRANSACTION_unregisterGreenCarGwEvP06Listener = 290;
        static final int TRANSACTION_unregisterGreenCarGwEvP07Listener = 294;
        static final int TRANSACTION_unregisterGreenCarGwEvP08Listener = 296;
        static final int TRANSACTION_unregisterGreenCarGwEvP09Listener = 298;
        static final int TRANSACTION_unregisterGreenCarGwEvP10Listener = 300;
        static final int TRANSACTION_unregisterGreenCarGwEvP11Listener = 302;
        static final int TRANSACTION_unregisterGreenCarIVIMessageListener = 304;
        static final int TRANSACTION_unregisterOdometryListener = 274;

        private static class Proxy implements IGreenCar {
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

            public int getBootingType() throws RemoteException {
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

            public void dismissPopup() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCurrentEcoLevel() throws RemoteException {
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

            public int getBatteryLevel() throws RemoteException {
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

            public int getBatteryPersent() throws RemoteException {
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

            public int getCurrentEnergyFlow() throws RemoteException {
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

            public int getFuelConsumptionType() throws RemoteException {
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

            public int getCfCluAvgFclDrvInfoReset() throws RemoteException {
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

            public float getCfCluAvgFclDrvInfo() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getAverageFuelEfficiency() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getUsedFuelEfficiency() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getUsedEelctricMotor() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getGraphFuelEfficiency() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getGraphEelctricMotor() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendGraphresetResult(int parma1) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(parma1);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet1StartMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet1StartHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet1StopMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet1StopHour() throws RemoteException {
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

            public int getProgCharSet1StopData() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet1StopOpt() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet4() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet4Mon() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getProgCharSet1Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgCharSet1Mode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getProgConSet1Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgConSet1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgConSet1StartMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgConSet1StartHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getTmuTempMd1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getTmuDefrostCtr1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getTmuTempSet1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getProgConSet2Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgConSet2() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgConSet2StartMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getProgConSet2StartHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getTmuTempMd2() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getTmuDefrostCtr2() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getTmuTempSet2() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet1StartMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet1StartHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet1StopMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet1StopHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet1StopData() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet1StopOpt() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getEVProgCharSet1Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet2StartMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet2StartHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet2StopMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet2StopHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet2StopData() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet2StopOpt() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getEVProgCharSet2Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVProgCharSet2() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHcuRdy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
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
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfHcuHevRdy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVOdometry() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getGasOdometry() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getTotalOdometry() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getTripUnit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCOdometer() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCluOdometer() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCluTripUnit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getBatteryChargePersent() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getBatteryChargeTime120V() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getBatteryChargeTime240V() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getChargeStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getStandardCharge() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getStandardCharge120V() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getChargeRemainedTimemin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsTgSocQcChg() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsTgSocScChg() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrVcuTgSocDteQcChg() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrVcuTgSocDteScChg() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getDatcMainBlowerDisp() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getReservedclimateState() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getDatcEvScnDisp() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCRDatcBatteryCompPwrConW() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCRDatcBatteryPowSumWh() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEcoPotentialSport() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEcoPotentialNormal() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEcoPotentialEco() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getVehicleMaxSpeed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getSpeedLimitStatu() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getRegenLevelSport() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getRegenLevelNormal() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getRegenLevelEco() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getVCUInvalidStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVSportClimateLimitStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVNormalClimateLimitStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVEcoClimateLimitStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVSEFaultFlag() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfVcuAvnDteCalc() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrVcuFatcCst() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfVcuAirconCtr() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getDriveMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrVcuDistEmptyKm() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfVcuDteOff() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfBmsFstCha() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsQcChgRemainedTimeMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrVcuDistEmptyAddKm() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrMcuMotPwrAvnKw() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrLdcPwrMonW() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrDatcAcnCompPwrConW() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfBmsFstEvseFltAlram() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsTgSocGpsChg() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCluP02CfVcuPgmRun5() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCanCluP02CrVcuEcoSco() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfClu1DCPwrCspDrvHis() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(112, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCanCluPe00CfVcuRdy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCanCluPe00CfVcuLdx12VCharge() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCanCluPe00CfVcuEvRdy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuEcoSco() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuFueEffStat() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuHighFueEffPc() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuNorFueEffPc() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuLowFueEffPc() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfObcEvseInCurMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(121, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfObcIccbInCurMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfObcDCChargingStat() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfObcRdy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuGpsSchedChgAir() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFObcChgStopAlram() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFObcGpsChgInCurMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconStMinWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconStHrWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconEndMinWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconEndHrWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconStMinWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconStHrWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconEndMinWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvEconEndHrWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvChgCtrMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfVcuLowSocLp() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrDatcPtcPwrConW() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfVcuLowSocAlert() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(139, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvDepartSet1Min() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvDepartSet1Hour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet1Enable() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getCfEvDepartSet1Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(143, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet1TempUnit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getCrEvDepartSet1TempSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet1PreCondSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet1DefrostCtr() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvDepartSet2Min() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvDepartSet2Hour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet2Enable() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getCfEvDepartSet2Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet2TempUnit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getCrEvDepartSet2TempSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet2PreCondSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfEvDepartSet2DefrostCtr() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsScChgRemTimeICCBDom() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsScChgRemTimeICCBEuro() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsRealScChgRemTime() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(158, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsEvEnergyCapa() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrMcuMotPowerWh() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(160, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrDatcClimatePowSumWh() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(161, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrMcuGenPowerWh() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(162, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrLdcLoadPwrSum() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvSchedChgStHr() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(164, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvSchedChgStDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvSchedChgEndMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(166, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvSchedChgEndHr() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(167, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvSchedChgEndDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrEvSchedChgStMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCfVcuGpsSchedUpdateRq() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(170, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrBmsWinterMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCrMcuMotPwrAvnKw10() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getEVVCUInvalidStatus() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuGwE00HuTgSocGpsChgSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuGwE00HuEvWinterMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuGwE00HuEvWinterMode, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00HuEvGpsSchedUpdateRes() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(176, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00HuEvGpsSchedState() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(177, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CfTmuGpsChgInCurModeState() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(178, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00HuEvGpsSchedChgAir() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(179, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuCO2RdcTripDist() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(180, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCFVcuCO2Rdc() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(181, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCRBmsHeatPwrMonConW() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(182, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getCRBmsHeatPwrSumWh() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(183, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public IVIMessage getHuEvP01() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(184, _data, _reply, 0);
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

            public IVIMessage getHuEvP02() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(185, _data, _reply, 0);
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

            public IVIMessage getHuGwE00() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(186, _data, _reply, 0);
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

            public IVIMessage getHuPhevP00() throws RemoteException {
                IVIMessage _result;
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(187, _data, _reply, 0);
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

            public void sendHuEvP01(IVIMessage message) throws RemoteException {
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
                    this.mRemote.transact(Stub.TRANSACTION_sendHuEvP01, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuEvP02(IVIMessage message) throws RemoteException {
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
                    this.mRemote.transact(Stub.TRANSACTION_sendHuEvP02, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuGwE00(IVIMessage message) throws RemoteException {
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
                    this.mRemote.transact(Stub.TRANSACTION_sendHuGwE00, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuPhevP00(IVIMessage message) throws RemoteException {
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
                    this.mRemote.transact(Stub.TRANSACTION_sendHuPhevP00, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendChargeReservationSet(int mCharSet01, int mCharSet02) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mCharSet01);
                    _data.writeInt(mCharSet02);
                    this.mRemote.transact(192, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendChargeReservationSet01(int mCharSet, int mStartHour, int mStartMin, int mStopHour, int mStopMin, int[] mWeek, int mStopOpt, int mStopData) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mCharSet);
                    _data.writeInt(mStartHour);
                    _data.writeInt(mStartMin);
                    _data.writeInt(mStopHour);
                    _data.writeInt(mStopMin);
                    _data.writeIntArray(mWeek);
                    _data.writeInt(mStopOpt);
                    _data.writeInt(mStopData);
                    this.mRemote.transact(193, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendChargeReservationSet02(int mCharSet, int mStartHour, int mStartMin, int mStopHour, int mStopMin, int[] mWeek, int mStopOpt, int mStopData) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mCharSet);
                    _data.writeInt(mStartHour);
                    _data.writeInt(mStartMin);
                    _data.writeInt(mStopHour);
                    _data.writeInt(mStopMin);
                    _data.writeIntArray(mWeek);
                    _data.writeInt(mStopOpt);
                    _data.writeInt(mStopData);
                    this.mRemote.transact(194, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendCooperateReservationSet(int mSet01, int mSet02) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mSet01);
                    _data.writeInt(mSet02);
                    this.mRemote.transact(195, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendCooperateReservationSet01(int mSet, int mMin, int mHour, int[] mWeek, int mTempMd, int mDefrostCtr, float mTempSet) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mSet);
                    _data.writeInt(mMin);
                    _data.writeInt(mHour);
                    _data.writeIntArray(mWeek);
                    _data.writeInt(mTempMd);
                    _data.writeInt(mDefrostCtr);
                    _data.writeFloat(mTempSet);
                    this.mRemote.transact(196, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendCooperateReservationSet02(int mSet, int mMin, int mHour, int[] mWeek, int mTempMd, int mDefrostCtr, float mTempSet) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mSet);
                    _data.writeInt(mMin);
                    _data.writeInt(mHour);
                    _data.writeIntArray(mWeek);
                    _data.writeInt(mTempMd);
                    _data.writeInt(mDefrostCtr);
                    _data.writeFloat(mTempSet);
                    this.mRemote.transact(197, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendPHEVBatteryChargeTime(int mTmuRdy, int mHour, int mMin, int mSec, int mWeek) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mTmuRdy);
                    _data.writeInt(mHour);
                    _data.writeInt(mMin);
                    _data.writeInt(mSec);
                    _data.writeInt(mWeek);
                    this.mRemote.transact(198, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendPHEVBatteryChargeSet(int mCharSet, int mMode, int mStartHour, int mStartMin, int mStopHour, int mStopMin, int[] mWeek, int mStopOpt, int mStopData) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mCharSet);
                    _data.writeInt(mMode);
                    _data.writeInt(mStartHour);
                    _data.writeInt(mStartMin);
                    _data.writeInt(mStopHour);
                    _data.writeInt(mStopMin);
                    _data.writeIntArray(mWeek);
                    _data.writeInt(mStopOpt);
                    _data.writeInt(mStopData);
                    this.mRemote.transact(199, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendEVLimitSetting(int mSpeedLimitOnOff, int mNormalClimateLimit, int mSportClimateLimit, int mEcoClimateLimit, int mNormalRegenrationLevel, int mSportRegenrationLevel, int mEcoRegenrationLevel, int mClimateScnOnOff, int mMaxSpeed) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mSpeedLimitOnOff);
                    _data.writeInt(mNormalClimateLimit);
                    _data.writeInt(mSportClimateLimit);
                    _data.writeInt(mEcoClimateLimit);
                    _data.writeInt(mNormalRegenrationLevel);
                    _data.writeInt(mSportRegenrationLevel);
                    _data.writeInt(mEcoRegenrationLevel);
                    _data.writeInt(mClimateScnOnOff);
                    _data.writeInt(mMaxSpeed);
                    this.mRemote.transact(200, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendEVModeStateSetting(int mCfObcEvseInCurModeState, int mCfObcIccbInCurModeState) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mCfObcEvseInCurModeState);
                    _data.writeInt(mCfObcIccbInCurModeState);
                    this.mRemote.transact(201, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuEvP01Setting(int mCrHuEconStMinWeekDay, int mCrHuEconStHrWeekDay, int mCrHuEconEndMinWeekDay, int mCrHuEconEndHrWeekDay, int mCrHuEconStMinWeekEnd, int mCrHuEconStHrWeekEnd, int mCrHuEconEndMinWeekEnd, int mCrHuEconEndHrWeekEnd, int mCrHuChgCtrMode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mCrHuEconStMinWeekDay);
                    _data.writeInt(mCrHuEconStHrWeekDay);
                    _data.writeInt(mCrHuEconEndMinWeekDay);
                    _data.writeInt(mCrHuEconEndHrWeekDay);
                    _data.writeInt(mCrHuEconStMinWeekEnd);
                    _data.writeInt(mCrHuEconStHrWeekEnd);
                    _data.writeInt(mCrHuEconEndMinWeekEnd);
                    _data.writeInt(mCrHuEconEndHrWeekEnd);
                    _data.writeInt(mCrHuChgCtrMode);
                    this.mRemote.transact(202, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuEvP02Setting(int mSetting, int mMin, int mHour, int mEnable, int[] mWeek, int mTempUnit, float mTempSet, int mPreCondSet, int mDefrostCtr) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mSetting);
                    _data.writeInt(mMin);
                    _data.writeInt(mHour);
                    _data.writeInt(mEnable);
                    _data.writeIntArray(mWeek);
                    _data.writeInt(mTempUnit);
                    _data.writeFloat(mTempSet);
                    _data.writeInt(mPreCondSet);
                    _data.writeInt(mDefrostCtr);
                    this.mRemote.transact(203, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuGwP03Setting(int[] mCfTmuRoadType, int[] mCrTmuDrvDistance) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(mCfTmuRoadType);
                    _data.writeIntArray(mCrTmuDrvDistance);
                    this.mRemote.transact(204, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuGwE00Setting(int HuTgSocQcChgSet, int HuTgSocScChgSet) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(HuTgSocQcChgSet);
                    _data.writeInt(HuTgSocScChgSet);
                    this.mRemote.transact(205, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuGwE00MessageSetting(IVIMessage message) throws RemoteException {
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
                    this.mRemote.transact(Stub.TRANSACTION_sendHuGwE00MessageSetting, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void sendHuEvPe00MessageSetting(IVIMessage message) throws RemoteException {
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
                    this.mRemote.transact(Stub.TRANSACTION_sendHuEvPe00MessageSetting, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuGwP02CfTmuProgCharSet1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(208, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuGwP02CfTmuProgCharSet2() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuGwP02CfTmuProgCharSet2, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvSpeedLimitOnOff() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(210, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvNormalClimateLimit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvNormalClimateLimit, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvSportClimateLimit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvSportClimateLimit, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvEcoClimateLimit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvEcoClimateLimit, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvNormalRegenrationLevel() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvNormalRegenrationLevel, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvSportRegenrationLevel() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvSportRegenrationLevel, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvEcoRegenrationLevel() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvEcoRegenrationLevel, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvClimateScnOnOff() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvClimateScnOnOff, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CEvMaxSpeed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CEvMaxSpeed, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CfObcEvseInCurModeState() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CfObcEvseInCurModeState, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvPe00CfObcIccbInCurModeState() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvPe00CfObcIccbInCurModeState, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuGwP05CfTmuRdy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuGwP05CfTmuRdy, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CfTmuProgCharSet1() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CfTmuProgCharSet1, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CfTmuProgCharSet1Mode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CfTmuProgCharSet1Mode, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CrTmuProgCharSet1StartHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CrTmuProgCharSet1StartHour, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CrTmuProgCharSet1StartMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CrTmuProgCharSet1StartMin, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CrTmuProgCharSet1StopHour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CrTmuProgCharSet1StopHour, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CrTmuProgCharSet1StopMin() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CrTmuProgCharSet1StopMin, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getHuPhevP00CfTmuProgCharSet1Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CfTmuProgCharSet1Week, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CfTmuProgCharSet1StopOpt() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CfTmuProgCharSet1StopOpt, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuPhevP00CrTmuProgCharSet1StopData() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuPhevP00CrTmuProgCharSet1StopData, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconStMinWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconStMinWeekDay, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconStHrWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconStHrWeekDay, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconEndMinWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconEndMinWeekDay, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconEndHrWeekDay() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconEndHrWeekDay, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconStMinWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconStMinWeekEnd, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconStHrWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconStHrWeekEnd, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconEndMinWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconEndMinWeekEnd, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuEconEndHrWeekEnd() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuEconEndHrWeekEnd, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP01CrHuChgCtrMode() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP01CrHuChgCtrMode, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CrHuDepartSet1Min() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(240, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CrHuDepartSet1Hour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(241, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet1Enable() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(242, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getHuEvP02CfHuDepartSet1Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(243, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet1TempUnit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(244, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getHuEvP02CrHuDepartSet1TempSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP02CrHuDepartSet1TempSet, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet1PreCondSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP02CfHuDepartSet1PreCondSet, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet1DefrostCtr() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP02CfHuDepartSet1DefrostCtr, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CrHuDepartSet2Min() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP02CrHuDepartSet2Min, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CrHuDepartSet2Hour() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP02CrHuDepartSet2Hour, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet2Enable() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP02CfHuDepartSet2Enable, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getHuEvP02CfHuDepartSet2Week() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getHuEvP02CfHuDepartSet2Week, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet2TempUnit() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(252, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public float getHuEvP02CrHuDepartSet2TempSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(253, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readFloat();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet2PreCondSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(254, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuEvP02CfHuDepartSet2DefrostCtr() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(255, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getHuGwP03CfTmuRoadType() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(256, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int[] getHuGwP03CrTmuDrvDistance() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(257, _data, _reply, 0);
                    _reply.readException();
                    return _reply.createIntArray();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuGwE00HuTgSocQcChgSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(258, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public int getHuGwE00HuTgSocScChgSet() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(259, _data, _reply, 0);
                    _reply.readException();
                    return _reply.readInt();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void InitGreeCarService() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(260, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerEcoLevelListener(IEcoLevelListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(261, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterEcoLevelListener(IEcoLevelListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(262, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerBatteryLevelListener(IBatteryLevelListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(263, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterBatteryLevelListener(IBatteryLevelListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(264, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerEnergyFlowListener(IEnergyFlowListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(265, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterEnergyFlowListener(IEnergyFlowListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(266, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerFuelEconomyListener(IFuelEconomyListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(267, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterFuelEconomyListener(IFuelEconomyListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(268, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerChargeReservationListener(IChargeReservationListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(269, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterChargeReservationListener(IChargeReservationListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(270, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerChargeReadyListener(IChargeReadyListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(271, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterChargeReadyListener(IChargeReadyListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(272, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerOdometryListener(IOdometryListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(273, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterOdometryListener(IOdometryListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(274, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerBatteryChargeListener(IBatteryChargeListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(275, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterBatteryChargeListener(IBatteryChargeListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(276, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerEVScanDisplayListener(IEVScanDisplayListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(277, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterEVScanDisplayListener(IEVScanDisplayListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(278, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerEVEcoInterfaceListener(IEVEcoInterfaceListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(279, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterEVEcoInterfaceListener(IEVEcoInterfaceListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(280, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerEVPowerDisplayListener(IEVPowerDisplayListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(281, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterEVPowerDisplayListener(IEVPowerDisplayListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterEVPowerDisplayListener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarCanCluP02Listener(IGreenCarCanCluP02Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarCanCluP02Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarCanCluP02Listener(IGreenCarCanCluP02Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarCanCluP02Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarCanCluPe00Listener(IGreenCarCanCluPe00Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarCanCluPe00Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarCanCluPe00Listener(IGreenCarCanCluPe00Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarCanCluPe00Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP02Listener(IGreenCarGwEvP02Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarGwEvP02Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP02Listener(IGreenCarGwEvP02Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(288, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP06Listener(IGreenCarGwEvP06Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(289, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP06Listener(IGreenCarGwEvP06Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarGwEvP06Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP06ExtraListener(IGreenCarGwEvP06ExtraListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarGwEvP06ExtraListener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP06ExtraListener(IGreenCarGwEvP06ExtraListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarGwEvP06ExtraListener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP07Listener(IGreenCarGwEvP07Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarGwEvP07Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP07Listener(IGreenCarGwEvP07Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarGwEvP07Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP08Listener(IGreenCarGwEvP08Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarGwEvP08Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP08Listener(IGreenCarGwEvP08Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarGwEvP08Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP09Listener(IGreenCarGwEvP09Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarGwEvP09Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP09Listener(IGreenCarGwEvP09Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarGwEvP09Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP10Listener(IGreenCarGwEvP10Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_registerGreenCarGwEvP10Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP10Listener(IGreenCarGwEvP10Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterGreenCarGwEvP10Listener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarGwEvP11Listener(IGreenCarGwEvP11Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(301, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarGwEvP11Listener(IGreenCarGwEvP11Listener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(302, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerGreenCarIVIMessageListener(IGreenCarIVIMessageListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(303, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterGreenCarIVIMessageListener(IGreenCarIVIMessageListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(304, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void registerEVEcoVCUInvalidStatusListener(IEVEcoVCUInvalidStatusListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(305, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            public void unregisterEVEcoVCUInvalidStatusListener(IEVEcoVCUInvalidStatusListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    this.mRemote.transact(306, _data, _reply, 0);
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

        public static IGreenCar asInterface(IBinder obj) {
            if (obj == null) {
                Log.w("IGreenCar", "null IBinder using FakeIGreenCar");
                return new FakeIGreenCar();
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin == null || !(iin instanceof IGreenCar)) {
                return new Proxy(obj);
            }
            return (IGreenCar) iin;
        }

        public IBinder asBinder() {
            return this;
        }

        /* JADX WARNING: type inference failed for: r14v0, types: [android.os.Parcel] */
        /* JADX WARNING: Incorrect type for immutable var: ssa=android.os.Parcel, code=null, for r14v0, types: [android.os.Parcel] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTransact(int r12, android.os.Parcel r13, android.os.Parcel r14, int r15) throws android.os.RemoteException {
            /*
                r11 = this;
                switch(r12) {
                    case 1: goto L_0x000f;
                    case 2: goto L_0x0020;
                    case 3: goto L_0x002d;
                    case 4: goto L_0x003e;
                    case 5: goto L_0x004f;
                    case 6: goto L_0x0060;
                    case 7: goto L_0x0071;
                    case 8: goto L_0x0082;
                    case 9: goto L_0x0094;
                    case 10: goto L_0x00a6;
                    case 11: goto L_0x00b8;
                    case 12: goto L_0x00ca;
                    case 13: goto L_0x00dc;
                    case 14: goto L_0x00ee;
                    case 15: goto L_0x0100;
                    case 16: goto L_0x0112;
                    case 17: goto L_0x0124;
                    case 18: goto L_0x0136;
                    case 19: goto L_0x0148;
                    case 20: goto L_0x015a;
                    case 21: goto L_0x016c;
                    case 22: goto L_0x017e;
                    case 23: goto L_0x0190;
                    case 24: goto L_0x01a2;
                    case 25: goto L_0x01b4;
                    case 26: goto L_0x01c6;
                    case 27: goto L_0x01d8;
                    case 28: goto L_0x01ea;
                    case 29: goto L_0x01fc;
                    case 30: goto L_0x020e;
                    case 31: goto L_0x0220;
                    case 32: goto L_0x0232;
                    case 33: goto L_0x0244;
                    case 34: goto L_0x0256;
                    case 35: goto L_0x0268;
                    case 36: goto L_0x027a;
                    case 37: goto L_0x028c;
                    case 38: goto L_0x029e;
                    case 39: goto L_0x02b0;
                    case 40: goto L_0x02c2;
                    case 41: goto L_0x02d4;
                    case 42: goto L_0x02e6;
                    case 43: goto L_0x02f8;
                    case 44: goto L_0x030a;
                    case 45: goto L_0x031c;
                    case 46: goto L_0x032e;
                    case 47: goto L_0x0340;
                    case 48: goto L_0x0352;
                    case 49: goto L_0x0364;
                    case 50: goto L_0x0376;
                    case 51: goto L_0x0388;
                    case 52: goto L_0x039a;
                    case 53: goto L_0x03ac;
                    case 54: goto L_0x03be;
                    case 55: goto L_0x03d0;
                    case 56: goto L_0x03e2;
                    case 57: goto L_0x03f4;
                    case 58: goto L_0x0406;
                    case 59: goto L_0x0418;
                    case 60: goto L_0x042a;
                    case 61: goto L_0x043c;
                    case 62: goto L_0x044e;
                    case 63: goto L_0x0460;
                    case 64: goto L_0x0472;
                    case 65: goto L_0x0484;
                    case 66: goto L_0x0496;
                    case 67: goto L_0x04a8;
                    case 68: goto L_0x04ba;
                    case 69: goto L_0x04cc;
                    case 70: goto L_0x04de;
                    case 71: goto L_0x04f0;
                    case 72: goto L_0x0502;
                    case 73: goto L_0x0514;
                    case 74: goto L_0x0526;
                    case 75: goto L_0x0538;
                    case 76: goto L_0x054a;
                    case 77: goto L_0x055c;
                    case 78: goto L_0x056e;
                    case 79: goto L_0x0580;
                    case 80: goto L_0x0592;
                    case 81: goto L_0x05a4;
                    case 82: goto L_0x05b6;
                    case 83: goto L_0x05c8;
                    case 84: goto L_0x05da;
                    case 85: goto L_0x05ec;
                    case 86: goto L_0x05fe;
                    case 87: goto L_0x0610;
                    case 88: goto L_0x0622;
                    case 89: goto L_0x0634;
                    case 90: goto L_0x0646;
                    case 91: goto L_0x0658;
                    case 92: goto L_0x066a;
                    case 93: goto L_0x067c;
                    case 94: goto L_0x068e;
                    case 95: goto L_0x06a0;
                    case 96: goto L_0x06b2;
                    case 97: goto L_0x06c4;
                    case 98: goto L_0x06d6;
                    case 99: goto L_0x06e8;
                    case 100: goto L_0x06fa;
                    case 101: goto L_0x070c;
                    case 102: goto L_0x071e;
                    case 103: goto L_0x0730;
                    case 104: goto L_0x0742;
                    case 105: goto L_0x0754;
                    case 106: goto L_0x0766;
                    case 107: goto L_0x0778;
                    case 108: goto L_0x078a;
                    case 109: goto L_0x079c;
                    case 110: goto L_0x07ae;
                    case 111: goto L_0x07c0;
                    case 112: goto L_0x07d2;
                    case 113: goto L_0x07e4;
                    case 114: goto L_0x07f6;
                    case 115: goto L_0x0808;
                    case 116: goto L_0x081a;
                    case 117: goto L_0x082c;
                    case 118: goto L_0x083e;
                    case 119: goto L_0x0850;
                    case 120: goto L_0x0862;
                    case 121: goto L_0x0874;
                    case 122: goto L_0x0886;
                    case 123: goto L_0x0898;
                    case 124: goto L_0x08aa;
                    case 125: goto L_0x08bc;
                    case 126: goto L_0x08ce;
                    case 127: goto L_0x08e0;
                    case 128: goto L_0x08f2;
                    case 129: goto L_0x0904;
                    case 130: goto L_0x0916;
                    case 131: goto L_0x0928;
                    case 132: goto L_0x093a;
                    case 133: goto L_0x094c;
                    case 134: goto L_0x095e;
                    case 135: goto L_0x0970;
                    case 136: goto L_0x0982;
                    case 137: goto L_0x0994;
                    case 138: goto L_0x09a6;
                    case 139: goto L_0x09b8;
                    case 140: goto L_0x09ca;
                    case 141: goto L_0x09dc;
                    case 142: goto L_0x09ee;
                    case 143: goto L_0x0a00;
                    case 144: goto L_0x0a12;
                    case 145: goto L_0x0a24;
                    case 146: goto L_0x0a36;
                    case 147: goto L_0x0a48;
                    case 148: goto L_0x0a5a;
                    case 149: goto L_0x0a6c;
                    case 150: goto L_0x0a7e;
                    case 151: goto L_0x0a90;
                    case 152: goto L_0x0aa2;
                    case 153: goto L_0x0ab4;
                    case 154: goto L_0x0ac6;
                    case 155: goto L_0x0ad8;
                    case 156: goto L_0x0aea;
                    case 157: goto L_0x0afc;
                    case 158: goto L_0x0b0e;
                    case 159: goto L_0x0b20;
                    case 160: goto L_0x0b32;
                    case 161: goto L_0x0b44;
                    case 162: goto L_0x0b56;
                    case 163: goto L_0x0b68;
                    case 164: goto L_0x0b7a;
                    case 165: goto L_0x0b8c;
                    case 166: goto L_0x0b9e;
                    case 167: goto L_0x0bb0;
                    case 168: goto L_0x0bc2;
                    case 169: goto L_0x0bd4;
                    case 170: goto L_0x0be6;
                    case 171: goto L_0x0bf8;
                    case 172: goto L_0x0c0a;
                    case 173: goto L_0x0c1c;
                    case 174: goto L_0x0c2e;
                    case 175: goto L_0x0c40;
                    case 176: goto L_0x0c52;
                    case 177: goto L_0x0c64;
                    case 178: goto L_0x0c76;
                    case 179: goto L_0x0c88;
                    case 180: goto L_0x0c9a;
                    case 181: goto L_0x0cac;
                    case 182: goto L_0x0cbe;
                    case 183: goto L_0x0cd0;
                    case 184: goto L_0x0ce2;
                    case 185: goto L_0x0d00;
                    case 186: goto L_0x0d1e;
                    case 187: goto L_0x0d3c;
                    case 188: goto L_0x0d5a;
                    case 189: goto L_0x0d78;
                    case 190: goto L_0x0d96;
                    case 191: goto L_0x0db4;
                    case 192: goto L_0x0dd2;
                    case 193: goto L_0x0de8;
                    case 194: goto L_0x0e17;
                    case 195: goto L_0x0e46;
                    case 196: goto L_0x0e5c;
                    case 197: goto L_0x0e87;
                    case 198: goto L_0x0eb2;
                    case 199: goto L_0x0ed5;
                    case 200: goto L_0x0f08;
                    case 201: goto L_0x0f3b;
                    case 202: goto L_0x0f51;
                    case 203: goto L_0x0f84;
                    case 204: goto L_0x0fb7;
                    case 205: goto L_0x0fcd;
                    case 206: goto L_0x0fe3;
                    case 207: goto L_0x1001;
                    case 208: goto L_0x101f;
                    case 209: goto L_0x1031;
                    case 210: goto L_0x1043;
                    case 211: goto L_0x1055;
                    case 212: goto L_0x1067;
                    case 213: goto L_0x1079;
                    case 214: goto L_0x108b;
                    case 215: goto L_0x109d;
                    case 216: goto L_0x10af;
                    case 217: goto L_0x10c1;
                    case 218: goto L_0x10d3;
                    case 219: goto L_0x10e5;
                    case 220: goto L_0x10f7;
                    case 221: goto L_0x1109;
                    case 222: goto L_0x111b;
                    case 223: goto L_0x112d;
                    case 224: goto L_0x113f;
                    case 225: goto L_0x1151;
                    case 226: goto L_0x1163;
                    case 227: goto L_0x1175;
                    case 228: goto L_0x1187;
                    case 229: goto L_0x1199;
                    case 230: goto L_0x11ab;
                    case 231: goto L_0x11bd;
                    case 232: goto L_0x11cf;
                    case 233: goto L_0x11e1;
                    case 234: goto L_0x11f3;
                    case 235: goto L_0x1205;
                    case 236: goto L_0x1217;
                    case 237: goto L_0x1229;
                    case 238: goto L_0x123b;
                    case 239: goto L_0x124d;
                    case 240: goto L_0x125f;
                    case 241: goto L_0x1271;
                    case 242: goto L_0x1283;
                    case 243: goto L_0x1295;
                    case 244: goto L_0x12a7;
                    case 245: goto L_0x12b9;
                    case 246: goto L_0x12cb;
                    case 247: goto L_0x12dd;
                    case 248: goto L_0x12ef;
                    case 249: goto L_0x1301;
                    case 250: goto L_0x1313;
                    case 251: goto L_0x1325;
                    case 252: goto L_0x1337;
                    case 253: goto L_0x1349;
                    case 254: goto L_0x135b;
                    case 255: goto L_0x136d;
                    case 256: goto L_0x137f;
                    case 257: goto L_0x1391;
                    case 258: goto L_0x13a3;
                    case 259: goto L_0x13b5;
                    case 260: goto L_0x13c7;
                    case 261: goto L_0x13d5;
                    case 262: goto L_0x13eb;
                    case 263: goto L_0x1401;
                    case 264: goto L_0x1417;
                    case 265: goto L_0x142d;
                    case 266: goto L_0x1443;
                    case 267: goto L_0x1459;
                    case 268: goto L_0x146f;
                    case 269: goto L_0x1485;
                    case 270: goto L_0x149b;
                    case 271: goto L_0x14b1;
                    case 272: goto L_0x14c7;
                    case 273: goto L_0x14dd;
                    case 274: goto L_0x14f3;
                    case 275: goto L_0x1509;
                    case 276: goto L_0x151f;
                    case 277: goto L_0x1535;
                    case 278: goto L_0x154b;
                    case 279: goto L_0x1561;
                    case 280: goto L_0x1577;
                    case 281: goto L_0x158d;
                    case 282: goto L_0x15a3;
                    case 283: goto L_0x15b9;
                    case 284: goto L_0x15cf;
                    case 285: goto L_0x15e5;
                    case 286: goto L_0x15fb;
                    case 287: goto L_0x1611;
                    case 288: goto L_0x1627;
                    case 289: goto L_0x163d;
                    case 290: goto L_0x1653;
                    case 291: goto L_0x1669;
                    case 292: goto L_0x167f;
                    case 293: goto L_0x1695;
                    case 294: goto L_0x16ab;
                    case 295: goto L_0x16c1;
                    case 296: goto L_0x16d7;
                    case 297: goto L_0x16ed;
                    case 298: goto L_0x1703;
                    case 299: goto L_0x1719;
                    case 300: goto L_0x172f;
                    case 301: goto L_0x1745;
                    case 302: goto L_0x175b;
                    case 303: goto L_0x1771;
                    case 304: goto L_0x1787;
                    case 305: goto L_0x179d;
                    case 306: goto L_0x17b3;
                    case 1598968902: goto L_0x0008;
                    default: goto L_0x0003;
                }
            L_0x0003:
                boolean r0 = super.onTransact(r12, r13, r14, r15)
            L_0x0007:
                return r0
            L_0x0008:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r14.writeString(r0)
                r0 = 1
                goto L_0x0007
            L_0x000f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getBootingType()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0020:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                r11.dismissPopup()
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x002d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCurrentEcoLevel()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x003e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getBatteryLevel()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x004f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getBatteryPersent()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0060:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCurrentEnergyFlow()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0071:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getFuelConsumptionType()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0082:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfCluAvgFclDrvInfoReset()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0094:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getCfCluAvgFclDrvInfo()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x00a6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getAverageFuelEfficiency()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x00b8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getUsedFuelEfficiency()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x00ca:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getUsedEelctricMotor()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x00dc:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getGraphFuelEfficiency()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x00ee:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getGraphEelctricMotor()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x0100:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                r11.sendGraphresetResult(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0112:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1StartMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0124:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1StartHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0136:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1StopMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0148:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1StopHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x015a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1StopData()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x016c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1StopOpt()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x017e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet4()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0190:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet4Mon()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x01a2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getProgCharSet1Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x01b4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x01c6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgCharSet1Mode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x01d8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getProgConSet1Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x01ea:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgConSet1()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x01fc:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgConSet1StartMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x020e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgConSet1StartHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0220:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getTmuTempMd1()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0232:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getTmuDefrostCtr1()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0244:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getTmuTempSet1()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x0256:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getProgConSet2Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x0268:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgConSet2()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x027a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgConSet2StartMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x028c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getProgConSet2StartHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x029e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getTmuTempMd2()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x02b0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getTmuDefrostCtr2()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x02c2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getTmuTempSet2()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x02d4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet1StartMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x02e6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet1StartHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x02f8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet1StopMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x030a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet1StopHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x031c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet1StopData()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x032e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet1StopOpt()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0340:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getEVProgCharSet1Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x0352:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet1()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0364:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet2StartMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0376:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet2StartHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0388:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet2StopMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x039a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet2StopHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x03ac:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet2StopData()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x03be:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet2StopOpt()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x03d0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getEVProgCharSet2Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x03e2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVProgCharSet2()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x03f4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHcuRdy()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0406:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfHcuRdy()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0418:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfHcuHevRdy()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x042a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVOdometry()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x043c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getGasOdometry()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x044e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getTotalOdometry()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0460:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getTripUnit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0472:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCOdometer()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0484:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCluOdometer()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0496:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCluTripUnit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x04a8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getBatteryChargePersent()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x04ba:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getBatteryChargeTime120V()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x04cc:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getBatteryChargeTime240V()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x04de:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getChargeStatus()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x04f0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getStandardCharge()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0502:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getStandardCharge120V()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0514:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getChargeRemainedTimemin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0526:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsTgSocQcChg()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0538:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsTgSocScChg()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x054a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrVcuTgSocDteQcChg()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x055c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrVcuTgSocDteScChg()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x056e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getDatcMainBlowerDisp()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0580:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getReservedclimateState()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0592:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getDatcEvScnDisp()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x05a4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCRDatcBatteryCompPwrConW()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x05b6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCRDatcBatteryPowSumWh()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x05c8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEcoPotentialSport()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x05da:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEcoPotentialNormal()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x05ec:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEcoPotentialEco()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x05fe:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getVehicleMaxSpeed()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0610:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getSpeedLimitStatu()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0622:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getRegenLevelSport()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0634:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getRegenLevelNormal()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0646:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getRegenLevelEco()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0658:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getVCUInvalidStatus()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x066a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVSportClimateLimitStatus()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x067c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVNormalClimateLimitStatus()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x068e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVEcoClimateLimitStatus()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x06a0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVSEFaultFlag()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x06b2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfVcuAvnDteCalc()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x06c4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrVcuFatcCst()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x06d6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfVcuAirconCtr()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x06e8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getDriveMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x06fa:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrVcuDistEmptyKm()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x070c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfVcuDteOff()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x071e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfBmsFstCha()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0730:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsQcChgRemainedTimeMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0742:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrVcuDistEmptyAddKm()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0754:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrMcuMotPwrAvnKw()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0766:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrLdcPwrMonW()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0778:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrDatcAcnCompPwrConW()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x078a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfBmsFstEvseFltAlram()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x079c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsTgSocGpsChg()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x07ae:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCluP02CfVcuPgmRun5()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x07c0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCanCluP02CrVcuEcoSco()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x07d2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfClu1DCPwrCspDrvHis()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x07e4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCanCluPe00CfVcuRdy()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x07f6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCanCluPe00CfVcuLdx12VCharge()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0808:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCanCluPe00CfVcuEvRdy()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x081a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuEcoSco()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x082c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuFueEffStat()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x083e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuHighFueEffPc()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0850:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuNorFueEffPc()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0862:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuLowFueEffPc()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0874:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfObcEvseInCurMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0886:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfObcIccbInCurMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0898:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfObcDCChargingStat()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x08aa:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfObcRdy()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x08bc:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuGpsSchedChgAir()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x08ce:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFObcChgStopAlram()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x08e0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFObcGpsChgInCurMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x08f2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconStMinWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0904:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconStHrWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0916:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconEndMinWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0928:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconEndHrWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x093a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconStMinWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x094c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconStHrWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x095e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconEndMinWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0970:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvEconEndHrWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0982:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvChgCtrMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0994:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfVcuLowSocLp()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x09a6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrDatcPtcPwrConW()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x09b8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfVcuLowSocAlert()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x09ca:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvDepartSet1Min()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x09dc:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvDepartSet1Hour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x09ee:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet1Enable()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a00:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getCfEvDepartSet1Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a12:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet1TempUnit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a24:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getCrEvDepartSet1TempSet()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a36:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet1PreCondSet()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a48:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet1DefrostCtr()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a5a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvDepartSet2Min()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a6c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvDepartSet2Hour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a7e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet2Enable()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0a90:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getCfEvDepartSet2Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x0aa2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet2TempUnit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0ab4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getCrEvDepartSet2TempSet()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x0ac6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet2PreCondSet()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0ad8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfEvDepartSet2DefrostCtr()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0aea:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsScChgRemTimeICCBDom()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0afc:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsScChgRemTimeICCBEuro()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b0e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsRealScChgRemTime()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b20:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsEvEnergyCapa()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b32:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrMcuMotPowerWh()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b44:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrDatcClimatePowSumWh()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b56:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrMcuGenPowerWh()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b68:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrLdcLoadPwrSum()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b7a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvSchedChgStHr()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b8c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvSchedChgStDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0b9e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvSchedChgEndMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0bb0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvSchedChgEndHr()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0bc2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvSchedChgEndDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0bd4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrEvSchedChgStMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0be6:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCfVcuGpsSchedUpdateRq()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0bf8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrBmsWinterMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c0a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCrMcuMotPwrAvnKw10()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c1c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getEVVCUInvalidStatus()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c2e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuGwE00HuTgSocGpsChgSet()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c40:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuGwE00HuEvWinterMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c52:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00HuEvGpsSchedUpdateRes()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c64:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00HuEvGpsSchedState()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c76:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CfTmuGpsChgInCurModeState()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c88:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00HuEvGpsSchedChgAir()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0c9a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuCO2RdcTripDist()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0cac:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCFVcuCO2Rdc()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0cbe:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCRBmsHeatPwrMonConW()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0cd0:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getCRBmsHeatPwrSumWh()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x0ce2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                com.lge.ivi.IVIMessage r10 = r11.getHuEvP01()
                r14.writeNoException()
                if (r10 == 0) goto L_0x0cfb
                r0 = 1
                r14.writeInt(r0)
                r0 = 1
                r10.writeToParcel(r14, r0)
            L_0x0cf8:
                r0 = 1
                goto L_0x0007
            L_0x0cfb:
                r0 = 0
                r14.writeInt(r0)
                goto L_0x0cf8
            L_0x0d00:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                com.lge.ivi.IVIMessage r10 = r11.getHuEvP02()
                r14.writeNoException()
                if (r10 == 0) goto L_0x0d19
                r0 = 1
                r14.writeInt(r0)
                r0 = 1
                r10.writeToParcel(r14, r0)
            L_0x0d16:
                r0 = 1
                goto L_0x0007
            L_0x0d19:
                r0 = 0
                r14.writeInt(r0)
                goto L_0x0d16
            L_0x0d1e:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                com.lge.ivi.IVIMessage r10 = r11.getHuGwE00()
                r14.writeNoException()
                if (r10 == 0) goto L_0x0d37
                r0 = 1
                r14.writeInt(r0)
                r0 = 1
                r10.writeToParcel(r14, r0)
            L_0x0d34:
                r0 = 1
                goto L_0x0007
            L_0x0d37:
                r0 = 0
                r14.writeInt(r0)
                goto L_0x0d34
            L_0x0d3c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                com.lge.ivi.IVIMessage r10 = r11.getHuPhevP00()
                r14.writeNoException()
                if (r10 == 0) goto L_0x0d55
                r0 = 1
                r14.writeInt(r0)
                r0 = 1
                r10.writeToParcel(r14, r0)
            L_0x0d52:
                r0 = 1
                goto L_0x0007
            L_0x0d55:
                r0 = 0
                r14.writeInt(r0)
                goto L_0x0d52
            L_0x0d5a:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r0 = r13.readInt()
                if (r0 == 0) goto L_0x0d76
                android.os.Parcelable$Creator<com.lge.ivi.IVIMessage> r0 = com.lge.ivi.IVIMessage.CREATOR
                java.lang.Object r1 = r0.createFromParcel(r13)
                com.lge.ivi.IVIMessage r1 = (com.lge.ivi.IVIMessage) r1
            L_0x0d6d:
                r11.sendHuEvP01(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0d76:
                r1 = 0
                goto L_0x0d6d
            L_0x0d78:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r0 = r13.readInt()
                if (r0 == 0) goto L_0x0d94
                android.os.Parcelable$Creator<com.lge.ivi.IVIMessage> r0 = com.lge.ivi.IVIMessage.CREATOR
                java.lang.Object r1 = r0.createFromParcel(r13)
                com.lge.ivi.IVIMessage r1 = (com.lge.ivi.IVIMessage) r1
            L_0x0d8b:
                r11.sendHuEvP02(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0d94:
                r1 = 0
                goto L_0x0d8b
            L_0x0d96:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r0 = r13.readInt()
                if (r0 == 0) goto L_0x0db2
                android.os.Parcelable$Creator<com.lge.ivi.IVIMessage> r0 = com.lge.ivi.IVIMessage.CREATOR
                java.lang.Object r1 = r0.createFromParcel(r13)
                com.lge.ivi.IVIMessage r1 = (com.lge.ivi.IVIMessage) r1
            L_0x0da9:
                r11.sendHuGwE00(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0db2:
                r1 = 0
                goto L_0x0da9
            L_0x0db4:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r0 = r13.readInt()
                if (r0 == 0) goto L_0x0dd0
                android.os.Parcelable$Creator<com.lge.ivi.IVIMessage> r0 = com.lge.ivi.IVIMessage.CREATOR
                java.lang.Object r1 = r0.createFromParcel(r13)
                com.lge.ivi.IVIMessage r1 = (com.lge.ivi.IVIMessage) r1
            L_0x0dc7:
                r11.sendHuPhevP00(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0dd0:
                r1 = 0
                goto L_0x0dc7
            L_0x0dd2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                r11.sendChargeReservationSet(r1, r2)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0de8:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int r4 = r13.readInt()
                int r5 = r13.readInt()
                int[] r6 = r13.createIntArray()
                int r7 = r13.readInt()
                int r8 = r13.readInt()
                r0 = r11
                r0.sendChargeReservationSet01(r1, r2, r3, r4, r5, r6, r7, r8)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0e17:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int r4 = r13.readInt()
                int r5 = r13.readInt()
                int[] r6 = r13.createIntArray()
                int r7 = r13.readInt()
                int r8 = r13.readInt()
                r0 = r11
                r0.sendChargeReservationSet02(r1, r2, r3, r4, r5, r6, r7, r8)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0e46:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                r11.sendCooperateReservationSet(r1, r2)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0e5c:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int[] r4 = r13.createIntArray()
                int r5 = r13.readInt()
                int r6 = r13.readInt()
                float r7 = r13.readFloat()
                r0 = r11
                r0.sendCooperateReservationSet01(r1, r2, r3, r4, r5, r6, r7)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0e87:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int[] r4 = r13.createIntArray()
                int r5 = r13.readInt()
                int r6 = r13.readInt()
                float r7 = r13.readFloat()
                r0 = r11
                r0.sendCooperateReservationSet02(r1, r2, r3, r4, r5, r6, r7)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0eb2:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int r4 = r13.readInt()
                int r5 = r13.readInt()
                r0 = r11
                r0.sendPHEVBatteryChargeTime(r1, r2, r3, r4, r5)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0ed5:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int r4 = r13.readInt()
                int r5 = r13.readInt()
                int r6 = r13.readInt()
                int[] r7 = r13.createIntArray()
                int r8 = r13.readInt()
                int r9 = r13.readInt()
                r0 = r11
                r0.sendPHEVBatteryChargeSet(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0f08:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int r4 = r13.readInt()
                int r5 = r13.readInt()
                int r6 = r13.readInt()
                int r7 = r13.readInt()
                int r8 = r13.readInt()
                int r9 = r13.readInt()
                r0 = r11
                r0.sendEVLimitSetting(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0f3b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                r11.sendEVModeStateSetting(r1, r2)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0f51:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int r4 = r13.readInt()
                int r5 = r13.readInt()
                int r6 = r13.readInt()
                int r7 = r13.readInt()
                int r8 = r13.readInt()
                int r9 = r13.readInt()
                r0 = r11
                r0.sendHuEvP01Setting(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0f84:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                int r3 = r13.readInt()
                int r4 = r13.readInt()
                int[] r5 = r13.createIntArray()
                int r6 = r13.readInt()
                float r7 = r13.readFloat()
                int r8 = r13.readInt()
                int r9 = r13.readInt()
                r0 = r11
                r0.sendHuEvP02Setting(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0fb7:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r1 = r13.createIntArray()
                int[] r2 = r13.createIntArray()
                r11.sendHuGwP03Setting(r1, r2)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0fcd:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r1 = r13.readInt()
                int r2 = r13.readInt()
                r11.sendHuGwE00Setting(r1, r2)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0fe3:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r0 = r13.readInt()
                if (r0 == 0) goto L_0x0fff
                android.os.Parcelable$Creator<com.lge.ivi.IVIMessage> r0 = com.lge.ivi.IVIMessage.CREATOR
                java.lang.Object r1 = r0.createFromParcel(r13)
                com.lge.ivi.IVIMessage r1 = (com.lge.ivi.IVIMessage) r1
            L_0x0ff6:
                r11.sendHuGwE00MessageSetting(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x0fff:
                r1 = 0
                goto L_0x0ff6
            L_0x1001:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r0 = r13.readInt()
                if (r0 == 0) goto L_0x101d
                android.os.Parcelable$Creator<com.lge.ivi.IVIMessage> r0 = com.lge.ivi.IVIMessage.CREATOR
                java.lang.Object r1 = r0.createFromParcel(r13)
                com.lge.ivi.IVIMessage r1 = (com.lge.ivi.IVIMessage) r1
            L_0x1014:
                r11.sendHuEvPe00MessageSetting(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x101d:
                r1 = 0
                goto L_0x1014
            L_0x101f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuGwP02CfTmuProgCharSet1()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1031:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuGwP02CfTmuProgCharSet2()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1043:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvSpeedLimitOnOff()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1055:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvNormalClimateLimit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1067:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvSportClimateLimit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1079:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvEcoClimateLimit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x108b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvNormalRegenrationLevel()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x109d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvSportRegenrationLevel()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x10af:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvEcoRegenrationLevel()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x10c1:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvClimateScnOnOff()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x10d3:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CEvMaxSpeed()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x10e5:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CfObcEvseInCurModeState()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x10f7:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvPe00CfObcIccbInCurModeState()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1109:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuGwP05CfTmuRdy()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x111b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CfTmuProgCharSet1()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x112d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CfTmuProgCharSet1Mode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x113f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CrTmuProgCharSet1StartHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1151:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CrTmuProgCharSet1StartMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1163:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CrTmuProgCharSet1StopHour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1175:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CrTmuProgCharSet1StopMin()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1187:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getHuPhevP00CfTmuProgCharSet1Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x1199:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CfTmuProgCharSet1StopOpt()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x11ab:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuPhevP00CrTmuProgCharSet1StopData()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x11bd:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconStMinWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x11cf:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconStHrWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x11e1:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconEndMinWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x11f3:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconEndHrWeekDay()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1205:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconStMinWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1217:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconStHrWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1229:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconEndMinWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x123b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuEconEndHrWeekEnd()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x124d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP01CrHuChgCtrMode()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x125f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CrHuDepartSet1Min()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1271:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CrHuDepartSet1Hour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1283:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet1Enable()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1295:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getHuEvP02CfHuDepartSet1Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x12a7:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet1TempUnit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x12b9:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getHuEvP02CrHuDepartSet1TempSet()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x12cb:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet1PreCondSet()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x12dd:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet1DefrostCtr()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x12ef:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CrHuDepartSet2Min()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1301:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CrHuDepartSet2Hour()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1313:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet2Enable()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1325:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getHuEvP02CfHuDepartSet2Week()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x1337:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet2TempUnit()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x1349:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                float r10 = r11.getHuEvP02CrHuDepartSet2TempSet()
                r14.writeNoException()
                r14.writeFloat(r10)
                r0 = 1
                goto L_0x0007
            L_0x135b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet2PreCondSet()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x136d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuEvP02CfHuDepartSet2DefrostCtr()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x137f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getHuGwP03CfTmuRoadType()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x1391:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int[] r10 = r11.getHuGwP03CrTmuDrvDistance()
                r14.writeNoException()
                r14.writeIntArray(r10)
                r0 = 1
                goto L_0x0007
            L_0x13a3:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuGwE00HuTgSocQcChgSet()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x13b5:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                int r10 = r11.getHuGwE00HuTgSocScChgSet()
                r14.writeNoException()
                r14.writeInt(r10)
                r0 = 1
                goto L_0x0007
            L_0x13c7:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                r11.InitGreeCarService()
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x13d5:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEcoLevelListener r1 = com.lge.ivi.greencar.IEcoLevelListener.Stub.asInterface(r0)
                r11.registerEcoLevelListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x13eb:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEcoLevelListener r1 = com.lge.ivi.greencar.IEcoLevelListener.Stub.asInterface(r0)
                r11.unregisterEcoLevelListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1401:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IBatteryLevelListener r1 = com.lge.ivi.greencar.IBatteryLevelListener.Stub.asInterface(r0)
                r11.registerBatteryLevelListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1417:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IBatteryLevelListener r1 = com.lge.ivi.greencar.IBatteryLevelListener.Stub.asInterface(r0)
                r11.unregisterBatteryLevelListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x142d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEnergyFlowListener r1 = com.lge.ivi.greencar.IEnergyFlowListener.Stub.asInterface(r0)
                r11.registerEnergyFlowListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1443:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEnergyFlowListener r1 = com.lge.ivi.greencar.IEnergyFlowListener.Stub.asInterface(r0)
                r11.unregisterEnergyFlowListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1459:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IFuelEconomyListener r1 = com.lge.ivi.greencar.IFuelEconomyListener.Stub.asInterface(r0)
                r11.registerFuelEconomyListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x146f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IFuelEconomyListener r1 = com.lge.ivi.greencar.IFuelEconomyListener.Stub.asInterface(r0)
                r11.unregisterFuelEconomyListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1485:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IChargeReservationListener r1 = com.lge.ivi.greencar.IChargeReservationListener.Stub.asInterface(r0)
                r11.registerChargeReservationListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x149b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IChargeReservationListener r1 = com.lge.ivi.greencar.IChargeReservationListener.Stub.asInterface(r0)
                r11.unregisterChargeReservationListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x14b1:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IChargeReadyListener r1 = com.lge.ivi.greencar.IChargeReadyListener.Stub.asInterface(r0)
                r11.registerChargeReadyListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x14c7:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IChargeReadyListener r1 = com.lge.ivi.greencar.IChargeReadyListener.Stub.asInterface(r0)
                r11.unregisterChargeReadyListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x14dd:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IOdometryListener r1 = com.lge.ivi.greencar.IOdometryListener.Stub.asInterface(r0)
                r11.registerOdometryListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x14f3:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IOdometryListener r1 = com.lge.ivi.greencar.IOdometryListener.Stub.asInterface(r0)
                r11.unregisterOdometryListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1509:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IBatteryChargeListener r1 = com.lge.ivi.greencar.IBatteryChargeListener.Stub.asInterface(r0)
                r11.registerBatteryChargeListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x151f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IBatteryChargeListener r1 = com.lge.ivi.greencar.IBatteryChargeListener.Stub.asInterface(r0)
                r11.unregisterBatteryChargeListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1535:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVScanDisplayListener r1 = com.lge.ivi.greencar.IEVScanDisplayListener.Stub.asInterface(r0)
                r11.registerEVScanDisplayListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x154b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVScanDisplayListener r1 = com.lge.ivi.greencar.IEVScanDisplayListener.Stub.asInterface(r0)
                r11.unregisterEVScanDisplayListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1561:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVEcoInterfaceListener r1 = com.lge.ivi.greencar.IEVEcoInterfaceListener.Stub.asInterface(r0)
                r11.registerEVEcoInterfaceListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1577:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVEcoInterfaceListener r1 = com.lge.ivi.greencar.IEVEcoInterfaceListener.Stub.asInterface(r0)
                r11.unregisterEVEcoInterfaceListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x158d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVPowerDisplayListener r1 = com.lge.ivi.greencar.IEVPowerDisplayListener.Stub.asInterface(r0)
                r11.registerEVPowerDisplayListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x15a3:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVPowerDisplayListener r1 = com.lge.ivi.greencar.IEVPowerDisplayListener.Stub.asInterface(r0)
                r11.unregisterEVPowerDisplayListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x15b9:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarCanCluP02Listener r1 = com.lge.ivi.greencar.IGreenCarCanCluP02Listener.Stub.asInterface(r0)
                r11.registerGreenCarCanCluP02Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x15cf:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarCanCluP02Listener r1 = com.lge.ivi.greencar.IGreenCarCanCluP02Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarCanCluP02Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x15e5:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarCanCluPe00Listener r1 = com.lge.ivi.greencar.IGreenCarCanCluPe00Listener.Stub.asInterface(r0)
                r11.registerGreenCarCanCluPe00Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x15fb:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarCanCluPe00Listener r1 = com.lge.ivi.greencar.IGreenCarCanCluPe00Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarCanCluPe00Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1611:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP02Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP02Listener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP02Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1627:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP02Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP02Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP02Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x163d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP06Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP06Listener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP06Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1653:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP06Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP06Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP06Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1669:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP06ExtraListener r1 = com.lge.ivi.greencar.IGreenCarGwEvP06ExtraListener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP06ExtraListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x167f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP06ExtraListener r1 = com.lge.ivi.greencar.IGreenCarGwEvP06ExtraListener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP06ExtraListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1695:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP07Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP07Listener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP07Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x16ab:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP07Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP07Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP07Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x16c1:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP08Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP08Listener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP08Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x16d7:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP08Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP08Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP08Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x16ed:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP09Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP09Listener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP09Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1703:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP09Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP09Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP09Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1719:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP10Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP10Listener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP10Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x172f:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP10Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP10Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP10Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1745:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP11Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP11Listener.Stub.asInterface(r0)
                r11.registerGreenCarGwEvP11Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x175b:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarGwEvP11Listener r1 = com.lge.ivi.greencar.IGreenCarGwEvP11Listener.Stub.asInterface(r0)
                r11.unregisterGreenCarGwEvP11Listener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1771:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarIVIMessageListener r1 = com.lge.ivi.greencar.IGreenCarIVIMessageListener.Stub.asInterface(r0)
                r11.registerGreenCarIVIMessageListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x1787:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IGreenCarIVIMessageListener r1 = com.lge.ivi.greencar.IGreenCarIVIMessageListener.Stub.asInterface(r0)
                r11.unregisterGreenCarIVIMessageListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x179d:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVEcoVCUInvalidStatusListener r1 = com.lge.ivi.greencar.IEVEcoVCUInvalidStatusListener.Stub.asInterface(r0)
                r11.registerEVEcoVCUInvalidStatusListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            L_0x17b3:
                java.lang.String r0 = "com.lge.ivi.greencar.IGreenCar"
                r13.enforceInterface(r0)
                android.os.IBinder r0 = r13.readStrongBinder()
                com.lge.ivi.greencar.IEVEcoVCUInvalidStatusListener r1 = com.lge.ivi.greencar.IEVEcoVCUInvalidStatusListener.Stub.asInterface(r0)
                r11.unregisterEVEcoVCUInvalidStatusListener(r1)
                r14.writeNoException()
                r0 = 1
                goto L_0x0007
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lge.ivi.greencar.IGreenCar.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }
    }

    void InitGreeCarService() throws RemoteException;

    void dismissPopup() throws RemoteException;

    float getAverageFuelEfficiency() throws RemoteException;

    int getBatteryChargePersent() throws RemoteException;

    int getBatteryChargeTime120V() throws RemoteException;

    int getBatteryChargeTime240V() throws RemoteException;

    int getBatteryLevel() throws RemoteException;

    int getBatteryPersent() throws RemoteException;

    int getBootingType() throws RemoteException;

    int getCFObcChgStopAlram() throws RemoteException;

    int getCFObcGpsChgInCurMode() throws RemoteException;

    int getCFVcuCO2Rdc() throws RemoteException;

    int getCFVcuCO2RdcTripDist() throws RemoteException;

    int getCFVcuEcoSco() throws RemoteException;

    int getCFVcuFueEffStat() throws RemoteException;

    int getCFVcuGpsSchedChgAir() throws RemoteException;

    int getCFVcuHighFueEffPc() throws RemoteException;

    int getCFVcuLowFueEffPc() throws RemoteException;

    int getCFVcuNorFueEffPc() throws RemoteException;

    int getCOdometer() throws RemoteException;

    int getCRBmsHeatPwrMonConW() throws RemoteException;

    int getCRBmsHeatPwrSumWh() throws RemoteException;

    int getCRDatcBatteryCompPwrConW() throws RemoteException;

    int getCRDatcBatteryPowSumWh() throws RemoteException;

    int getCanCluP02CrVcuEcoSco() throws RemoteException;

    int getCanCluPe00CfVcuEvRdy() throws RemoteException;

    int getCanCluPe00CfVcuLdx12VCharge() throws RemoteException;

    int getCanCluPe00CfVcuRdy() throws RemoteException;

    int getCfBmsFstCha() throws RemoteException;

    int getCfBmsFstEvseFltAlram() throws RemoteException;

    int getCfClu1DCPwrCspDrvHis() throws RemoteException;

    float getCfCluAvgFclDrvInfo() throws RemoteException;

    int getCfCluAvgFclDrvInfoReset() throws RemoteException;

    int getCfEvDepartSet1DefrostCtr() throws RemoteException;

    int getCfEvDepartSet1Enable() throws RemoteException;

    int getCfEvDepartSet1PreCondSet() throws RemoteException;

    int getCfEvDepartSet1TempUnit() throws RemoteException;

    int[] getCfEvDepartSet1Week() throws RemoteException;

    int getCfEvDepartSet2DefrostCtr() throws RemoteException;

    int getCfEvDepartSet2Enable() throws RemoteException;

    int getCfEvDepartSet2PreCondSet() throws RemoteException;

    int getCfEvDepartSet2TempUnit() throws RemoteException;

    int[] getCfEvDepartSet2Week() throws RemoteException;

    int getCfHcuHevRdy() throws RemoteException;

    int getCfHcuRdy() throws RemoteException;

    int getCfObcDCChargingStat() throws RemoteException;

    int getCfObcEvseInCurMode() throws RemoteException;

    int getCfObcIccbInCurMode() throws RemoteException;

    int getCfObcRdy() throws RemoteException;

    int getCfVcuAirconCtr() throws RemoteException;

    int getCfVcuAvnDteCalc() throws RemoteException;

    int getCfVcuDteOff() throws RemoteException;

    int getCfVcuGpsSchedUpdateRq() throws RemoteException;

    int getCfVcuLowSocAlert() throws RemoteException;

    int getCfVcuLowSocLp() throws RemoteException;

    int getChargeRemainedTimemin() throws RemoteException;

    int getChargeStatus() throws RemoteException;

    int getCluOdometer() throws RemoteException;

    int getCluP02CfVcuPgmRun5() throws RemoteException;

    int getCluTripUnit() throws RemoteException;

    int getCrBmsEvEnergyCapa() throws RemoteException;

    int getCrBmsQcChgRemainedTimeMin() throws RemoteException;

    int getCrBmsRealScChgRemTime() throws RemoteException;

    int getCrBmsScChgRemTimeICCBDom() throws RemoteException;

    int getCrBmsScChgRemTimeICCBEuro() throws RemoteException;

    int getCrBmsTgSocGpsChg() throws RemoteException;

    int getCrBmsTgSocQcChg() throws RemoteException;

    int getCrBmsTgSocScChg() throws RemoteException;

    int getCrBmsWinterMode() throws RemoteException;

    int getCrDatcAcnCompPwrConW() throws RemoteException;

    int getCrDatcClimatePowSumWh() throws RemoteException;

    int getCrDatcPtcPwrConW() throws RemoteException;

    int getCrEvChgCtrMode() throws RemoteException;

    int getCrEvDepartSet1Hour() throws RemoteException;

    int getCrEvDepartSet1Min() throws RemoteException;

    float getCrEvDepartSet1TempSet() throws RemoteException;

    int getCrEvDepartSet2Hour() throws RemoteException;

    int getCrEvDepartSet2Min() throws RemoteException;

    float getCrEvDepartSet2TempSet() throws RemoteException;

    int getCrEvEconEndHrWeekDay() throws RemoteException;

    int getCrEvEconEndHrWeekEnd() throws RemoteException;

    int getCrEvEconEndMinWeekDay() throws RemoteException;

    int getCrEvEconEndMinWeekEnd() throws RemoteException;

    int getCrEvEconStHrWeekDay() throws RemoteException;

    int getCrEvEconStHrWeekEnd() throws RemoteException;

    int getCrEvEconStMinWeekDay() throws RemoteException;

    int getCrEvEconStMinWeekEnd() throws RemoteException;

    int getCrEvSchedChgEndDay() throws RemoteException;

    int getCrEvSchedChgEndHr() throws RemoteException;

    int getCrEvSchedChgEndMin() throws RemoteException;

    int getCrEvSchedChgStDay() throws RemoteException;

    int getCrEvSchedChgStHr() throws RemoteException;

    int getCrEvSchedChgStMin() throws RemoteException;

    int getCrLdcLoadPwrSum() throws RemoteException;

    int getCrLdcPwrMonW() throws RemoteException;

    int getCrMcuGenPowerWh() throws RemoteException;

    int getCrMcuMotPowerWh() throws RemoteException;

    int getCrMcuMotPwrAvnKw() throws RemoteException;

    int getCrMcuMotPwrAvnKw10() throws RemoteException;

    int getCrVcuDistEmptyAddKm() throws RemoteException;

    int getCrVcuDistEmptyKm() throws RemoteException;

    int getCrVcuFatcCst() throws RemoteException;

    int getCrVcuTgSocDteQcChg() throws RemoteException;

    int getCrVcuTgSocDteScChg() throws RemoteException;

    int getCurrentEcoLevel() throws RemoteException;

    int getCurrentEnergyFlow() throws RemoteException;

    int getDatcEvScnDisp() throws RemoteException;

    int getDatcMainBlowerDisp() throws RemoteException;

    int getDriveMode() throws RemoteException;

    int getEVEcoClimateLimitStatus() throws RemoteException;

    int getEVNormalClimateLimitStatus() throws RemoteException;

    int getEVOdometry() throws RemoteException;

    int getEVProgCharSet1() throws RemoteException;

    int getEVProgCharSet1StartHour() throws RemoteException;

    int getEVProgCharSet1StartMin() throws RemoteException;

    int getEVProgCharSet1StopData() throws RemoteException;

    int getEVProgCharSet1StopHour() throws RemoteException;

    int getEVProgCharSet1StopMin() throws RemoteException;

    int getEVProgCharSet1StopOpt() throws RemoteException;

    int[] getEVProgCharSet1Week() throws RemoteException;

    int getEVProgCharSet2() throws RemoteException;

    int getEVProgCharSet2StartHour() throws RemoteException;

    int getEVProgCharSet2StartMin() throws RemoteException;

    int getEVProgCharSet2StopData() throws RemoteException;

    int getEVProgCharSet2StopHour() throws RemoteException;

    int getEVProgCharSet2StopMin() throws RemoteException;

    int getEVProgCharSet2StopOpt() throws RemoteException;

    int[] getEVProgCharSet2Week() throws RemoteException;

    int getEVSEFaultFlag() throws RemoteException;

    int getEVSportClimateLimitStatus() throws RemoteException;

    int getEVVCUInvalidStatus() throws RemoteException;

    int getEcoPotentialEco() throws RemoteException;

    int getEcoPotentialNormal() throws RemoteException;

    int getEcoPotentialSport() throws RemoteException;

    int getFuelConsumptionType() throws RemoteException;

    int getGasOdometry() throws RemoteException;

    float getGraphEelctricMotor() throws RemoteException;

    float getGraphFuelEfficiency() throws RemoteException;

    int getHcuRdy() throws RemoteException;

    IVIMessage getHuEvP01() throws RemoteException;

    int getHuEvP01CrHuChgCtrMode() throws RemoteException;

    int getHuEvP01CrHuEconEndHrWeekDay() throws RemoteException;

    int getHuEvP01CrHuEconEndHrWeekEnd() throws RemoteException;

    int getHuEvP01CrHuEconEndMinWeekDay() throws RemoteException;

    int getHuEvP01CrHuEconEndMinWeekEnd() throws RemoteException;

    int getHuEvP01CrHuEconStHrWeekDay() throws RemoteException;

    int getHuEvP01CrHuEconStHrWeekEnd() throws RemoteException;

    int getHuEvP01CrHuEconStMinWeekDay() throws RemoteException;

    int getHuEvP01CrHuEconStMinWeekEnd() throws RemoteException;

    IVIMessage getHuEvP02() throws RemoteException;

    int getHuEvP02CfHuDepartSet1DefrostCtr() throws RemoteException;

    int getHuEvP02CfHuDepartSet1Enable() throws RemoteException;

    int getHuEvP02CfHuDepartSet1PreCondSet() throws RemoteException;

    int getHuEvP02CfHuDepartSet1TempUnit() throws RemoteException;

    int[] getHuEvP02CfHuDepartSet1Week() throws RemoteException;

    int getHuEvP02CfHuDepartSet2DefrostCtr() throws RemoteException;

    int getHuEvP02CfHuDepartSet2Enable() throws RemoteException;

    int getHuEvP02CfHuDepartSet2PreCondSet() throws RemoteException;

    int getHuEvP02CfHuDepartSet2TempUnit() throws RemoteException;

    int[] getHuEvP02CfHuDepartSet2Week() throws RemoteException;

    int getHuEvP02CrHuDepartSet1Hour() throws RemoteException;

    int getHuEvP02CrHuDepartSet1Min() throws RemoteException;

    float getHuEvP02CrHuDepartSet1TempSet() throws RemoteException;

    int getHuEvP02CrHuDepartSet2Hour() throws RemoteException;

    int getHuEvP02CrHuDepartSet2Min() throws RemoteException;

    float getHuEvP02CrHuDepartSet2TempSet() throws RemoteException;

    int getHuEvPe00CEvClimateScnOnOff() throws RemoteException;

    int getHuEvPe00CEvEcoClimateLimit() throws RemoteException;

    int getHuEvPe00CEvEcoRegenrationLevel() throws RemoteException;

    int getHuEvPe00CEvMaxSpeed() throws RemoteException;

    int getHuEvPe00CEvNormalClimateLimit() throws RemoteException;

    int getHuEvPe00CEvNormalRegenrationLevel() throws RemoteException;

    int getHuEvPe00CEvSpeedLimitOnOff() throws RemoteException;

    int getHuEvPe00CEvSportClimateLimit() throws RemoteException;

    int getHuEvPe00CEvSportRegenrationLevel() throws RemoteException;

    int getHuEvPe00CfObcEvseInCurModeState() throws RemoteException;

    int getHuEvPe00CfObcIccbInCurModeState() throws RemoteException;

    int getHuEvPe00CfTmuGpsChgInCurModeState() throws RemoteException;

    int getHuEvPe00HuEvGpsSchedChgAir() throws RemoteException;

    int getHuEvPe00HuEvGpsSchedState() throws RemoteException;

    int getHuEvPe00HuEvGpsSchedUpdateRes() throws RemoteException;

    IVIMessage getHuGwE00() throws RemoteException;

    int getHuGwE00HuEvWinterMode() throws RemoteException;

    int getHuGwE00HuTgSocGpsChgSet() throws RemoteException;

    int getHuGwE00HuTgSocQcChgSet() throws RemoteException;

    int getHuGwE00HuTgSocScChgSet() throws RemoteException;

    int getHuGwP02CfTmuProgCharSet1() throws RemoteException;

    int getHuGwP02CfTmuProgCharSet2() throws RemoteException;

    int[] getHuGwP03CfTmuRoadType() throws RemoteException;

    int[] getHuGwP03CrTmuDrvDistance() throws RemoteException;

    int getHuGwP05CfTmuRdy() throws RemoteException;

    IVIMessage getHuPhevP00() throws RemoteException;

    int getHuPhevP00CfTmuProgCharSet1() throws RemoteException;

    int getHuPhevP00CfTmuProgCharSet1Mode() throws RemoteException;

    int getHuPhevP00CfTmuProgCharSet1StopOpt() throws RemoteException;

    int[] getHuPhevP00CfTmuProgCharSet1Week() throws RemoteException;

    int getHuPhevP00CrTmuProgCharSet1StartHour() throws RemoteException;

    int getHuPhevP00CrTmuProgCharSet1StartMin() throws RemoteException;

    int getHuPhevP00CrTmuProgCharSet1StopData() throws RemoteException;

    int getHuPhevP00CrTmuProgCharSet1StopHour() throws RemoteException;

    int getHuPhevP00CrTmuProgCharSet1StopMin() throws RemoteException;

    int getProgCharSet1() throws RemoteException;

    int getProgCharSet1Mode() throws RemoteException;

    int getProgCharSet1StartHour() throws RemoteException;

    int getProgCharSet1StartMin() throws RemoteException;

    int getProgCharSet1StopData() throws RemoteException;

    int getProgCharSet1StopHour() throws RemoteException;

    int getProgCharSet1StopMin() throws RemoteException;

    int getProgCharSet1StopOpt() throws RemoteException;

    int[] getProgCharSet1Week() throws RemoteException;

    int getProgCharSet4() throws RemoteException;

    int getProgCharSet4Mon() throws RemoteException;

    int getProgConSet1() throws RemoteException;

    int getProgConSet1StartHour() throws RemoteException;

    int getProgConSet1StartMin() throws RemoteException;

    int[] getProgConSet1Week() throws RemoteException;

    int getProgConSet2() throws RemoteException;

    int getProgConSet2StartHour() throws RemoteException;

    int getProgConSet2StartMin() throws RemoteException;

    int[] getProgConSet2Week() throws RemoteException;

    int getRegenLevelEco() throws RemoteException;

    int getRegenLevelNormal() throws RemoteException;

    int getRegenLevelSport() throws RemoteException;

    int getReservedclimateState() throws RemoteException;

    int getSpeedLimitStatu() throws RemoteException;

    int getStandardCharge() throws RemoteException;

    int getStandardCharge120V() throws RemoteException;

    int getTmuDefrostCtr1() throws RemoteException;

    int getTmuDefrostCtr2() throws RemoteException;

    int getTmuTempMd1() throws RemoteException;

    int getTmuTempMd2() throws RemoteException;

    float getTmuTempSet1() throws RemoteException;

    float getTmuTempSet2() throws RemoteException;

    int getTotalOdometry() throws RemoteException;

    int getTripUnit() throws RemoteException;

    float getUsedEelctricMotor() throws RemoteException;

    float getUsedFuelEfficiency() throws RemoteException;

    int getVCUInvalidStatus() throws RemoteException;

    int getVehicleMaxSpeed() throws RemoteException;

    void registerBatteryChargeListener(IBatteryChargeListener iBatteryChargeListener) throws RemoteException;

    void registerBatteryLevelListener(IBatteryLevelListener iBatteryLevelListener) throws RemoteException;

    void registerChargeReadyListener(IChargeReadyListener iChargeReadyListener) throws RemoteException;

    void registerChargeReservationListener(IChargeReservationListener iChargeReservationListener) throws RemoteException;

    void registerEVEcoInterfaceListener(IEVEcoInterfaceListener iEVEcoInterfaceListener) throws RemoteException;

    void registerEVEcoVCUInvalidStatusListener(IEVEcoVCUInvalidStatusListener iEVEcoVCUInvalidStatusListener) throws RemoteException;

    void registerEVPowerDisplayListener(IEVPowerDisplayListener iEVPowerDisplayListener) throws RemoteException;

    void registerEVScanDisplayListener(IEVScanDisplayListener iEVScanDisplayListener) throws RemoteException;

    void registerEcoLevelListener(IEcoLevelListener iEcoLevelListener) throws RemoteException;

    void registerEnergyFlowListener(IEnergyFlowListener iEnergyFlowListener) throws RemoteException;

    void registerFuelEconomyListener(IFuelEconomyListener iFuelEconomyListener) throws RemoteException;

    void registerGreenCarCanCluP02Listener(IGreenCarCanCluP02Listener iGreenCarCanCluP02Listener) throws RemoteException;

    void registerGreenCarCanCluPe00Listener(IGreenCarCanCluPe00Listener iGreenCarCanCluPe00Listener) throws RemoteException;

    void registerGreenCarGwEvP02Listener(IGreenCarGwEvP02Listener iGreenCarGwEvP02Listener) throws RemoteException;

    void registerGreenCarGwEvP06ExtraListener(IGreenCarGwEvP06ExtraListener iGreenCarGwEvP06ExtraListener) throws RemoteException;

    void registerGreenCarGwEvP06Listener(IGreenCarGwEvP06Listener iGreenCarGwEvP06Listener) throws RemoteException;

    void registerGreenCarGwEvP07Listener(IGreenCarGwEvP07Listener iGreenCarGwEvP07Listener) throws RemoteException;

    void registerGreenCarGwEvP08Listener(IGreenCarGwEvP08Listener iGreenCarGwEvP08Listener) throws RemoteException;

    void registerGreenCarGwEvP09Listener(IGreenCarGwEvP09Listener iGreenCarGwEvP09Listener) throws RemoteException;

    void registerGreenCarGwEvP10Listener(IGreenCarGwEvP10Listener iGreenCarGwEvP10Listener) throws RemoteException;

    void registerGreenCarGwEvP11Listener(IGreenCarGwEvP11Listener iGreenCarGwEvP11Listener) throws RemoteException;

    void registerGreenCarIVIMessageListener(IGreenCarIVIMessageListener iGreenCarIVIMessageListener) throws RemoteException;

    void registerOdometryListener(IOdometryListener iOdometryListener) throws RemoteException;

    void sendChargeReservationSet(int i, int i2) throws RemoteException;

    void sendChargeReservationSet01(int i, int i2, int i3, int i4, int i5, int[] iArr, int i6, int i7) throws RemoteException;

    void sendChargeReservationSet02(int i, int i2, int i3, int i4, int i5, int[] iArr, int i6, int i7) throws RemoteException;

    void sendCooperateReservationSet(int i, int i2) throws RemoteException;

    void sendCooperateReservationSet01(int i, int i2, int i3, int[] iArr, int i4, int i5, float f) throws RemoteException;

    void sendCooperateReservationSet02(int i, int i2, int i3, int[] iArr, int i4, int i5, float f) throws RemoteException;

    void sendEVLimitSetting(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RemoteException;

    void sendEVModeStateSetting(int i, int i2) throws RemoteException;

    void sendGraphresetResult(int i) throws RemoteException;

    void sendHuEvP01(IVIMessage iVIMessage) throws RemoteException;

    void sendHuEvP01Setting(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RemoteException;

    void sendHuEvP02(IVIMessage iVIMessage) throws RemoteException;

    void sendHuEvP02Setting(int i, int i2, int i3, int i4, int[] iArr, int i5, float f, int i6, int i7) throws RemoteException;

    void sendHuEvPe00MessageSetting(IVIMessage iVIMessage) throws RemoteException;

    void sendHuGwE00(IVIMessage iVIMessage) throws RemoteException;

    void sendHuGwE00MessageSetting(IVIMessage iVIMessage) throws RemoteException;

    void sendHuGwE00Setting(int i, int i2) throws RemoteException;

    void sendHuGwP03Setting(int[] iArr, int[] iArr2) throws RemoteException;

    void sendHuPhevP00(IVIMessage iVIMessage) throws RemoteException;

    void sendPHEVBatteryChargeSet(int i, int i2, int i3, int i4, int i5, int i6, int[] iArr, int i7, int i8) throws RemoteException;

    void sendPHEVBatteryChargeTime(int i, int i2, int i3, int i4, int i5) throws RemoteException;

    void unregisterBatteryChargeListener(IBatteryChargeListener iBatteryChargeListener) throws RemoteException;

    void unregisterBatteryLevelListener(IBatteryLevelListener iBatteryLevelListener) throws RemoteException;

    void unregisterChargeReadyListener(IChargeReadyListener iChargeReadyListener) throws RemoteException;

    void unregisterChargeReservationListener(IChargeReservationListener iChargeReservationListener) throws RemoteException;

    void unregisterEVEcoInterfaceListener(IEVEcoInterfaceListener iEVEcoInterfaceListener) throws RemoteException;

    void unregisterEVEcoVCUInvalidStatusListener(IEVEcoVCUInvalidStatusListener iEVEcoVCUInvalidStatusListener) throws RemoteException;

    void unregisterEVPowerDisplayListener(IEVPowerDisplayListener iEVPowerDisplayListener) throws RemoteException;

    void unregisterEVScanDisplayListener(IEVScanDisplayListener iEVScanDisplayListener) throws RemoteException;

    void unregisterEcoLevelListener(IEcoLevelListener iEcoLevelListener) throws RemoteException;

    void unregisterEnergyFlowListener(IEnergyFlowListener iEnergyFlowListener) throws RemoteException;

    void unregisterFuelEconomyListener(IFuelEconomyListener iFuelEconomyListener) throws RemoteException;

    void unregisterGreenCarCanCluP02Listener(IGreenCarCanCluP02Listener iGreenCarCanCluP02Listener) throws RemoteException;

    void unregisterGreenCarCanCluPe00Listener(IGreenCarCanCluPe00Listener iGreenCarCanCluPe00Listener) throws RemoteException;

    void unregisterGreenCarGwEvP02Listener(IGreenCarGwEvP02Listener iGreenCarGwEvP02Listener) throws RemoteException;

    void unregisterGreenCarGwEvP06ExtraListener(IGreenCarGwEvP06ExtraListener iGreenCarGwEvP06ExtraListener) throws RemoteException;

    void unregisterGreenCarGwEvP06Listener(IGreenCarGwEvP06Listener iGreenCarGwEvP06Listener) throws RemoteException;

    void unregisterGreenCarGwEvP07Listener(IGreenCarGwEvP07Listener iGreenCarGwEvP07Listener) throws RemoteException;

    void unregisterGreenCarGwEvP08Listener(IGreenCarGwEvP08Listener iGreenCarGwEvP08Listener) throws RemoteException;

    void unregisterGreenCarGwEvP09Listener(IGreenCarGwEvP09Listener iGreenCarGwEvP09Listener) throws RemoteException;

    void unregisterGreenCarGwEvP10Listener(IGreenCarGwEvP10Listener iGreenCarGwEvP10Listener) throws RemoteException;

    void unregisterGreenCarGwEvP11Listener(IGreenCarGwEvP11Listener iGreenCarGwEvP11Listener) throws RemoteException;

    void unregisterGreenCarIVIMessageListener(IGreenCarIVIMessageListener iGreenCarIVIMessageListener) throws RemoteException;

    void unregisterOdometryListener(IOdometryListener iOdometryListener) throws RemoteException;
}
