package com.lge.ivi;

import android.os.IBinder.DeathRecipient;
import android.util.Log;

/* renamed from: com.lge.ivi.ad */
class IVIServiceDeathRecipient implements DeathRecipient {

    /* renamed from: a */
    final /* synthetic */ IVIMessageManager f139a;

    /* renamed from: b */
    private final IIVIMessageService f140b;

    public IVIServiceDeathRecipient(IVIMessageManager iVIMessageManager, IIVIMessageService iIVIMessageService) {
        this.f139a = iVIMessageManager;
        this.f140b = iIVIMessageService;
    }

    public void binderDied() {
        Log.e("IVIMessageManager", "binderDied, IVIMessageService died? set null to mService. this=" + this.f139a);
        this.f140b.asBinder().unlinkToDeath(this, 0);
        this.f139a.m3a();
    }
}
