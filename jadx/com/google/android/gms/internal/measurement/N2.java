package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N2 extends Z4 implements InterfaceC1116y5 {
    private static final N2 zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        N2 n22 = new N2();
        zzb = n22;
        Z4.z(N2.class, n22);
    }

    private N2() {
    }

    public static M2 F() {
        return (M2) zzb.k();
    }

    static /* synthetic */ void H(N2 n22, long j5) {
        n22.zzd |= 2;
        n22.zzf = j5;
    }

    static /* synthetic */ void I(N2 n22, String str) {
        str.getClass();
        n22.zzd |= 1;
        n22.zze = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new N2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new M2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
