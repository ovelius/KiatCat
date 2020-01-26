package com.lge.ivi.greencar.utils;

import android.content.Context;
import android.util.Log;
import com.lge.ivi.greencar.data.DepartureClimateItem;
import com.lge.ivi.greencar.data.EconomyDataItem;
import com.lge.ivi.greencar.GreenCarManager;

public class EconomyReservationUtils {

    public static int getChgCtrModePreference(Context context) {
        return new GreenCarPreference(context).get(Constants.PREFERENCES_ECONOMY_CHG_CTR_MODE, 1);
    }

    public static int getDeEvChgCtrModePreference(Context context) {
        return new GreenCarPreference(context).get(Constants.PREFERENCES_ECONOMY_CHG_CTR_MODE, 2);
    }

    /*
    public static DepartureClimateItem getDepartureClimateVCUData(Context context, boolean z) {
        int cfEvDepartSet2Enable;
        int crEvDepartSet2Hour;
        int crEvDepartSet2Min;
        int[] cfEvDepartSet2Week;
        int cfEvDepartSet2TempUnit;
        int convertTempSetToTempIdx;
        int cfEvDepartSet2DefrostCtr;
        int cfEvDepartSet2PreCondSet;
        GreenCarManager instance = GreenCarManager.getInstance(context);
        int[] iArr = {0, 0, 0, 0, 0, 0, 0};
        if (z) {
            cfEvDepartSet2Enable = instance.getCfEvDepartSet1Enable();
            crEvDepartSet2Hour = instance.getCrEvDepartSet1Hour();
            crEvDepartSet2Min = instance.getCrEvDepartSet1Min();
            cfEvDepartSet2Week = instance.getCfEvDepartSet1Week();
            cfEvDepartSet2TempUnit = instance.getCfEvDepartSet1TempUnit();
            convertTempSetToTempIdx = convertTempSetToTempIdx(cfEvDepartSet2TempUnit, instance.getCrEvDepartSet1TempSet());
            cfEvDepartSet2DefrostCtr = instance.getCfEvDepartSet1DefrostCtr();
            cfEvDepartSet2PreCondSet = instance.getCfEvDepartSet1PreCondSet();
        } else {
            cfEvDepartSet2Enable = instance.getCfEvDepartSet2Enable();
            crEvDepartSet2Hour = instance.getCrEvDepartSet2Hour();
            crEvDepartSet2Min = instance.getCrEvDepartSet2Min();
            cfEvDepartSet2Week = instance.getCfEvDepartSet2Week();
            cfEvDepartSet2TempUnit = instance.getCfEvDepartSet2TempUnit();
            convertTempSetToTempIdx = convertTempSetToTempIdx(cfEvDepartSet2TempUnit, instance.getCrEvDepartSet2TempSet());
            cfEvDepartSet2DefrostCtr = instance.getCfEvDepartSet2DefrostCtr();
            cfEvDepartSet2PreCondSet = instance.getCfEvDepartSet2PreCondSet();
        }
        if (convertTempSetToTempIdx == -1) {
            Log.e("GreenCar", "GreenCar-- EconomyReservationUtils getDepartureClimateVCUData() temp disp state : " + Utils.getTempDispSts());
            Log.e("GreenCar", "GreenCar-- EconomyReservationUtils getDepartureClimateVCUData() tempIdx : " + convertTempSetToTempIdx);
            convertTempSetToTempIdx = Utils.getTempDispSts() == 1 ? 20 : 18;
        }
        return new DepartureClimateItem(crEvDepartSet2Hour, crEvDepartSet2Min, cfEvDepartSet2Week, convertTempSetToTempIdx, cfEvDepartSet2TempUnit, cfEvDepartSet2DefrostCtr, cfEvDepartSet2PreCondSet, cfEvDepartSet2Enable);
    } */

