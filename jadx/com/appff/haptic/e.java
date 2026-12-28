package com.appff.haptic;

import android.os.VibrationEffect;
import android.os.Vibrator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int[] f9886a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int[] f9887b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int[] f9888c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f9889d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f9890e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9891f;

    e(FFHapticUtils fFHapticUtils, int[] iArr, int[] iArr2, int[] iArr3, boolean z5, int i5) {
        this.f9891f = fFHapticUtils;
        this.f9886a = iArr;
        this.f9887b = iArr2;
        this.f9888c = iArr3;
        this.f9889d = z5;
        this.f9890e = i5;
    }

    @Override // java.lang.Runnable
    public void run() {
        Class cls;
        Vibrator vibrator;
        try {
            cls = this.f9891f.clazzVibrationEffect;
            VibrationEffect a5 = com.appff.haptic.a.j.a(cls.getMethod("createEnvelope", int[].class, int[].class, int[].class, Boolean.TYPE, Integer.TYPE).invoke(null, this.f9886a, this.f9887b, this.f9888c, Boolean.valueOf(this.f9889d), Integer.valueOf(this.f9890e)));
            vibrator = this.f9891f.vibrator;
            vibrator.vibrate(a5);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }
}
