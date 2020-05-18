package com.lge.ivi;

/* renamed from: com.lge.ivi.be */
class C0058be implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f243a;

    /* renamed from: b */
    final /* synthetic */ int f244b;

    /* renamed from: c */
    final /* synthetic */ C0056bc f245c;

    C0058be(C0056bc bcVar, int i, int i2) {
        this.f245c = bcVar;
        this.f243a = i;
        this.f244b = i2;
    }

    public void run() {
        this.f245c.f240b.onReject(this.f243a, this.f244b);
    }
}
