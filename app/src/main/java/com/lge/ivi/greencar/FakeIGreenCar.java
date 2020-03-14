package com.lge.ivi.greencar;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.message.HuGwE00;

import java.io.FileDescriptor;

public class FakeIGreenCar implements IGreenCar {
    @Override
    public void InitGreeCarService() throws RemoteException {

    }

    @Override
    public void dismissPopup() throws RemoteException {

    }

    @Override
    public float getAverageFuelEfficiency() throws RemoteException {
        return 0;
    }

    public int chargePercent = 33;

    @Override
    public int getBatteryChargePersent() throws RemoteException {
        return chargePercent;
    }

    @Override
    public int getBatteryChargeTime120V() throws RemoteException {
        return 0;
    }

    @Override
    public int getBatteryChargeTime240V() throws RemoteException {
        return 0;
    }

    @Override
    public int getBatteryLevel() throws RemoteException {
        return 332;
    }


    @Override
    public int getBootingType() throws RemoteException {
        return 110;
    }

    @Override
    public int getCFObcChgStopAlram() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFObcGpsChgInCurMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuCO2Rdc() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuCO2RdcTripDist() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuEcoSco() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuFueEffStat() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuGpsSchedChgAir() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuHighFueEffPc() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuLowFueEffPc() throws RemoteException {
        return 0;
    }

    @Override
    public int getCFVcuNorFueEffPc() throws RemoteException {
        return 0;
    }

    @Override
    public int getCOdometer() throws RemoteException {
        return 0;
    }

    @Override
    public int getCRBmsHeatPwrMonConW() throws RemoteException {
        return 0;
    }

    @Override
    public int getCRBmsHeatPwrSumWh() throws RemoteException {
        return 0;
    }

    @Override
    public int getCRDatcBatteryCompPwrConW() throws RemoteException {
        return 0;
    }

    @Override
    public int getCRDatcBatteryPowSumWh() throws RemoteException {
        return 0;
    }

    @Override
    public int getCanCluP02CrVcuEcoSco() throws RemoteException {
        return 0;
    }

    @Override
    public int getCanCluPe00CfVcuEvRdy() throws RemoteException {
        return 0;
    }

    @Override
    public int getCanCluPe00CfVcuLdx12VCharge() throws RemoteException {
        return 0;
    }

    public int vcuRdy = 0;

    @Override
    public int getCanCluPe00CfVcuRdy() throws RemoteException {
        return vcuRdy;
    }

    @Override
    public int getCfBmsFstCha() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfBmsFstEvseFltAlram() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfClu1DCPwrCspDrvHis() throws RemoteException {
        return 0;
    }

    @Override
    public float getCfCluAvgFclDrvInfo() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfCluAvgFclDrvInfoReset() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfEvDepartSet1DefrostCtr() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfEvDepartSet1Enable() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfEvDepartSet1PreCondSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfEvDepartSet1TempUnit() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getCfEvDepartSet1Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getCfEvDepartSet2DefrostCtr() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfEvDepartSet2Enable() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfEvDepartSet2PreCondSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfEvDepartSet2TempUnit() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getCfEvDepartSet2Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getCfHcuHevRdy() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfHcuRdy() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfObcDCChargingStat() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfObcEvseInCurMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfObcIccbInCurMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfObcRdy() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfVcuAirconCtr() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfVcuAvnDteCalc() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfVcuDteOff() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfVcuGpsSchedUpdateRq() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfVcuLowSocAlert() throws RemoteException {
        return 0;
    }

    @Override
    public int getCfVcuLowSocLp() throws RemoteException {
        return 0;
    }

    @Override
    public int getChargeRemainedTimemin() throws RemoteException {
        return 0;
    }

    @Override
    public int getChargeStatus() throws RemoteException {
        return 0;
    }

    @Override
    public int getCluOdometer() throws RemoteException {
        return 0;
    }

    @Override
    public int getCluP02CfVcuPgmRun5() throws RemoteException {
        return 0;
    }

    @Override
    public int getCluTripUnit() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrBmsEvEnergyCapa() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrBmsQcChgRemainedTimeMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrBmsRealScChgRemTime() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrBmsScChgRemTimeICCBDom() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrBmsScChgRemTimeICCBEuro() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrBmsTgSocGpsChg() throws RemoteException {
        return 0;
    }

    public int dcChargeLimit = 81;

    @Override
    public int getCrBmsTgSocQcChg() throws RemoteException {
        return dcChargeLimit;
    }

    public int acChargeLimit = 66;

