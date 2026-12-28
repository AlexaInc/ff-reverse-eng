package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class d implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f12966a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12967b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12968c;

    d(com.appff.haptic.FFHapticUtils fFHapticUtils, int i9, int i10) {
        this.f12968c = fFHapticUtils;
        this.f12966a = i9;
        this.f12967b = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.content.Context context;
        context = this.f12968c.mContext;
        com.appff.haptic.base.d.a(context).b(this.f12966a, this.f12967b);
    }
}
