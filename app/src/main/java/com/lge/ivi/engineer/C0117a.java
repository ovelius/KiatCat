package com.lge.ivi.engineer;

import android.bluetooth.BluetoothAdapter;
import android.util.Log;

/* renamed from: com.lge.ivi.engineer.a */
class C0117a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ EngineerManager f408a;

    C0117a(EngineerManager engineerManager) {
        this.f408a = engineerManager;
    }

    public void run() {
        IEngineerManager b = this.f408a.m202b();
        if (b == null) {
            Log.e("EngineerManager", "Failed to re-initialize. retry it after 500 ms.");
            this.f408a.f399f.postDelayed(this.f408a.f407n, 500);
        } else {
            this.f408a.m200a(b);
        }
        if (this.f408a.f396b == null) {
            this.f408a.f396b = BluetoothAdapter.getDefaultAdapter();
        }
    }
}
