package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class i implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.String f12988a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12989b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f12990c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12991d;

    i(com.appff.haptic.FFHapticUtils fFHapticUtils, java.lang.String str, int i9, int i10) {
        this.f12991d = fFHapticUtils;
        this.f12988a = str;
        this.f12989b = i9;
        this.f12990c = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.content.Context context;
        context = this.f12991d.mContext;
        com.appff.haptic.base.d.a(context).a(this.f12988a, this.f12989b, 0, this.f12990c, 0);
    }
}
