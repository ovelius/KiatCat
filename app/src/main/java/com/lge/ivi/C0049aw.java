package com.lge.ivi;

/* renamed from: com.lge.ivi.aw */
class C0049aw implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f223a;

    /* renamed from: b */
    final /* synthetic */ int f224b;

    /* renamed from: c */
    final /* synthetic */ C0048av f225c;

    C0049aw(C0048av avVar, String str, int i) {
        this.f225c = avVar;
        this.f223a = str;
        this.f224b = i;
    }

    public void run() {
        this.f225c.f222c.onAppVisibilityChanged(this.f223a, this.f224b);
    }
}
