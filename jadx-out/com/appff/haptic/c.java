package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class c implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f12962a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12963b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f12964c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12965d;

    c(com.appff.haptic.FFHapticUtils fFHapticUtils, int i9, int i10, int i11) {
        this.f12965d = fFHapticUtils;
        this.f12962a = i9;
        this.f12963b = i10;
        this.f12964c = i11;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.content.Context context;
        context = this.f12965d.mContext;
        com.appff.haptic.base.d.a(context).a(this.f12962a, this.f12963b, this.f12964c);
    }
}
