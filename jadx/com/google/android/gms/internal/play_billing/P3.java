package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class P3 {
    public static C0 a(M3 m32) {
        K3 k32 = new K3();
        O3 o32 = new O3(k32);
        k32.f15234b = o32;
        k32.f15233a = m32.getClass();
        try {
            k32.f15233a = m32.a(k32);
            return o32;
        } catch (Exception e5) {
            o32.d(e5);
            return o32;
        }
    }
}
