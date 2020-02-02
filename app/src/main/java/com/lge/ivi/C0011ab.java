package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IIVIMessageReadyListener.Stub;
import com.lge.ivi.IVIMessageManager.IVIMessageReadyListener;

/* renamed from: com.lge.ivi.ab */
final class C0011ab extends Stub {

    /* renamed from: a */
    final /* synthetic */ IVIMessageManager f136a;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public final IVIMessageReadyListener f137b;

    private C0011ab(IVIMessageManager iVIMessageManager, IVIMessageReadyListener iVIMessageReadyListener) {
        this.f136a = iVIMessageManager;
        this.f137b = iVIMessageReadyListener;
    }

    /* synthetic */ C0011ab(IVIMessageManager iVIMessageManager, IVIMessageReadyListener iVIMessageReadyListener, C0231y yVar) {
        this(iVIMessageManager, iVIMessageReadyListener);
    }

    public void onIVIMessageReady() {
        if (this.f136a.mHandler == null) {
            Log.e("IVIMessageManager", "onIVIMessageReady, has no handler.");
        } else {
            this.f136a.mHandler.post(new C0012ac(this));
        }
    }
}