    @Override
    public int getCrBmsTgSocScChg() throws RemoteException {
        return acChargeLimit;
    }

    @Override
    public int getCrBmsWinterMode() throws RemoteException {
        return 88;
    }

    @Override
    public int getCrDatcAcnCompPwrConW() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrDatcClimatePowSumWh() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrDatcPtcPwrConW() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvChgCtrMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvDepartSet1Hour() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvDepartSet1Min() throws RemoteException {
        return 0;
    }

    @Override
    public float getCrEvDepartSet1TempSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvDepartSet2Hour() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvDepartSet2Min() throws RemoteException {
        return 0;
    }

    @Override
    public float getCrEvDepartSet2TempSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconEndHrWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconEndHrWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconEndMinWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconEndMinWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconStHrWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconStHrWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconStMinWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvEconStMinWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvSchedChgEndDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvSchedChgEndHr() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvSchedChgEndMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvSchedChgStDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvSchedChgStHr() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrEvSchedChgStMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrLdcLoadPwrSum() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrLdcPwrMonW() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrMcuGenPowerWh() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrMcuMotPowerWh() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrMcuMotPwrAvnKw() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrMcuMotPwrAvnKw10() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrVcuDistEmptyAddKm() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrVcuDistEmptyKm() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrVcuFatcCst() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrVcuTgSocDteQcChg() throws RemoteException {
        return 0;
    }

    @Override
    public int getCrVcuTgSocDteScChg() throws RemoteException {
        return 0;
    }

    @Override
    public int getCurrentEcoLevel() throws RemoteException {
        return 0;
    }

    @Override
    public int getCurrentEnergyFlow() throws RemoteException {
        return 0;
    }

    @Override
    public int getDatcEvScnDisp() throws RemoteException {
        return 0;
    }

    @Override
    public int getDatcMainBlowerDisp() throws RemoteException {
        return 0;
    }

    @Override
    public int getDriveMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVEcoClimateLimitStatus() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVNormalClimateLimitStatus() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVOdometry() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet1() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet1StartHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet1StartMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet1StopData() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet1StopHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet1StopMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet1StopOpt() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getEVProgCharSet1Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getEVProgCharSet2() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet2StartHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet2StartMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet2StopData() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet2StopHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet2StopMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVProgCharSet2StopOpt() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getEVProgCharSet2Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getEVSEFaultFlag() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVSportClimateLimitStatus() throws RemoteException {
        return 0;
    }

    @Override
    public int getEVVCUInvalidStatus() throws RemoteException {
        return 0;
    }

    @Override
    public int getEcoPotentialEco() throws RemoteException {
        return 0;
    }

    @Override
    public int getEcoPotentialNormal() throws RemoteException {
        return 0;
    }

    @Override
    public int getEcoPotentialSport() throws RemoteException {
        return 0;
    }

    @Override
    public int getFuelConsumptionType() throws RemoteException {
        return 0;
    }

    @Override
    public int getGasOdometry() throws RemoteException {
        return 0;
    }

    @Override
    public float getGraphEelctricMotor() throws RemoteException {
        return 0;
    }

    @Override
    public float getGraphFuelEfficiency() throws RemoteException {
        return 0;
    }

    @Override
    public int getHcuRdy() throws RemoteException {
        return 0;
    }

    @Override
    public IVIMessage getHuEvP01() throws RemoteException {
        return null;
    }

    @Override
    public int getHuEvP01CrHuChgCtrMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconEndHrWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconEndHrWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconEndMinWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconEndMinWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconStHrWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconStHrWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconStMinWeekDay() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP01CrHuEconStMinWeekEnd() throws RemoteException {
        return 0;
    }

    @Override
    public IVIMessage getHuEvP02() throws RemoteException {
        return null;
    }

    @Override
    public int getHuEvP02CfHuDepartSet1DefrostCtr() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CfHuDepartSet1Enable() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CfHuDepartSet1PreCondSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CfHuDepartSet1TempUnit() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getHuEvP02CfHuDepartSet1Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getHuEvP02CfHuDepartSet2DefrostCtr() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CfHuDepartSet2Enable() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CfHuDepartSet2PreCondSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CfHuDepartSet2TempUnit() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getHuEvP02CfHuDepartSet2Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getHuEvP02CrHuDepartSet1Hour() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CrHuDepartSet1Min() throws RemoteException {
        return 0;
    }

    @Override
    public float getHuEvP02CrHuDepartSet1TempSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CrHuDepartSet2Hour() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvP02CrHuDepartSet2Min() throws RemoteException {
        return 0;
    }

