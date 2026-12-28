package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.a3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0909a3 extends Z4 implements InterfaceC1116y5 {
    private static final C0909a3 zzb;
    private int zzd;
    private int zze = 1;
    private InterfaceC0956f5 zzf = Z4.t();

    static {
        C0909a3 c0909a3 = new C0909a3();
        zzb = c0909a3;
        Z4.z(C0909a3.class, c0909a3);
    }

    private C0909a3() {
    }

    public static X2 F() {
        return (X2) zzb.k();
    }

    static /* synthetic */ void H(C0909a3 c0909a3, N2 n22) {
        n22.getClass();
        InterfaceC0956f5 interfaceC0956f5 = c0909a3.zzf;
        if (!interfaceC0956f5.a()) {
            c0909a3.zzf = Z4.u(interfaceC0956f5);
        }
        c0909a3.zzf.add(n22);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzd", "zze", Y2.f14555a, "zzf", N2.class});
        }
        if (i6 == 3) {
            return new C0909a3();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new X2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
