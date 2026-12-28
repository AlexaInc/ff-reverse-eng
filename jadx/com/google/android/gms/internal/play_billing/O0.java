package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O0 extends F1 implements InterfaceC1139c2 {
    private static final O0 zzb;
    private K1 zzd = F1.u();

    static {
        O0 o02 = new O0();
        zzb = o02;
        F1.z(O0.class, o02);
    }

    private O0() {
    }

    public static N0 C() {
        return (N0) zzb.o();
    }

    static /* synthetic */ void E(O0 o02, Iterable iterable) {
        K1 k12 = o02.zzd;
        if (!k12.a()) {
            int size = k12.size();
            o02.zzd = k12.o(size + size);
        }
        W0.f(iterable, o02.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", M0.class});
        }
        if (i6 == 3) {
            return new O0();
        }
        P0 p02 = null;
        if (i6 == 4) {
            return new N0(p02);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
