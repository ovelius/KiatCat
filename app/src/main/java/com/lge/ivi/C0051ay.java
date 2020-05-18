package com.lge.ivi;

import android.view.KeyEvent;

/* renamed from: com.lge.ivi.ay */
class C0051ay implements Runnable {

    /* renamed from: a */
    final /* synthetic */ KeyEvent f229a;

    /* renamed from: b */
    final /* synthetic */ C0050ax f230b;

    C0051ay(C0050ax axVar, KeyEvent keyEvent) {
        this.f230b = axVar;
        this.f229a = keyEvent;
    }

    public void run() {
        this.f230b.f228c.onKeyEvent(this.f229a);
    }
}