    @Override
    public float getHuEvP02CrHuDepartSet2TempSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvClimateScnOnOff() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvEcoClimateLimit() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvEcoRegenrationLevel() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvMaxSpeed() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvNormalClimateLimit() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvNormalRegenrationLevel() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvSpeedLimitOnOff() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvSportClimateLimit() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CEvSportRegenrationLevel() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CfObcEvseInCurModeState() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CfObcIccbInCurModeState() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00CfTmuGpsChgInCurModeState() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00HuEvGpsSchedChgAir() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00HuEvGpsSchedState() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuEvPe00HuEvGpsSchedUpdateRes() throws RemoteException {
        return 0;
    }

    @Override
    public IVIMessage getHuGwE00() throws RemoteException {
        return null;
    }

    @Override
    public int getHuGwE00HuEvWinterMode() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuGwE00HuTgSocGpsChgSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuGwE00HuTgSocQcChgSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuGwE00HuTgSocScChgSet() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuGwP02CfTmuProgCharSet1() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuGwP02CfTmuProgCharSet2() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getHuGwP03CfTmuRoadType() throws RemoteException {
        return new int[0];
    }

    @Override
    public int[] getHuGwP03CrTmuDrvDistance() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getHuGwP05CfTmuRdy() throws RemoteException {
        return 0;
    }

    @Override
    public IVIMessage getHuPhevP00() throws RemoteException {
        return null;
    }

    @Override
    public int getHuPhevP00CfTmuProgCharSet1() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuPhevP00CfTmuProgCharSet1Mode() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuPhevP00CfTmuProgCharSet1StopOpt() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getHuPhevP00CfTmuProgCharSet1Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getHuPhevP00CrTmuProgCharSet1StartHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuPhevP00CrTmuProgCharSet1StartMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuPhevP00CrTmuProgCharSet1StopData() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuPhevP00CrTmuProgCharSet1StopHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getHuPhevP00CrTmuProgCharSet1StopMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1Mode() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1StartHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1StartMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1StopData() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1StopHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1StopMin() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet1StopOpt() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getProgCharSet1Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getProgCharSet4() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgCharSet4Mon() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgConSet1() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgConSet1StartHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgConSet1StartMin() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getProgConSet1Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getProgConSet2() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgConSet2StartHour() throws RemoteException {
        return 0;
    }

    @Override
    public int getProgConSet2StartMin() throws RemoteException {
        return 0;
    }

    @Override
    public int[] getProgConSet2Week() throws RemoteException {
        return new int[0];
    }

    @Override
    public int getRegenLevelEco() throws RemoteException {
        return 0;
    }

    @Override
    public int getRegenLevelNormal() throws RemoteException {
        return 0;
    }

    @Override
    public int getRegenLevelSport() throws RemoteException {
        return 0;
    }

    @Override
    public int getReservedclimateState() throws RemoteException {
        return 0;
    }

    @Override
    public int getSpeedLimitStatu() throws RemoteException {
        return 0;
    }

    @Override
    public int getStandardCharge() throws RemoteException {
        return 0;
    }

    @Override
    public int getStandardCharge120V() throws RemoteException {
        return 0;
    }

    @Override
    public int getTmuDefrostCtr1() throws RemoteException {
        return 0;
    }

    @Override
    public int getTmuDefrostCtr2() throws RemoteException {
        return 0;
    }

    @Override
    public int getTmuTempMd1() throws RemoteException {
        return 0;
    }

    @Override
    public int getTmuTempMd2() throws RemoteException {
        return 0;
    }

    @Override
    public float getTmuTempSet1() throws RemoteException {
        return 0;
    }

    @Override
    public float getTmuTempSet2() throws RemoteException {
        return 0;
    }

    @Override
    public int getTotalOdometry() throws RemoteException {
        return 0;
    }

    @Override
    public int getTripUnit() throws RemoteException {
        return 0;
    }

    @Override
    public float getUsedEelctricMotor() throws RemoteException {
        return 0;
    }

    @Override
    public float getUsedFuelEfficiency() throws RemoteException {
        return 0;
    }

    @Override
    public int getVCUInvalidStatus() throws RemoteException {
        return 0;
    }

    @Override
    public int getVehicleMaxSpeed() throws RemoteException {
        return 0;
    }

    @Override
    public void registerBatteryChargeListener(IBatteryChargeListener iBatteryChargeListener) throws RemoteException {

    }

