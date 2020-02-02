package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IIVIMessageReadyListener.Stub;
import com.lge.ivi.IVIMessageManager.IVIMessageReadyListener;

/* renamed from: com.lge.ivi.ab */
final class RetryableListenerCallbackRunnable extends Stub {

    /* renamed from: a */
    final /* synthetic */ IVIMessageManager mManager;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public final IVIMessageReadyListener readyListener;

    private RetryableListenerCallbackRunnable(IVIMessageManager iVIMessageManager, IVIMessageReadyListener iVIMessageReadyListener) {
        this.mManager = iVIMessageManager;
        this.readyListener = iVIMessageReadyListener;
    }

    /* synthetic */ RetryableListenerCallbackRunnable(IVIMessageManager iVIMessageManager, IVIMessageReadyListener iVIMessageReadyListener, RetryingInitRunnable yVar) {
        this(iVIMessageManager, iVIMessageReadyListener);
    }

    public void onIVIMessageReady() {
        if (this.mManager.mHandler == null) {
            Log.e("IVIMessageManager", "onIVIMessageReady, has no handler.");
        } else {
            this.mManager.mHandler.post(new C0012ac(this));
        }
    }
}
