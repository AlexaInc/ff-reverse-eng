package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class h implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.StringBuilder f12982a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12983b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f12984c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f12985d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f12986e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12987f;

    h(com.appff.haptic.FFHapticUtils fFHapticUtils, java.lang.StringBuilder sb, int i9, int i10, int i11, int i12) {
        this.f12987f = fFHapticUtils;
        this.f12982a = sb;
        this.f12983b = i9;
        this.f12984c = i10;
        this.f12985d = i11;
        this.f12986e = i12;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.content.Context context;
        context = this.f12987f.mContext;
        com.appff.haptic.base.d.a(context).a(this.f12982a.toString(), this.f12983b, this.f12984c, this.f12985d, this.f12986e);
    }
}
