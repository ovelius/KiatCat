package com.lge.ivi.greencar.utils;

import android.content.Context;
import android.util.Log;
import com.lge.ivi.greencar.GreenCarManager;
import com.lge.ivi.message.HuEvPe00;
import com.lge.ivi.message.HuGwE00;

public class SendHuMessageUtils {
    public static HuEvPe00 getOldValueHuEvPe00(Context context) {
        return new HuEvPe00();
    }

    public static HuGwE00 getOldValueHuGwE00(Context context) {
        return new HuGwE00();
    }

    public static void sendHuEvPe00(Context context, HuEvPe00 huEvPe00, boolean z, String str) {
        if (huEvPe00 != null) {
            GreenCarManager instance = GreenCarManager.getInstance(context);
            Log.d("GreenCar", "GreenCar-- SendHuMessageUtils-sendHuEvPe00()- className : " + str);
            Log.d("GreenCar", "GreenCar-- SendHuMessageUtils-sendHuEvPe00()- HuEvPe00 : " + huEvPe00);
            instance.sendHuEvPe00MessageSetting(huEvPe00);
        }
    }

    public static void sendHuGwE00(Context context, HuGwE00 huGwE00, String str) {
        if (huGwE00 != null) {
            Log.d("GreenCar", "GreenCar-- SendHuMessageUtils-sendHuGwE00()- className : " + str);
            Log.d("GreenCar", "GreenCar-- SendHuMessageUtils-sendHuGwE00()- HuGwE00 : " + huGwE00);
            GreenCarManager instance = GreenCarManager.getInstance(context);
            huGwE00.setHuTgSocGpsChgSet(255);
            instance.sendHuGwE00MessageSetting(huGwE00);
        }
    }
}
