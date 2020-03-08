package com.lge.ivi.GreenCar.Tele;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.lge.ivi.GreenCar.data.ChargeLimitItem;
import com.lge.ivi.GreenCar.data.DepartureClimateItem;
import com.lge.ivi.GreenCar.data.EconomyDataItem;
import com.lge.ivi.GreenCar.utils.ChargeLimitUtils;
import com.lge.ivi.GreenCar.utils.DatabaseUtil;
import com.lge.ivi.GreenCar.utils.EconomyReservationUtils;
import com.lge.ivi.GreenCar.utils.ReservationUtils;
import com.lge.ivi.GreenCar.utils.Utils;
import com.lge.ivi.greencar.GreenCarManager;
import com.lge.ivi.hvac.HvacManager;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TeleUtils {

    /* renamed from: gB */
    static final DecimalFormat f429gB = new DecimalFormat("00");

    /* renamed from: a */
    private static OffpeakPowerInfo m775a(Context context, EconomyDataItem economyDataItem) {
        int i = 1;
        Calendar instance = GregorianCalendar.getInstance();
        instance.clear();
        if (EconomyReservationUtils.isDefault(context, economyDataItem) || EconomyReservationUtils.isEconomyDefault(context, economyDataItem)) {
            return new OffpeakPowerInfo(null, null, Integer.valueOf(0));
        }
        instance.set(11, economyDataItem.getsHourWeekday());
        instance.set(12, economyDataItem.getsMinWeekday());
        Time time = new Time(f429gB.format((long) instance.get(10)) + f429gB.format((long) instance.get(12)), Integer.valueOf(instance.get(9)));
        instance.clear();
        instance.set(11, economyDataItem.geteHourWeekday());
        instance.set(12, economyDataItem.geteMinWeekday());
        OffpeakTime offpeakTime = new OffpeakTime(time, new Time(f429gB.format((long) instance.get(10)) + f429gB.format((long) instance.get(12)), Integer.valueOf(instance.get(9))));
        if (economyDataItem.getChgCtrMod() != 2) {
            if (economyDataItem.getChgCtrMod() == 3) {
                i = 2;
            } else {
                int deEvChgCtrModePreference = EconomyReservationUtils.getDeEvChgCtrModePreference(context);
                if (deEvChgCtrModePreference != 2) {
                    i = deEvChgCtrModePreference == 3 ? 2 : 0;
                }
            }
        }
        return new OffpeakPowerInfo(offpeakTime, null, Integer.valueOf(i));
    }

    /* renamed from: a */
    private static TargetSOC m776a(Context context, int i) {
        int i2;
        double crVcuTgSocDteScChg;
        GreenCarManager instance = GreenCarManager.getInstance(context);
        ChargeLimitItem aVNPreferenceData = ChargeLimitUtils.getAVNPreferenceData(context);
        if (i == 0) {
            i2 = aVNPreferenceData.mFastLimit;
            crVcuTgSocDteScChg = (double) instance.getCrVcuTgSocDteQcChg();
        } else {
            i2 = aVNPreferenceData.mNormalLimit;
            crVcuTgSocDteScChg = (double) instance.getCrVcuTgSocDteScChg();
        }
        return new TargetSOC(Integer.valueOf(i), Integer.valueOf(i2), new DrvDistance(Integer.valueOf(0), new DistanceType(Double.valueOf(crVcuTgSocDteScChg), Integer.valueOf(1))));
    }

    /* renamed from: a */
    private static JSONObject m777a(ArrayList arrayList) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        while (i < arrayList.size()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("value", ((TargetSOC) arrayList.get(i)).dte.distanceType.value);
                jSONObject3.put("unit", ((TargetSOC) arrayList.get(i)).dte.distanceType.unit);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("type", ((TargetSOC) arrayList.get(i)).dte.type);
                jSONObject4.put("distanceType", jSONObject3);
                jSONObject2.put("plugType", ((TargetSOC) arrayList.get(i)).plugType);
                jSONObject2.put("targetSOClevel", ((TargetSOC) arrayList.get(i)).targetSOClevel);
                jSONObject2.put("dte", jSONObject4);
                jSONArray.put(jSONObject2);
                i++;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        jSONObject.put("targetSOClist", jSONArray);
        return jSONObject;
    }

    /* renamed from: a */
    private static boolean m778a(DepartureClimateItem departureClimateItem) {
        return departureClimateItem.mDepartHour == 31 && departureClimateItem.mDepartMin == 70;
    }

    /* renamed from: b */
    private static ReservChargeInfoDetailSTD m779b(Context context, int i) {
        HvacInfoSTD hvacInfoSTD;
        DatabaseUtil databaseUtil = new DatabaseUtil(context);
        databaseUtil.open();
        DepartureClimateItem dBDepatureClimateData = databaseUtil.getDBDepatureClimateData(i);
        databaseUtil.close();
        if (EconomyReservationUtils.isDefault(context, dBDepatureClimateData)) {
            Time time = new Time("1200", Integer.valueOf(0));
            ArrayList arrayList = new ArrayList();
            if (arrayList.size() == 0) {
                arrayList.add(Integer.valueOf(9));
            }
            ReservInfoSTD reservInfoSTD = new ReservInfoSTD(arrayList, time);
            if (i == 1) {
                return new ReservChargeInfoDetailSTD(reservInfoSTD, null, Boolean.valueOf(false), null);
            }
            return null;
        }
        Calendar instance = GregorianCalendar.getInstance();
        instance.clear();
        instance.set(11, dBDepatureClimateData.getDepartHour());
        instance.set(12, dBDepatureClimateData.getDepartMin());
        Time time2 = new Time(f429gB.format((long) instance.get(10)) + f429gB.format((long) instance.get(12)), Integer.valueOf(instance.get(9)));
        DepartureClimateItem departureClimateVCUData = EconomyReservationUtils.getDepartureClimateVCUData(context, true);
        DepartureClimateItem departureClimateVCUData2 = EconomyReservationUtils.getDepartureClimateVCUData(context, false);
        if ((i == 1 && m778a(departureClimateVCUData)) || (i == 2 && m778a(departureClimateVCUData2))) {
            time2 = new Time("1200", Integer.valueOf(0));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < 7; i2++) {
            if (dBDepatureClimateData.getDayRepeat()[i2] == 1) {
                arrayList2.add(Integer.valueOf(i2));
            }
        }
        if (arrayList2.size() == 0) {
            arrayList2.add(Integer.valueOf(9));
        }
        ReservInfoSTD reservInfoSTD2 = new ReservInfoSTD(arrayList2, time2);
        boolean z = dBDepatureClimateData.getEnableSet() == 1;
        if (i == 1) {
            int preCondSet = dBDepatureClimateData.getPreCondSet();
            boolean z2 = dBDepatureClimateData.getDefrostCtr() == 1;
            int temperatureSpecification = (int) HvacManager.getInstance().getTemperatureSpecification();
            int ReservationTempIdxToHex = Utils.ReservationTempIdxToHex(dBDepatureClimateData.mTempUnit, dBDepatureClimateData.mTempIdx);
            hvacInfoSTD = new HvacInfoSTD(Integer.valueOf(preCondSet), Boolean.valueOf(z2), new AirTempSTD(ReservationTempIdxToHex < 10 ? "0" + Integer.toHexString(ReservationTempIdxToHex).toUpperCase() + "H" : Integer.toHexString(ReservationTempIdxToHex).toUpperCase() + "H", Integer.valueOf(dBDepatureClimateData.mTempUnit == 2 ? 1 : 0), Integer.valueOf(temperatureSpecification)));
        } else {
            hvacInfoSTD = null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(m776a(context, 0));
        arrayList3.add(m776a(context, 1));
        return new ReservChargeInfoDetailSTD(reservInfoSTD2, null, Boolean.valueOf(z), hvacInfoSTD);
    }

    public static void sendEVC_10(Context context) {
        DayTimePeriod dayTimePeriod;
        Intent intent = new Intent("com.hkmc.telematics.rcs.action.REQUEST_CENTER_JSON");
        intent.putExtra("com.hkmc.telematics.rcs.extra.HOST", "ISS");
        intent.putExtra("com.hkmc.telematics.rcs.extra.SERVICE_URI", "/evc/mo/reserv");
        GreenCarManager instance = GreenCarManager.getInstance(context);
        ReservChargeInfoSTD reservChargeInfoSTD = null;
        ReservChargeInfoSTD reservChargeInfoSTD2 = null;
        ReservChargeInfoDetailSTD b = m779b(context, 1);
        ReservChargeInfoDetailSTD b2 = m779b(context, 2);
        if (b != null) {
            reservChargeInfoSTD = new ReservChargeInfoSTD(b);
        }
        if (b2 != null) {
            reservChargeInfoSTD2 = new ReservChargeInfoSTD(b2);
        }
        DatabaseUtil databaseUtil = new DatabaseUtil(context);
        databaseUtil.open();
        EconomyDataItem dBEconomyData = databaseUtil.getDBEconomyData();
        OffpeakPowerInfo a = m775a(context, dBEconomyData);
        int i = (dBEconomyData.mChgCtrMod == 0 || dBEconomyData.mChgCtrMod == 1) ? 0 : 1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(m776a(context, 0));
        arrayList.add(m776a(context, 1));
        Calendar nextDepartureTextUpdate = ReservationUtils.nextDepartureTextUpdate(context, databaseUtil, null, false);
        databaseUtil.close();
        new SimpleDateFormat("yyyyMMdd");
        if (nextDepartureTextUpdate != null) {
            Calendar calendar = (Calendar) nextDepartureTextUpdate.clone();
            calendar.set(11, instance.getCrEvSchedChgStHr());
            calendar.set(12, instance.getCrEvSchedChgStMin());
            calendar.set(7, instance.getCrEvSchedChgStDay() + 1);
            DateDayTime dateDayTime = new DateDayTime(null, Integer.valueOf(calendar.get(7) - 1), new Time(f429gB.format((long) calendar.get(10)) + f429gB.format((long) calendar.get(12)), Integer.valueOf(calendar.get(9))));
            calendar.clear();
            Calendar calendar2 = (Calendar) nextDepartureTextUpdate.clone();
            calendar2.set(11, instance.getCrEvSchedChgEndHr());
            calendar2.set(12, instance.getCrEvSchedChgEndMin());
            calendar2.set(7, instance.getCrEvSchedChgEndDay() + 1);
            dayTimePeriod = new DayTimePeriod(dateDayTime, new DateDayTime(null, Integer.valueOf(calendar2.get(7) - 1), new Time(f429gB.format((long) calendar2.get(10)) + f429gB.format((long) calendar2.get(12)), Integer.valueOf(calendar2.get(9)))));
        } else {
            dayTimePeriod = null;
        }
        String jSONObject = new ReservChargeInfosSTD(reservChargeInfoSTD, reservChargeInfoSTD2, a, Integer.valueOf(i), dayTimePeriod, arrayList).makeJson().toString();
        Utils.setDBData("ReservChargeInfosSTD", jSONObject);
        intent.putExtra("com.hkmc.telematics.rcs.extra.JSON", jSONObject);
        context.sendBroadcast(intent);
        Log.d("GreenCar", "GreenCar-- TeleUtils sendEVC_10 send sendBroadcast : " + jSONObject);
    }

    public static void sendEVC_20(Context context) {
        Intent intent = new Intent("com.hkmc.telematics.rcs.action.REQUEST_CENTER_JSON");
        intent.putExtra("com.hkmc.telematics.rcs.extra.HOST", "ISS");
        intent.putExtra("com.hkmc.telematics.rcs.extra.SERVICE_URI", "/evc/mo/socset");
        ArrayList arrayList = new ArrayList();
        arrayList.add(m776a(context, 0));
        arrayList.add(m776a(context, 1));
        String jSONObject = m777a(arrayList).toString();
        intent.putExtra("com.hkmc.telematics.rcs.extra.JSON", jSONObject);
        context.sendBroadcast(intent);
        Log.d("GreenCar", "GreenCar-- TeleUtils sendEVC_20 send sendBroadcast : " + jSONObject);
    }
}
