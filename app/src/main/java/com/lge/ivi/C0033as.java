package com.lge.ivi;

import android.util.Log;

/* renamed from: com.lge.ivi.as */
class C0033as implements Runnable {

    /* renamed from: a */
    final /* synthetic */ ModeManager f190a;

    C0033as(ModeManager modeManager) {
        this.f190a = modeManager;
    }

    public void run() {
        if (this.f190a.m50b() == null) {
            Log.e("ModeManager", "Failed to re-initialize. retry it after 300 ms.");
            this.f190a.mHandler.postDelayed(this.f190a.f114l, 300);
        }
    }
}
