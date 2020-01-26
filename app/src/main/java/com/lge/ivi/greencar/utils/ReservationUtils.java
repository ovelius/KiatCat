package com.lge.ivi.greencar.utils;

import android.content.Context;
import android.util.Log;
import com.lge.ivi.greencar.GreenCarManager;
import com.lge.ivi.greencar.data.DepartureClimateItem;
import com.lge.ivi.greencar.data.EconomyDataItem;
import com.lge.ivi.message.HuEvP01;
import com.lge.ivi.message.HuEvP02;

public class ReservationUtils {


    public static void sendFrameworkDBTeleHuEvP01(Context context) {

    }

    /*
    public static void sendFrameworkDBTeleHuEvP01(Context context) {
        DatabaseUtil databaseUtil = new DatabaseUtil(context);
        databaseUtil.open();
        EconomyDataItem dBEconomyData = databaseUtil.getDBEconomyData();
        databaseUtil.close();
        HuEvP01 huEvP01 = null;
        if (!EconomyReservationUtils.isDefault(context, dBEconomyData)) {
            huEvP01 = new HuEvP01();
            huEvP01.crHuEconStMinWeekDay = dBEconomyData.mSMinWeekday / 10;
            huEvP01.crHuEconStHrWeekDay = dBEconomyData.mSHourWeekday;
            huEvP01.crHuEconEndMinWeekDay = dBEconomyData.mEMinWeekday / 10;
            huEvP01.crHuEconEndHrWeekDay = dBEconomyData.mEHourWeekday;
            huEvP01.crHuChgCtrMode = dBEconomyData.mChgCtrMod;
        }
        if (huEvP01 != null) {
            Log.d("GreenCar", "GreenCar-- ReservationUtils sendFrameworkDBTeleHuEvP01() huEvP01 : " + huEvP01.toString());
        } else {
            Log.d("GreenCar", "GreenCar-- ReservationUtils sendFrameworkDBTeleHuEvP01() huEvP01 : null");
        }
        GreenCarManager.getInstance(context).sendHuEvP01(huEvP01);
    } */

    public static void sendFrameworkDBTeleHuEvP02(Context context) {

    }
    /*
    public static void sendFrameworkDBTeleHuEvP02(Context context) {
        DatabaseUtil databaseUtil = new DatabaseUtil(context);
        databaseUtil.open();
        DepartureClimateItem dBDepatureClimateData = databaseUtil.getDBDepatureClimateData(1);
        HuEvP02 huEvP02 = null;
        if (!EconomyReservationUtils.isDefault(context, dBDepatureClimateData)) {
            huEvP02 = new HuEvP02();
            huEvP02.crHuDepartSet1Min = dBDepatureClimateData.mDepartMin / 10;
            huEvP02.crHuDepartSet1Hour = dBDepatureClimateData.mDepartHour;
            huEvP02.cfHuDepartSet1Enable = dBDepatureClimateData.mEnable;
            huEvP02.cfHuDepartSet1Sun = dBDepatureClimateData.mDayRepeat[0];
            huEvP02.cfHuDepartSet1Sat = dBDepatureClimateData.mDayRepeat[6];
            huEvP02.cfHuDepartSet1Fri = dBDepatureClimateData.mDayRepeat[5];
            huEvP02.cfHuDepartSet1Thu = dBDepatureClimateData.mDayRepeat[4];
            huEvP02.cfHuDepartSet1Wed = dBDepatureClimateData.mDayRepeat[3];
            huEvP02.cfHuDepartSet1Tue = dBDepatureClimateData.mDayRepeat[2];
            huEvP02.cfHuDepartSet1Mon = dBDepatureClimateData.mDayRepeat[1];
            huEvP02.cfHuDepartSet1TempUnit = dBDepatureClimateData.mTempUnit;
            huEvP02.crHuDepartSet1TempSet = Utils.ReservationTempIdxToHex(dBDepatureClimateData.mTempUnit, dBDepatureClimateData.mTempIdx);
            huEvP02.cfHuDepartSet1PreCondSet = dBDepatureClimateData.mPreCondSet;
            huEvP02.cfHuDepartSet1DefrostCtr = dBDepatureClimateData.mDefrostCtr;
        }
        DepartureClimateItem dBDepatureClimateData2 = databaseUtil.getDBDepatureClimateData(2);
        if (!EconomyReservationUtils.isDefault(context, dBDepatureClimateData2)) {
            if (huEvP02 == null) {
                huEvP02 = new HuEvP02();
            }
            huEvP02.crHuDepartSet2Min = dBDepatureClimateData2.mDepartMin / 10;
            huEvP02.crHuDepartSet2Hour = dBDepatureClimateData2.mDepartHour;
            huEvP02.cfHuDepartSet2Enable = dBDepatureClimateData2.mEnable;
            huEvP02.cfHuDepartSet2Sun = dBDepatureClimateData2.mDayRepeat[0];
            huEvP02.cfHuDepartSet2Sat = dBDepatureClimateData2.mDayRepeat[6];
            huEvP02.cfHuDepartSet2Fri = dBDepatureClimateData2.mDayRepeat[5];
            huEvP02.cfHuDepartSet2Thu = dBDepatureClimateData2.mDayRepeat[4];
            huEvP02.cfHuDepartSet2Wed = dBDepatureClimateData2.mDayRepeat[3];
            huEvP02.cfHuDepartSet2Tue = dBDepatureClimateData2.mDayRepeat[2];
            huEvP02.cfHuDepartSet2Mon = dBDepatureClimateData2.mDayRepeat[1];
        }
        databaseUtil.close();
        if (huEvP02 != null) {
            Log.d("GreenCar", "GreenCar-- ReservationUtils sendFrameworkDBTeleHuEvP02() HuEvP02 : " + huEvP02.toString());
        } else {
            Log.d("GreenCar", "GreenCar-- ReservationUtils sendFrameworkDBTeleHuEvP02() HuEvP02 : null");
        }
        GreenCarManager.getInstance(context).sendHuEvP02(huEvP02);
    } */


}
