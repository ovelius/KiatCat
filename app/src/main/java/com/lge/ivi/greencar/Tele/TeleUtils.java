package com.lge.ivi.greencar.Tele;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.lge.ivi.greencar.GreenCarManager;

import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TeleUtils {

    /* renamed from: gB */
    static final DecimalFormat f429gB = new DecimalFormat("00");

    /* renamed from: a */
    private static TargetSOC m776a(Context context, int i, int limit) {
        double crVcuTgSocDteScChg;
        GreenCarManager instance = GreenCarManager.getInstance(context);
        if (i == 0) {
            crVcuTgSocDteScChg = (double) instance.getCrVcuTgSocDteQcChg();
        } else {
            crVcuTgSocDteScChg = (double) instance.getCrVcuTgSocDteScChg();
        }
        return new TargetSOC(i, limit, new DrvDistance(0, new DistanceType(crVcuTgSocDteScChg, 1)));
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
        try {
            jSONObject.put("targetSOClist", jSONArray);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        return jSONObject;
    }


    public static void sendEVC_20(Context context, int fastLimit, int normalLimit) {
        Intent intent = new Intent("com.hkmc.telematics.rcs.action.REQUEST_CENTER_JSON");
        intent.putExtra("com.hkmc.telematics.rcs.extra.HOST", "ISS");
        intent.putExtra("com.hkmc.telematics.rcs.extra.SERVICE_URI", "/evc/mo/socset");
        ArrayList arrayList = new ArrayList();
        arrayList.add(m776a(context, 0, fastLimit));
        arrayList.add(m776a(context, 1, normalLimit));
        String jSONObject = m777a(arrayList).toString();
        intent.putExtra("com.hkmc.telematics.rcs.extra.JSON", jSONObject);
        context.sendBroadcast(intent);
        Log.d("GreenCar", "GreenCar-- TeleUtils sendEVC_20 send sendBroadcast : " + jSONObject);
    }
}
