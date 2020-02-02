package com.lge.ivi;

import android.util.Log;

/* renamed from: com.lge.ivi.y */
class C0231y implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IVIMessageManager f817a;

    C0231y(IVIMessageManager iVIMessageManager) {
        this.f817a = iVIMessageManager;
    }

    public void run() {
        if (this.f817a.m5b() == null) {
            Log.e("IVIMessageManager", "Failed to re-initialize. retry it after 300 ms.");
            this.f817a.mHandler.postDelayed(this.f817a.f14e, 300);
        }
    }
}
