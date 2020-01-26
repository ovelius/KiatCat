package com.lge.ivi.greencar.utils;

import android.content.Context;
import android.preference.PreferenceManager;
import android.util.Log;
import com.lge.ivi.greencar.data.ChargeLimitItem;
import com.lge.ivi.greencar.GreenCarManager;
import com.lge.ivi.message.HuGwE00;

public class ChargeLimitUtils {
    public static ChargeLimitItem chargeLimitDataSync(Context context) {
        ChargeLimitItem chargeLimitBMSData = getChargeLimitBMSData(context);
        saveAVNPreferenceData(context, chargeLimitBMSData);
        Log.d("GreenCar", "GreenCar-- ChargeLimitUtils chargeLimitDataSync() bmsData.mFastLimit" + chargeLimitBMSData.mFastLimit);
        Log.d("GreenCar", "GreenCar-- ChargeLimitUtils chargeLimitDataSync() bmsData.mNormalLimit" + chargeLimitBMSData.mNormalLimit);
        sendFrameworkDBTeleHuGwE00(context);
        return chargeLimitBMSData;
    }

    public static ChargeLimitItem getAVNPreferenceData(Context context) {
        return new ChargeLimitItem(getFastChargeLimitPreference(context), getNormalChargeLimitPreference(context), getLocationChargeLimitPreference(context));
    }

    public static ChargeLimitItem getChargeLimitBMSData(Context context) {
        GreenCarManager instance = GreenCarManager.getInstance(context);
        return new ChargeLimitItem(instance.getCrBmsTgSocQcChg(), instance.getCrBmsTgSocScChg(), instance.getCrBmsTgSocGpsChg());
    }

    public static int getFastChargeLimitBMS(Context context) {
        return GreenCarManager.getInstance(context).getCrBmsTgSocQcChg();
    }

    public static int getFastChargeLimitPreference(Context context) {
        char c = 'P';
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getInt(Constants.PREFERENCES_CHARGE_LIMIT_FAST, 80);
        } catch (Exception e) {
            Log.d("GreenCar", "GreenCar-- ChargeLimitUtils LOAD getLowChargeStandPreference FAIL:" + e.toString());
            return c;
        }
    }

    public static int getLocationChargeLimitBMS(Context context) {
        return GreenCarManager.getInstance(context).getCrBmsTgSocGpsChg();
    }

    public static int getLocationChargeLimitPreference(Context context) {
        char c = 'P';
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getInt(Constants.PREFERENCES_CHARGE_LIMIT_IN_LOCATION, 80);
        } catch (Exception e) {
            Log.d("GreenCar", "GreenCar-- ChargeLimitUtils LOAD getChargeConnectCablePreference FAIL:" + e.toString());
            return c;
        }
    }

    public static int getNormalChargeLimitBMS(Context context) {
        return GreenCarManager.getInstance(context).getCrBmsTgSocScChg();
    }

    public static int getNormalChargeLimitPreference(Context context) {
        char c = 'P';
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getInt(Constants.PREFERENCES_CHARGE_LIMIT_NORMAL, 80);
        } catch (Exception e) {
            Log.d("GreenCar", "GreenCar-- ChargeLimitUtils LOAD getChargeConnectCablePreference FAIL:" + e.toString());
            return c;
        }
    }

    public static boolean isInvalid(int i) {
        return i % 10 != 0 || 100 < i || i < 10;
    }

    public static void saveAVNPreferenceData(Context context, ChargeLimitItem chargeLimitItem) {
        try {
            GreenCarPreference greenCarPreference = new GreenCarPreference(context);
            greenCarPreference.put(Constants.PREFERENCES_CHARGE_LIMIT_FAST, chargeLimitItem.mFastLimit);
            greenCarPreference.put(Constants.PREFERENCES_CHARGE_LIMIT_NORMAL, chargeLimitItem.mNormalLimit);
            greenCarPreference.put(Constants.PREFERENCES_CHARGE_LIMIT_IN_LOCATION, chargeLimitItem.mLocationLimit);
        } catch (Exception e) {
            Log.d("GreenCar", "GreenCar-- ChargeLimitUtils LOAD saveAVNPreferenceData FAIL:" + e.toString());
        }
    }

    public static void sendFrameworkDBTeleHuGwE00(Context context) {
        ChargeLimitItem aVNPreferenceData = getAVNPreferenceData(context);
        HuGwE00 oldValueHuGwE00 = SendHuMessageUtils.getOldValueHuGwE00(context);
        oldValueHuGwE00.setHuTgSocQcChgSet(aVNPreferenceData.mFastLimit * 2);
        oldValueHuGwE00.setHuTgSocScChgSet(aVNPreferenceData.mNormalLimit * 2);
        oldValueHuGwE00.setHuTgSocGpsChgSet(aVNPreferenceData.mLocationLimit * 2);
        Log.d("GreenCar", "GreenCar-- ChargeLimitUtils sendFrameworkDBTeleHuGwE00() HuGwE00 : " + oldValueHuGwE00.toString());
        GreenCarManager.getInstance(context).sendHuGwE00(oldValueHuGwE00);
    }
}
