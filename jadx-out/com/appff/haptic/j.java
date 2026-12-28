package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class j implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.String f12992a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12993b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f12994c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f12995d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f12996e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12997f;

    j(com.appff.haptic.FFHapticUtils fFHapticUtils, java.lang.String str, int i9, int i10, int i11, int i12) {
        this.f12997f = fFHapticUtils;
        this.f12992a = str;
        this.f12993b = i9;
        this.f12994c = i10;
        this.f12995d = i11;
        this.f12996e = i12;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.content.Context context;
        context = this.f12997f.mContext;
        com.appff.haptic.base.d.a(context).a(this.f12992a, this.f12993b, this.f12994c, this.f12995d, this.f12996e);
    }
}
