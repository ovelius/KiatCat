package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.upgrade.IviUpgrade;

public class ConfigInfo {

    /* renamed from: a */
    private static boolean f1a = false;

    /* renamed from: b */
    private static boolean f2b = false;

    /* renamed from: c */
    private static boolean f3c = false;

    /* renamed from: d */
    private static boolean f4d = false;

    /* renamed from: e */
    private static boolean f5e = false;

    /* renamed from: f */
    private static boolean f6f = true;

    /* renamed from: g */
    private static boolean f7g = false;

    /* renamed from: h */
    private static ConfigInfo f8h;

    private ConfigInfo() {
    }

    public static ConfigInfo getInstance() {
        if (f8h == null) {
            f8h = new ConfigInfo();
        }
        return f8h;
    }

    /*
    public static boolean isAUS() {
        if (!f4d) {
            if (IviUpgrade.MARKET_AUS.equals(SystemProperties.get(IviUpgrade.PROP_KEY_UPGRADE_MARKET, IviUpgrade.MARKET_KOR))) {
                f4d = true;
            }
        }
        return f4d;
    }


    public boolean isECALL() {
        String str = IviUpgrade.STR_BLANK;
        try {
            str = CoreConfigManager.getInstance().getEcall();
        } catch (NullPointerException e) {
            Log.w("ConfigInfo", "getEcall is null");
        }
        return IviUpgrade.STR_YES.equals(str);
    } */
}
