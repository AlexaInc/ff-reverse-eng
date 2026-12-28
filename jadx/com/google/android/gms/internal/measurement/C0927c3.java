package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.c3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0927c3 extends Z4 implements InterfaceC1116y5 {
    private static final C0927c3 zzb;
    private InterfaceC0947e5 zzd = Z4.q();
    private InterfaceC0947e5 zze = Z4.q();
    private InterfaceC0956f5 zzf = Z4.t();
    private InterfaceC0956f5 zzg = Z4.t();

    static {
        C0927c3 c0927c3 = new C0927c3();
        zzb = c0927c3;
        Z4.z(C0927c3.class, c0927c3);
    }

    private C0927c3() {
    }

    public static C0918b3 J() {
        return (C0918b3) zzb.k();
    }

    public static C0927c3 L() {
        return zzb;
    }

    static /* synthetic */ void Q(C0927c3 c0927c3, Iterable iterable) {
        InterfaceC0956f5 interfaceC0956f5 = c0927c3.zzf;
        if (!interfaceC0956f5.a()) {
            c0927c3.zzf = Z4.u(interfaceC0956f5);
        }
        AbstractC1052q4.f(iterable, c0927c3.zzf);
    }

    static /* synthetic */ void R(C0927c3 c0927c3, Iterable iterable) {
        InterfaceC0947e5 interfaceC0947e5 = c0927c3.zze;
        if (!interfaceC0947e5.a()) {
            c0927c3.zze = Z4.s(interfaceC0947e5);
        }
        AbstractC1052q4.f(iterable, c0927c3.zze);
    }

    static /* synthetic */ void S(C0927c3 c0927c3, Iterable iterable) {
        InterfaceC0956f5 interfaceC0956f5 = c0927c3.zzg;
        if (!interfaceC0956f5.a()) {
            c0927c3.zzg = Z4.u(interfaceC0956f5);
        }
        AbstractC1052q4.f(iterable, c0927c3.zzg);
    }

    static /* synthetic */ void T(C0927c3 c0927c3, Iterable iterable) {
        InterfaceC0947e5 interfaceC0947e5 = c0927c3.zzd;
        if (!interfaceC0947e5.a()) {
            c0927c3.zzd = Z4.s(interfaceC0947e5);
        }
        AbstractC1052q4.f(iterable, c0927c3.zzd);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzd", "zze", "zzf", J2.class, "zzg", C0945e3.class});
        }
        if (i6 == 3) {
            return new C0927c3();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new C0918b3(abstractC1043p3);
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
        return this.zze.size();
    }

    public final int H() {
        return this.zzg.size();
    }

    public final int I() {
        return this.zzd.size();
    }

    public final List M() {
        return this.zzf;
    }

    public final List N() {
        return this.zze;
    }

    public final List O() {
        return this.zzg;
    }

    public final List P() {
        return this.zzd;
    }
}
