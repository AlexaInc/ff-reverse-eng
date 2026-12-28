package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class S2 extends F1 implements InterfaceC1139c2 {
    private static final S2 zzb;

    static {
        S2 s22 = new S2();
        zzb = s22;
        F1.z(S2.class, s22);
    }

    private S2() {
    }

    public static S2 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        R2 r22 = null;
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0000", null);
        }
        if (i6 == 3) {
            return new S2();
        }
        if (i6 == 4) {
            return new Q2(r22);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
