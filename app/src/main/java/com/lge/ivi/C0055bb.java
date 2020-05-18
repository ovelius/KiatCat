package com.lge.ivi;

import android.os.IBinder.DeathRecipient;
import android.util.Log;

/* renamed from: com.lge.ivi.bb */
class C0055bb implements DeathRecipient {

    /* renamed from: a */
    final /* synthetic */ ModeManager f237a;

    /* renamed from: b */
    private final IModeService f238b;

    public C0055bb(ModeManager modeManager, IModeService iModeService) {
        this.f237a = modeManager;
        this.f238b = iModeService;
    }

    public void binderDied() {
        Log.e("ModeManager", "binderDied, ModeService died? set null to mService. this=" + this.f237a);
        this.f238b.asBinder().unlinkToDeath(this, 0);
        this.f237a.m49a();
    }
}