    @Override
    public void registerBatteryLevelListener(IBatteryLevelListener iBatteryLevelListener) throws RemoteException {

    }

    @Override
    public void registerChargeReadyListener(IChargeReadyListener iChargeReadyListener) throws RemoteException {

    }

    @Override
    public void registerChargeReservationListener(IChargeReservationListener iChargeReservationListener) throws RemoteException {

    }

    @Override
    public void registerEVEcoInterfaceListener(IEVEcoInterfaceListener iEVEcoInterfaceListener) throws RemoteException {

    }

    @Override
    public void registerEVEcoVCUInvalidStatusListener(IEVEcoVCUInvalidStatusListener iEVEcoVCUInvalidStatusListener) throws RemoteException {

    }

    @Override
    public void registerEVPowerDisplayListener(IEVPowerDisplayListener iEVPowerDisplayListener) throws RemoteException {

    }

    @Override
    public void registerEVScanDisplayListener(IEVScanDisplayListener iEVScanDisplayListener) throws RemoteException {

    }

    @Override
    public void registerEcoLevelListener(IEcoLevelListener iEcoLevelListener) throws RemoteException {

    }

    @Override
    public void registerEnergyFlowListener(IEnergyFlowListener iEnergyFlowListener) throws RemoteException {

    }

    @Override
    public void registerFuelEconomyListener(IFuelEconomyListener iFuelEconomyListener) throws RemoteException {

    }

