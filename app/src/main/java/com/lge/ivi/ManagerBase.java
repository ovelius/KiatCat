package com.lge.ivi;

import android.os.Handler;
import android.os.Looper;

public class ManagerBase {
    private static final String PROPERTY_DEBUG_PREFIX = "persist.sys.debug.";
    protected Handler mHandler;

    public ManagerBase() {
        Looper looper = Looper.myLooper();
        if (looper == null) {
            looper = Looper.getMainLooper();
        }
        if (looper != null) {
            this.mHandler = new Handler(looper);
        }
    }

    public void setLooper(Looper l) {
        this.mHandler = new Handler(l);
    }

    protected static boolean getDebugState(String postfix) {
        //return SystemProperties.get(PROPERTY_DEBUG_PREFIX + postfix, IviUpgrade.UPGRADE_STARTED_TIME_NONE).equals("1");
        return false;
    }
}
