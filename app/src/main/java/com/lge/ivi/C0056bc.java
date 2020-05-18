package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IModeResponse.Stub;
import com.lge.ivi.ModeManager.ResponseCallback;

/* renamed from: com.lge.ivi.bc */
final class C0056bc extends Stub {

    /* renamed from: a */
    final /* synthetic */ ModeManager f239a;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public final ResponseCallback f240b;

    private C0056bc(ModeManager modeManager, ResponseCallback responseCallback) {
        this.f239a = modeManager;
        this.f240b = responseCallback;
    }

    /* synthetic */ C0056bc(ModeManager modeManager, ResponseCallback responseCallback, C0033as asVar) {
        this(modeManager, responseCallback);
    }

    public void onReject(int i, int i2) {
        if (this.f239a.mHandler == null) {
            Log.e("ModeManager", "onReject, has no handler.");
        } else {
            this.f239a.mHandler.post(new C0058be(this, i, i2));
        }
    }

    public void onSuccess(int i) {
        if (this.f239a.mHandler == null) {
            Log.e("ModeManager", "onSuccess, has no handler.");
        } else {
            this.f239a.mHandler.post(new C0057bd(this, i));
        }
    }
}
