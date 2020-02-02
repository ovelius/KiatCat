package com.lge.ivi;

import android.util.Log;

/* renamed from: com.lge.ivi.aa */
class C0010aa implements Runnable {

    /* renamed from: a */
    final /* synthetic */ OnIVIMessageListener f132a;

    /* renamed from: b */
    final /* synthetic */ int f133b;

    /* renamed from: c */
    final /* synthetic */ byte[] f134c;

    /* renamed from: d */
    final /* synthetic */ C0232z f135d;

    C0010aa(C0232z zVar, OnIVIMessageListener onIVIMessageListener, int i, byte[] bArr) {
        this.f135d = zVar;
        this.f132a = onIVIMessageListener;
        this.f133b = i;
        this.f134c = bArr;
    }

    public void run() {
        synchronized (this.f135d) {
            if (this.f135d.f821d) {
                Log.v("IVIMessageManager", "dispatchIVIMessage: canceled");
            } else {
                this.f132a.onIVIRawMessage(this.f133b, this.f134c, this.f134c.length);
            }
        }
    }
}
