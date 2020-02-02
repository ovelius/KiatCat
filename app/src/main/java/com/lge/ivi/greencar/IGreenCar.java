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
