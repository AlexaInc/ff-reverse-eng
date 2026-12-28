package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class S2 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.S2 zzb;

    static {
        com.google.android.gms.internal.play_billing.S2 s22 = new com.google.android.gms.internal.play_billing.S2();
        zzb = s22;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.S2.class, s22);
    }

    private S2() {
    }

    public static com.google.android.gms.internal.play_billing.S2 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        com.google.android.gms.internal.play_billing.R2 r22 = null;
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.S2();
        }
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.Q2(r22);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
