package com.lge.ivi;

import android.util.Log;
import com.lge.ivi.IIVIMessageDispatcher.Stub;

/* renamed from: com.lge.ivi.z */
class IVIMessageCallbackWrapper extends Stub {

    /* renamed from: a */
    final /* synthetic */ IVIMessageManager messageManager;

    /* renamed from: b */
    private int[] f819b;

    /* renamed from: c */
    private OnIVIMessageListener onIVIMessageListener;
    /* access modifiers changed from: private */

    /* renamed from: d */
    public boolean f821d;

    public IVIMessageCallbackWrapper(IVIMessageManager iVIMessageManager, int[] iArr, OnIVIMessageListener onIVIMessageListener) {
        this.messageManager = iVIMessageManager;
        this.f821d = false;
        this.f819b = iArr;
        this.onIVIMessageListener = onIVIMessageListener;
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

    public String listenerKey() {
        return this.onIVIMessageListener.toString();
    }

    public void dispatchIVIMessage(int i, byte[] bArr) {
        Log.v("IVIMessageManager", "dispatchIVIMessage: id = 0x" + Integer.toHexString(i));
        if (this.messageManager.mHandler == null) {
            Log.e("IVIMessageManager", "No handler. aborting ivi message dispatching.");
            return;
        }
        this.messageManager.mHandler.post(new MessageCallbackRunnable(this, this.onIVIMessageListener, i, bArr));
    }
}