    @Override
    public void registerGreenCarCanCluP02Listener(IGreenCarCanCluP02Listener iGreenCarCanCluP02Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarCanCluPe00Listener(IGreenCarCanCluPe00Listener iGreenCarCanCluPe00Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP02Listener(IGreenCarGwEvP02Listener iGreenCarGwEvP02Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP06ExtraListener(IGreenCarGwEvP06ExtraListener iGreenCarGwEvP06ExtraListener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP06Listener(IGreenCarGwEvP06Listener iGreenCarGwEvP06Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP07Listener(IGreenCarGwEvP07Listener iGreenCarGwEvP07Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP08Listener(IGreenCarGwEvP08Listener iGreenCarGwEvP08Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP09Listener(IGreenCarGwEvP09Listener iGreenCarGwEvP09Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP10Listener(IGreenCarGwEvP10Listener iGreenCarGwEvP10Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarGwEvP11Listener(IGreenCarGwEvP11Listener iGreenCarGwEvP11Listener) throws RemoteException {

    }

    @Override
    public void registerGreenCarIVIMessageListener(IGreenCarIVIMessageListener iGreenCarIVIMessageListener) throws RemoteException {

    }

    @Override
    public void registerOdometryListener(IOdometryListener iOdometryListener) throws RemoteException {

    }

    @Override
    public void sendChargeReservationSet(int i, int i2) throws RemoteException {

    }

    @Override
    public void sendChargeReservationSet01(int i, int i2, int i3, int i4, int i5, int[] iArr, int i6, int i7) throws RemoteException {

    }

    @Override
    public void sendChargeReservationSet02(int i, int i2, int i3, int i4, int i5, int[] iArr, int i6, int i7) throws RemoteException {

    }

    @Override
    public void sendCooperateReservationSet(int i, int i2) throws RemoteException {

    }

    @Override
    public void sendCooperateReservationSet01(int i, int i2, int i3, int[] iArr, int i4, int i5, float f) throws RemoteException {

    }

    @Override
    public void sendCooperateReservationSet02(int i, int i2, int i3, int[] iArr, int i4, int i5, float f) throws RemoteException {

    }

    @Override
    public void sendEVLimitSetting(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RemoteException {

    }

    @Override
    public void sendEVModeStateSetting(int i, int i2) throws RemoteException {

    }

    @Override
    public void sendGraphresetResult(int i) throws RemoteException {

    }

    @Override
    public void sendHuEvP01(IVIMessage iVIMessage) throws RemoteException {

    }

    @Override
    public void sendHuEvP01Setting(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RemoteException {

    }

    @Override
    public void sendHuEvP02(IVIMessage iVIMessage) throws RemoteException {

    }

    @Override
    public void sendHuEvP02Setting(int i, int i2, int i3, int i4, int[] iArr, int i5, float f, int i6, int i7) throws RemoteException {

    }

    @Override
    public void sendHuEvPe00MessageSetting(IVIMessage iVIMessage) throws RemoteException {

    }

    public HuGwE00 huGwE00 = null;

    @Override
    public void sendHuGwE00(IVIMessage iVIMessage) throws RemoteException {

    }

    @Override
    public void sendHuGwE00MessageSetting(IVIMessage iVIMessage) throws RemoteException {
        huGwE00 = (HuGwE00)iVIMessage;
        acChargeLimit = huGwE00.HuTgSocScChgSet / 2;
        dcChargeLimit = huGwE00.HuTgSocQcChgSet / 2;
    }

    @Override
    public void sendHuGwE00Setting(int i, int i2) throws RemoteException {

    }

    @Override
    public void sendHuGwP03Setting(int[] iArr, int[] iArr2) throws RemoteException {

    }

    @Override
    public void sendHuPhevP00(IVIMessage iVIMessage) throws RemoteException {

    }

    @Override
    public void sendPHEVBatteryChargeSet(int i, int i2, int i3, int i4, int i5, int i6, int[] iArr, int i7, int i8) throws RemoteException {

    }

    @Override
    public void sendPHEVBatteryChargeTime(int i, int i2, int i3, int i4, int i5) throws RemoteException {

    }

    @Override
    public void unregisterBatteryChargeListener(IBatteryChargeListener iBatteryChargeListener) throws RemoteException {

    }

    @Override
    public void unregisterBatteryLevelListener(IBatteryLevelListener iBatteryLevelListener) throws RemoteException {

    }

    @Override
    public void unregisterChargeReadyListener(IChargeReadyListener iChargeReadyListener) throws RemoteException {

    }

    @Override
    public void unregisterChargeReservationListener(IChargeReservationListener iChargeReservationListener) throws RemoteException {

    }

    @Override
    public void unregisterEVEcoInterfaceListener(IEVEcoInterfaceListener iEVEcoInterfaceListener) throws RemoteException {

    }

    @Override
    public void unregisterEVEcoVCUInvalidStatusListener(IEVEcoVCUInvalidStatusListener iEVEcoVCUInvalidStatusListener) throws RemoteException {

    }

    @Override
    public void unregisterEVPowerDisplayListener(IEVPowerDisplayListener iEVPowerDisplayListener) throws RemoteException {

    }

    @Override
    public void unregisterEVScanDisplayListener(IEVScanDisplayListener iEVScanDisplayListener) throws RemoteException {

    }

    @Override
    public void unregisterEcoLevelListener(IEcoLevelListener iEcoLevelListener) throws RemoteException {

    }

    @Override
    public void unregisterEnergyFlowListener(IEnergyFlowListener iEnergyFlowListener) throws RemoteException {

    }

    @Override
    public void unregisterFuelEconomyListener(IFuelEconomyListener iFuelEconomyListener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarCanCluP02Listener(IGreenCarCanCluP02Listener iGreenCarCanCluP02Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarCanCluPe00Listener(IGreenCarCanCluPe00Listener iGreenCarCanCluPe00Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP02Listener(IGreenCarGwEvP02Listener iGreenCarGwEvP02Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP06ExtraListener(IGreenCarGwEvP06ExtraListener iGreenCarGwEvP06ExtraListener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP06Listener(IGreenCarGwEvP06Listener iGreenCarGwEvP06Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP07Listener(IGreenCarGwEvP07Listener iGreenCarGwEvP07Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP08Listener(IGreenCarGwEvP08Listener iGreenCarGwEvP08Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP09Listener(IGreenCarGwEvP09Listener iGreenCarGwEvP09Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP10Listener(IGreenCarGwEvP10Listener iGreenCarGwEvP10Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarGwEvP11Listener(IGreenCarGwEvP11Listener iGreenCarGwEvP11Listener) throws RemoteException {

    }

    @Override
    public void unregisterGreenCarIVIMessageListener(IGreenCarIVIMessageListener iGreenCarIVIMessageListener) throws RemoteException {

    }

    @Override
    public void unregisterOdometryListener(IOdometryListener iOdometryListener) throws RemoteException {

    }

    @Override
    public IBinder asBinder() {
        return new IBinder() {
            @Override
            public String getInterfaceDescriptor() throws RemoteException {
                return "FakeIGreenCar";
            }

            @Override
            public boolean pingBinder() {
                return true;
            }

            @Override
            public boolean isBinderAlive() {
                return true;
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
            public boolean transact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
                return false;
            }

            @Override
            public void linkToDeath(IBinder.DeathRecipient recipient, int flags) throws RemoteException {

            }

            @Override
            public boolean unlinkToDeath(IBinder.DeathRecipient recipient, int flags) {
                return false;
            }
        };
    }
}
