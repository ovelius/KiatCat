package com.lge.ivi;

import android.util.Log;
import android.view.KeyEvent;
import com.lge.ivi.IKeyEventListener.Stub;
import com.lge.ivi.ModeManager.KeyEventListener;

/* renamed from: com.lge.ivi.ax */
final class C0050ax extends Stub {

    /* renamed from: a */
    final /* synthetic */ ModeManager f226a;

    /* renamed from: b */
    private final int[] f227b;
    /* access modifiers changed from: private */

    /* renamed from: c */
    public final KeyEventListener f228c;

    private C0050ax(ModeManager modeManager, int[] iArr, KeyEventListener keyEventListener) {
        this.f226a = modeManager;
        this.f227b = iArr;
        this.f228c = keyEventListener;
    }

    /* synthetic */ C0050ax(ModeManager modeManager, int[] iArr, KeyEventListener keyEventListener, C0033as asVar) {
        this(modeManager, iArr, keyEventListener);
    }

    /* renamed from: a */
    public int[] mo549a() {
        return this.f227b;
    }

    public void onKeyEvent(KeyEvent keyEvent) {
        if (this.f226a.mHandler == null) {
            Log.e("ModeManager", "onKeyEvent, has no handler.");
        } else {
            this.f226a.mHandler.post(new C0051ay(this, keyEvent));
        }
    }
}
