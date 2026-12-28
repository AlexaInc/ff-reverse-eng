package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class P3 {
    public static com.google.android.gms.internal.play_billing.C0 a(com.google.android.gms.internal.play_billing.M3 m32) {
        com.google.android.gms.internal.play_billing.K3 k32 = new com.google.android.gms.internal.play_billing.K3();
        com.google.android.gms.internal.play_billing.O3 o32 = new com.google.android.gms.internal.play_billing.O3(k32);
        k32.f18317b = o32;
        k32.f18316a = m32.getClass();
        try {
            k32.f18316a = m32.a(k32);
            return o32;
        } catch (java.lang.Exception e9) {
            o32.d(e9);
            return o32;
        }
    }
}
