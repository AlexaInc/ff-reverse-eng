package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0953f2 extends Z4 implements InterfaceC1116y5 {
    private static final C0953f2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C0953f2 c0953f2 = new C0953f2();
        zzb = c0953f2;
        Z4.z(C0953f2.class, c0953f2);
    }

    private C0953f2() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new C0953f2();
        }
        AbstractC1105x2 abstractC1105x2 = null;
        if (i6 == 4) {
            return new C0944e2(abstractC1105x2);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final String G() {
        return this.zze;
    }
}
