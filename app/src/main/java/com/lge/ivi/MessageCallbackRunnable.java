package com.lge.ivi;

import android.util.Log;

/* renamed from: com.lge.ivi.aa */
class MessageCallbackRunnable implements Runnable {

    /* renamed from: a */
    final /* synthetic */ OnIVIMessageListener listener;

    /* renamed from: b */
    final /* synthetic */ int f133b;

    /* renamed from: c */
    final /* synthetic */ byte[] f134c;

    /* renamed from: d */
    final /* synthetic */ IVIMessageCallbackWrapper f135d;

    MessageCallbackRunnable(IVIMessageCallbackWrapper zVar, OnIVIMessageListener onIVIMessageListener, int i, byte[] bArr) {
        this.f135d = zVar;
        this.listener = onIVIMessageListener;
        this.f133b = i;
        this.f134c = bArr;
    }

    public void run() {
        synchronized (this.f135d) {
            if (this.f135d.f821d) {
                Log.v("IVIMessageManager", "dispatchIVIMessage: canceled");
            } else {
                this.listener.onIVIRawMessage(this.f133b, this.f134c, this.f134c.length);
            }
        }
    }
}
