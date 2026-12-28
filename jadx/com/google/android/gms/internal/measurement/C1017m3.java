package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1017m3 extends Z4 implements InterfaceC1116y5 {
    private static final C1017m3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        C1017m3 c1017m3 = new C1017m3();
        zzb = c1017m3;
        Z4.z(C1017m3.class, c1017m3);
    }

    private C1017m3() {
    }

    public static C0954f3 F() {
        return (C0954f3) zzb.k();
    }

    public static C1017m3 I() {
        return zzb;
    }

    static /* synthetic */ void J(C1017m3 c1017m3, EnumC0972h3 enumC0972h3) {
        c1017m3.zzf = enumC0972h3.a();
        c1017m3.zzd |= 2;
    }

    static /* synthetic */ void M(C1017m3 c1017m3, int i5) {
        c1017m3.zzg = i5 - 1;
        c1017m3.zzd |= 4;
    }

    static /* synthetic */ void N(C1017m3 c1017m3, int i5) {
        c1017m3.zze = i5 - 1;
        c1017m3.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", C0999k3.f14697a, "zzf", C0963g3.f14632a, "zzg", C0981i3.f14674a});
        }
        if (i6 == 3) {
            return new C1017m3();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new C0954f3(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final EnumC0972h3 G() {
        EnumC0972h3 b5 = EnumC0972h3.b(this.zzf);
        return b5 == null ? EnumC0972h3.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : b5;
    }

    public final int K() {
        int a5 = AbstractC0990j3.a(this.zzg);
        if (a5 == 0) {
            return 1;
        }
        return a5;
    }

    public final int L() {
        int a5 = AbstractC1008l3.a(this.zze);
        if (a5 == 0) {
            return 1;
        }
        return a5;
    }
}
