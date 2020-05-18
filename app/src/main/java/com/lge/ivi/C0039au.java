package com.lge.ivi;

/* renamed from: com.lge.ivi.au */
class C0039au implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f203a;

    /* renamed from: b */
    final /* synthetic */ String f204b;

    /* renamed from: c */
    final /* synthetic */ C0034at f205c;

    C0039au(C0034at atVar, String str, String str2) {
        this.f205c = atVar;
        this.f203a = str;
        this.f204b = str2;
    }

    public void run() {
        this.f205c.f192b.onTopAppTypeChanged(this.f203a, this.f204b);
    }
}
