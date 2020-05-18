package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IAppTypeChangeListener.Stub;
import com.lge.ivi.ModeManager.AppTypeChangeListener;

/* renamed from: com.lge.ivi.at */
final class C0034at extends Stub {

    /* renamed from: a */
    final /* synthetic */ ModeManager f191a;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public final AppTypeChangeListener f192b;

    private C0034at(ModeManager modeManager, AppTypeChangeListener appTypeChangeListener) {
        this.f191a = modeManager;
        this.f192b = appTypeChangeListener;
    }

    /* synthetic */ C0034at(ModeManager modeManager, AppTypeChangeListener appTypeChangeListener, C0033as asVar) {
        this(modeManager, appTypeChangeListener);
    }

    public void onTopAppTypeChanged(String str, String str2) {
        if (this.f191a.mHandler == null) {
            Log.e("ModeManager", "onAppTypeChanged, has no handler.");
        } else {
            this.f191a.mHandler.post(new C0039au(this, str, str2));
        }
    }
}
