package com.lge.ivi;

/* renamed from: com.lge.ivi.bd */
class C0057bd implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f241a;

    /* renamed from: b */
    final /* synthetic */ C0056bc f242b;

    C0057bd(C0056bc bcVar, int i) {
        this.f242b = bcVar;
        this.f241a = i;
    }

    public void run() {
        this.f242b.f240b.onSuccess(this.f241a);
    }
}
