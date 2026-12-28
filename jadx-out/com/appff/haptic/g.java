package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class g implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.StringBuilder f12978a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12979b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f12980c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12981d;

    g(com.appff.haptic.FFHapticUtils fFHapticUtils, java.lang.StringBuilder sb, int i9, int i10) {
        this.f12981d = fFHapticUtils;
        this.f12978a = sb;
        this.f12979b = i9;
        this.f12980c = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.content.Context context;
        context = this.f12981d.mContext;
        com.appff.haptic.base.d.a(context).a(this.f12978a.toString(), this.f12979b, 0, this.f12980c, 0);
    }
}
