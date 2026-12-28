package com.appff.haptic;

import android.os.VibrationEffect;
import android.os.Vibrator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f9855a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9856b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9857c;

    b(FFHapticUtils fFHapticUtils, int i5, int i6) {
        this.f9857c = fFHapticUtils;
        this.f9855a = i5;
        this.f9856b = i6;
    }

    @Override // java.lang.Runnable
    public void run() {
        Class cls;
        Vibrator vibrator;
        try {
            cls = this.f9857c.clazzVibrationEffect;
            Class<?> cls2 = Integer.TYPE;
            VibrationEffect a5 = com.appff.haptic.a.j.a(cls.getMethod("createExtPreBaked", cls2, cls2).invoke(null, Integer.valueOf(this.f9855a), Integer.valueOf(this.f9856b)));
            vibrator = this.f9857c.vibrator;
            vibrator.vibrate(a5);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }
}
