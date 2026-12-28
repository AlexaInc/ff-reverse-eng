package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Z1 extends Z4 implements InterfaceC1116y5 {
    private static final Z1 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        Z1 z12 = new Z1();
        zzb = z12;
        Z4.z(Z1.class, z12);
    }

    private Z1() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            InterfaceC0929c5 interfaceC0929c5 = C0926c2.f14595a;
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", interfaceC0929c5, "zzf", interfaceC0929c5});
        }
        if (i6 == 3) {
            return new Z1();
        }
        AbstractC1105x2 abstractC1105x2 = null;
        if (i6 == 4) {
            return new Y1(abstractC1105x2);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int G() {
        int a5 = AbstractC0935d2.a(this.zzf);
        if (a5 == 0) {
            return 1;
        }
        return a5;
    }

    public final int H() {
        int a5 = AbstractC0935d2.a(this.zze);
        if (a5 == 0) {
            return 1;
        }
        return a5;
    }
}
