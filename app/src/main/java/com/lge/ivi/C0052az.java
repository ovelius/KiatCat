package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IModeChangeListener.Stub;
import com.lge.ivi.ModeManager.ModeChangeListener;

/* renamed from: com.lge.ivi.az */
final class C0052az extends Stub {

    /* renamed from: a */
    final /* synthetic */ ModeManager f231a;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public final ModeChangeListener f232b;

    private C0052az(ModeManager modeManager, ModeChangeListener modeChangeListener) {
        this.f231a = modeManager;
        this.f232b = modeChangeListener;
    }

    /* synthetic */ C0052az(ModeManager modeManager, ModeChangeListener modeChangeListener, C0033as asVar) {
        this(modeManager, modeChangeListener);
    }

    public void onModeChanged(int i, int i2) {
        if (this.f231a.mHandler == null) {
            Log.e("ModeManager", "onModeChanged, has no handler.");
        } else {
            this.f231a.mHandler.post(new C0054ba(this, i, i2));
        }
    }
}
