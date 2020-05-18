package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IAppVisibilityChangeListener.Stub;
import com.lge.ivi.ModeManager.AppVisibilityChangeListener;

/* renamed from: com.lge.ivi.av */
final class C0048av extends Stub {

    /* renamed from: a */
    final /* synthetic */ ModeManager f220a;

    /* renamed from: b */
    private final String f221b;
    /* access modifiers changed from: private */

    /* renamed from: c */
    public final AppVisibilityChangeListener f222c;

    private C0048av(ModeManager modeManager, String str, AppVisibilityChangeListener appVisibilityChangeListener) {
        this.f220a = modeManager;
        this.f221b = str;
        this.f222c = appVisibilityChangeListener;
    }

    /* synthetic */ C0048av(ModeManager modeManager, String str, AppVisibilityChangeListener appVisibilityChangeListener, C0033as asVar) {
        this(modeManager, str, appVisibilityChangeListener);
    }

    /* renamed from: a */
    public String mo547a() {
        return this.f221b;
    }

    public void onAppVisibilityChanged(String str, int i) {
        if (this.f220a.mHandler == null) {
            Log.e("ModeManager", "onAppVisibilityChanged, has no handler.");
        } else {
            this.f220a.mHandler.post(new C0049aw(this, str, i));
        }
    }
}
