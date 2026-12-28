package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E1 extends Z4 implements InterfaceC1116y5 {
    private static final E1 zzb;
    private int zzd;
    private int zze;
    private InterfaceC0956f5 zzf = Z4.t();
    private InterfaceC0956f5 zzg = Z4.t();
    private boolean zzh;
    private boolean zzi;

    static {
        E1 e12 = new E1();
        zzb = e12;
        Z4.z(E1.class, e12);
    }

    private E1() {
    }

    static /* synthetic */ void N(E1 e12, int i5, G1 g12) {
        g12.getClass();
        InterfaceC0956f5 interfaceC0956f5 = e12.zzg;
        if (!interfaceC0956f5.a()) {
            e12.zzg = Z4.u(interfaceC0956f5);
        }
        e12.zzg.set(i5, g12);
    }

    static /* synthetic */ void O(E1 e12, int i5, O1 o12) {
        o12.getClass();
        InterfaceC0956f5 interfaceC0956f5 = e12.zzf;
        if (!interfaceC0956f5.a()) {
            e12.zzf = Z4.u(interfaceC0956f5);
        }
        e12.zzf.set(i5, o12);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzd", "zze", "zzf", O1.class, "zzg", G1.class, "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new E1();
        }
        T1 t12 = null;
        if (i6 == 4) {
            return new D1(t12);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zze;
    }

    public final int G() {
        return this.zzg.size();
    }

    public final int H() {
        return this.zzf.size();
    }

    public final G1 J(int i5) {
        return (G1) this.zzg.get(i5);
    }

    public final O1 K(int i5) {
        return (O1) this.zzf.get(i5);
    }

    public final List L() {
        return this.zzg;
    }

    public final List M() {
        return this.zzf;
    }

    public final boolean P() {
        return (this.zzd & 1) != 0;
    }
}
