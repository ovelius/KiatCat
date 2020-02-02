package com.lge.ivi;

/* renamed from: com.lge.ivi.ac */
class C0012ac implements Runnable {

    /* renamed from: a */
    final /* synthetic */ RetryableListenerCallbackRunnable f138a;

    C0012ac(RetryableListenerCallbackRunnable abVar) {
        this.f138a = abVar;
    }

    public void run() {
        this.f138a.readyListener.onIVIMessageReady();
    }
}
