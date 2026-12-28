package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class b implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f12938a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12939b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12940c;

    b(com.appff.haptic.FFHapticUtils fFHapticUtils, int i9, int i10) {
        this.f12940c = fFHapticUtils;
        this.f12938a = i9;
        this.f12939b = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        java.lang.Class cls;
        android.os.Vibrator vibrator;
        try {
            cls = this.f12940c.clazzVibrationEffect;
            java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
            android.os.VibrationEffect a9 = com.appff.haptic.a.j.a(cls.getMethod("createExtPreBaked", cls2, cls2).invoke(null, java.lang.Integer.valueOf(this.f12938a), java.lang.Integer.valueOf(this.f12939b)));
            vibrator = this.f12940c.vibrator;
            vibrator.vibrate(a9);
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
    }
}