    public static EconomyDataItem getEconomyVCUData(Context context) {
        GreenCarManager instance = GreenCarManager.getInstance(context);
        return new EconomyDataItem(instance.getCrEvEconStHrWeekDay(), instance.getCrEvEconStMinWeekDay(), instance.getCrEvEconEndHrWeekDay(), instance.getCrEvEconEndMinWeekDay(), instance.getCrEvEconStHrWeekEnd(), instance.getCrEvEconStMinWeekEnd(), instance.getCrEvEconEndHrWeekEnd(), instance.getCrEvEconEndMinWeekEnd(), instance.getCrEvChgCtrMode());
    }

    public static boolean isDeEvClimateDefault(DepartureClimateItem departureClimateItem) {
        if (departureClimateItem == null) {
            return true;
        }
        if (departureClimateItem.mTempIdx == 0 && departureClimateItem.mTempUnit == 0 && departureClimateItem.mDefrostCtr == 0 && departureClimateItem.mPreCondSet == 0) {
            Log.d("GreenCar", "GreenCar-- EconomyReservationUtils isDeEvClimateDefault() true");
            return true;
        }
        Log.d("GreenCar", "GreenCar-- EconomyReservationUtils isDeEvClimateDefault() false");
        return false;
    }

    public static boolean isDefault(Context context, DepartureClimateItem departureClimateItem) {
        if (departureClimateItem == null) {
            return true;
        }
        int[] iArr = Constants.RESERVATION_EMPTY_DAY_VALUE;
        for (int i = 0; i < 7; i++) {
            if (iArr[i] != departureClimateItem.mDayRepeat[i]) {
                return false;
            }
        }
        return true;
    }


    public static void saveChgCtrModePreference(Context context, int i) {
        new GreenCarPreference(context).put(Constants.PREFERENCES_ECONOMY_CHG_CTR_MODE, i);
    }

    public static void saveDepartureClimateVcuData(Context context, DepartureClimateItem departureClimateItem, boolean z) {
        float f;
        if (departureClimateItem != null) {
            try {
                f =  1.0f; // convertTempIdxToTempSet(departureClimateItem.mTempUnit, departureClimateItem.mTempIdx);
            } catch (Exception e) {
                f = Constants.RESERVATION_EMPTY_TEMP;
                Log.d("GreenCar", "GreenCar-- EconomyReservationUtils saveDepartureClimateVcuData() tempSet convert error");
            }
            GreenCarManager.getInstance(context).sendHuEvP02Setting(z ? 0 : 1, departureClimateItem.mDepartMin, departureClimateItem.mDepartHour, departureClimateItem.mEnable, departureClimateItem.mDayRepeat, departureClimateItem.mTempUnit, f, departureClimateItem.mPreCondSet, departureClimateItem.mDefrostCtr);
        }
    }

    public static void saveEconomyVCUData(Context context, EconomyDataItem economyDataItem) {
        if (economyDataItem != null) {
            GreenCarManager instance = GreenCarManager.getInstance(context);
            Log.d("GreenCar", "GreenCar-- EconomyReservationUtils saveEconomyVCUData() mSMinWeekday : " + economyDataItem.mSMinWeekday + " \nmSHourWeekday : " + economyDataItem.mSHourWeekday + " mEMinWeekday : " + economyDataItem.mEMinWeekday + " \nmEHourWeekday : " + economyDataItem.mEHourWeekday + " mSMinWeekend : " + economyDataItem.mSMinWeekend + " \nmSHourWeekend : " + economyDataItem.mSHourWeekend + " mEMinWeekend : " + economyDataItem.mEMinWeekend + " \nmEHourWeekend : " + economyDataItem.mEHourWeekend + " mChgCtrMod : " + economyDataItem.mChgCtrMod);
            instance.sendHuEvP01Setting(economyDataItem.mSMinWeekday, economyDataItem.mSHourWeekday, economyDataItem.mEMinWeekday, economyDataItem.mEHourWeekday, economyDataItem.mSMinWeekend, economyDataItem.mSHourWeekend, economyDataItem.mEMinWeekend, economyDataItem.mEHourWeekend, economyDataItem.mChgCtrMod);
        }
    }
}
