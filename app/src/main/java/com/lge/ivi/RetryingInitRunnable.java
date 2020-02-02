package com.lge.ivi;

import android.util.Log;

/* renamed from: com.lge.ivi.y */
class RetryingInitRunnable implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IVIMessageManager manager;

    RetryingInitRunnable(IVIMessageManager iVIMessageManager) {
        this.manager = iVIMessageManager;
    }

    public void run() {
        if (this.manager.getOrBindService() == null) {
            Log.e("IVIMessageManager", "Failed to re-initialize. retry it after 300 ms.");
            this.manager.mHandler.postDelayed(this.manager.initRunnable, 300);
        }
    }
}
