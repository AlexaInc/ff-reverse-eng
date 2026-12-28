package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.e3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0945e3 extends Z4 implements InterfaceC1116y5 {
    private static final C0945e3 zzb;
    private int zzd;
    private int zze;
    private InterfaceC0947e5 zzf = Z4.q();

    static {
        C0945e3 c0945e3 = new C0945e3();
        zzb = c0945e3;
        Z4.z(C0945e3.class, c0945e3);
    }

    private C0945e3() {
    }

    public static C0936d3 I() {
        return (C0936d3) zzb.k();
    }

    static /* synthetic */ void L(C0945e3 c0945e3, Iterable iterable) {
        InterfaceC0947e5 interfaceC0947e5 = c0945e3.zzf;
        if (!interfaceC0947e5.a()) {
            c0945e3.zzf = Z4.s(interfaceC0947e5);
        }
        AbstractC1052q4.f(iterable, c0945e3.zzf);
    }

    static /* synthetic */ void M(C0945e3 c0945e3, int i5) {
        c0945e3.zzd |= 1;
        c0945e3.zze = i5;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new C0945e3();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new C0936d3(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzf.size();
    }

    public final int G() {
        return this.zze;
    }

    public final long H(int i5) {
        return this.zzf.i(i5);
    }

    public final List K() {
        return this.zzf;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }
}
