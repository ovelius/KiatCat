package com.lge.ivi;

/* renamed from: com.lge.ivi.ba */
class C0054ba implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f234a;

    /* renamed from: b */
    final /* synthetic */ int f235b;

    /* renamed from: c */
    final /* synthetic */ C0052az f236c;

    C0054ba(C0052az azVar, int i, int i2) {
        this.f236c = azVar;
        this.f234a = i;
        this.f235b = i2;
    }

    public void run() {
        this.f236c.f232b.onModeChanged(this.f234a, this.f235b);
    }
}
