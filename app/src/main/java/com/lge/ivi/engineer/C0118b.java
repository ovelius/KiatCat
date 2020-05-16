package com.lge.ivi.engineer;

import android.os.IBinder.DeathRecipient;
import android.util.Log;

/* renamed from: com.lge.ivi.engineer.b */
class C0118b implements DeathRecipient {

    /* renamed from: a */
    final /* synthetic */ EngineerManager f409a;

    /* renamed from: b */
    private final IEngineerManager f410b;

    public C0118b(EngineerManager engineerManager, IEngineerManager iEngineerManager) {
        this.f409a = engineerManager;
        this.f410b = iEngineerManager;
    }

    public void binderDied() {
        Log.e("EngineerManager", "binderDied, EngineerService died? set null to mService. this=" + this.f409a);
        this.f410b.asBinder().unlinkToDeath(this, 0);
        this.f409a.m205c();
    }
}
