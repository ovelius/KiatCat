package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.app.ISystemPopup.Stub;
import com.lge.ivi.app.SystemPopup;

/* renamed from: com.lge.ivi.bf */
final class C0059bf extends Stub {

    /* renamed from: a */
    final /* synthetic */ ModeManager f246a;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public final SystemPopup f247b;

    /* renamed from: c */
    private final int f248c;

    /* renamed from: d */
    private final int f249d;

    /* renamed from: e */
    private final long f250e;

    public C0059bf(ModeManager modeManager, SystemPopup systemPopup, int i, int i2, long j) {
        this.f246a = modeManager;
        this.f247b = systemPopup;
        this.f248c = i;
        this.f249d = i2;
        this.f250e = j;
    }

    /* renamed from: a */
    public int mo556a() {
        return this.f248c;
    }

    /* renamed from: b */
    public int mo557b() {
        return this.f249d;
    }

    /* renamed from: c */
    public long mo558c() {
        return this.f250e;
    }

    public void dismiss() {
        if (this.f246a.mHandler == null) {
            Log.e("ModeManager", "dismiss, has no handler.");
        } else {
            this.f246a.mHandler.post(new C0060bg(this));
        }
    }
}
