package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.g2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0962g2 extends Z4 implements InterfaceC1116y5 {
    private static final C0962g2 zzb;
    private int zzd;
    private boolean zzh;
    private InterfaceC0956f5 zze = Z4.t();
    private InterfaceC0956f5 zzf = Z4.t();
    private InterfaceC0956f5 zzg = Z4.t();
    private InterfaceC0956f5 zzi = Z4.t();

    static {
        C0962g2 c0962g2 = new C0962g2();
        zzb = c0962g2;
        Z4.z(C0962g2.class, c0962g2);
    }

    private C0962g2() {
    }

    public static C0962g2 G() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzd", "zze", W1.class, "zzf", Z1.class, "zzg", C0953f2.class, "zzh", "zzi", W1.class});
        }
        if (i6 == 3) {
            return new C0962g2();
        }
        AbstractC1105x2 abstractC1105x2 = null;
        if (i6 == 4) {
            return new U1(abstractC1105x2);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final List H() {
        return this.zzg;
    }

    public final List I() {
        return this.zze;
    }

    public final List J() {
        return this.zzf;
    }

    public final List K() {
        return this.zzi;
    }

    public final boolean L() {
        return this.zzh;
    }

    public final boolean M() {
        return (this.zzd & 1) != 0;
    }
}
