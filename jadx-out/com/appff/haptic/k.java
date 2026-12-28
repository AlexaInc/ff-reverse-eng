package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class k implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f12998a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12999b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f13000c;

    k(com.appff.haptic.FFHapticUtils fFHapticUtils, int i9, int i10) {
        this.f13000c = fFHapticUtils;
        this.f12998a = i9;
        this.f12999b = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.content.Context context;
        context = this.f13000c.mContext;
        com.appff.haptic.base.d.a(context).a(this.f12998a, this.f12999b, 0);
    }
}
