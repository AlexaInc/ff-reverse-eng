package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class e implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int[] f12969a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int[] f12970b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int[] f12971c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f12972d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f12973e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12974f;

    e(com.appff.haptic.FFHapticUtils fFHapticUtils, int[] iArr, int[] iArr2, int[] iArr3, boolean z9, int i9) {
        this.f12974f = fFHapticUtils;
        this.f12969a = iArr;
        this.f12970b = iArr2;
        this.f12971c = iArr3;
        this.f12972d = z9;
        this.f12973e = i9;
    }

    @Override // java.lang.Runnable
    public void run() {
        java.lang.Class cls;
        android.os.Vibrator vibrator;
        try {
            cls = this.f12974f.clazzVibrationEffect;
            android.os.VibrationEffect a9 = com.appff.haptic.a.j.a(cls.getMethod("createEnvelope", int[].class, int[].class, int[].class, java.lang.Boolean.TYPE, java.lang.Integer.TYPE).invoke(null, this.f12969a, this.f12970b, this.f12971c, java.lang.Boolean.valueOf(this.f12972d), java.lang.Integer.valueOf(this.f12973e)));
            vibrator = this.f12974f.vibrator;
            vibrator.vibrate(a9);
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
    }
}
