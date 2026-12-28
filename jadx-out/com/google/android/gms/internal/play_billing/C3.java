package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.C3 zzb;
    private int zzd;
    private int zze;

    static {
        com.google.android.gms.internal.play_billing.C3 c32 = new com.google.android.gms.internal.play_billing.C3();
        zzb = c32;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.C3.class, c32);
    }

    private C3() {
    }

    public static com.google.android.gms.internal.play_billing.C3 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.play_billing.A3.f18277a});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.C3();
        }
        com.google.android.gms.internal.play_billing.B3 b32 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.z3(b32);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
