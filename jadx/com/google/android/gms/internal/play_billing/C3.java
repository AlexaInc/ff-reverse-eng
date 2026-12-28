package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C3 extends F1 implements InterfaceC1139c2 {
    private static final C3 zzb;
    private int zzd;
    private int zze;

    static {
        C3 c32 = new C3();
        zzb = c32;
        F1.z(C3.class, c32);
    }

    private C3() {
    }

    public static C3 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", A3.f15194a});
        }
        if (i6 == 3) {
            return new C3();
        }
        B3 b32 = null;
        if (i6 == 4) {
            return new z3(b32);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
