package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0998k2 extends Z4 implements InterfaceC1116y5 {
    private static final C0998k2 zzb;
    private int zzd;
    private String zze = "";
    private boolean zzf;
    private boolean zzg;
    private int zzh;

    static {
        C0998k2 c0998k2 = new C0998k2();
        zzb = c0998k2;
        Z4.z(C0998k2.class, c0998k2);
    }

    private C0998k2() {
    }

    static /* synthetic */ void I(C0998k2 c0998k2, String str) {
        str.getClass();
        c0998k2.zzd |= 1;
        c0998k2.zze = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new C0998k2();
        }
        AbstractC1105x2 abstractC1105x2 = null;
        if (i6 == 4) {
            return new C0989j2(abstractC1105x2);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzh;
    }

    public final String H() {
        return this.zze;
    }

    public final boolean J() {
        return this.zzf;
    }

    public final boolean K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zzd & 2) != 0;
    }

    public final boolean M() {
        return (this.zzd & 4) != 0;
    }

    public final boolean N() {
        return (this.zzd & 8) != 0;
    }
}
