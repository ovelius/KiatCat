package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IIVIMessageDispatcher.Stub;

/* renamed from: com.lge.ivi.z */
class C0232z extends Stub {

    /* renamed from: a */
    final /* synthetic */ IVIMessageManager f818a;

    /* renamed from: b */
    private int[] f819b;

    /* renamed from: c */
    private OnIVIMessageListener f820c;
    /* access modifiers changed from: private */

    /* renamed from: d */
    public boolean f821d;

    private C0232z(IVIMessageManager iVIMessageManager, int[] iArr, OnIVIMessageListener onIVIMessageListener) {
        this.f818a = iVIMessageManager;
        this.f821d = false;
        this.f819b = iArr;
        this.f820c = onIVIMessageListener;
    }

    /* synthetic */ C0232z(IVIMessageManager iVIMessageManager, int[] iArr, OnIVIMessageListener onIVIMessageListener, RetryingInitRunnable yVar) {
        this(iVIMessageManager, iArr, onIVIMessageListener);
    }

    /* access modifiers changed from: 0000 */
    /* renamed from: a */
    public void mo3009a() {
        synchronized (this) {
            this.f821d = true;
        }
    }

    /* access modifiers changed from: 0000 */
    /* renamed from: b */
    public int[] mo3010b() {
        return this.f819b;
    }

    /* access modifiers changed from: 0000 */
    /* renamed from: c */
    public String mo3011c() {
        return this.f820c.toString();
    }

    public void dispatchIVIMessage(int i, byte[] bArr) {
        Log.v("IVIMessageManager", "dispatchIVIMessage: id = 0x" + Integer.toHexString(i));
        if (this.f818a.mHandler == null) {
            Log.e("IVIMessageManager", "No handler. aborting ivi message dispatching.");
            return;
        }
        this.f818a.mHandler.post(new C0010aa(this, this.f820c, i, bArr));
    }
}
