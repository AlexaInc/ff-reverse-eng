package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.i3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1170i3 extends F1 implements InterfaceC1139c2 {
    private static final C1170i3 zzb;
    private int zzd;
    private int zze;

    static {
        C1170i3 c1170i3 = new C1170i3();
        zzb = c1170i3;
        F1.z(C1170i3.class, c1170i3);
    }

    private C1170i3() {
    }

    static /* synthetic */ void C(C1170i3 c1170i3, int i5) {
        c1170i3.zze = i5 - 1;
        c1170i3.zzd |= 1;
    }

    public static C1155f3 D() {
        return (C1155f3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C1160g3.f15487a});
        }
        if (i6 == 3) {
            return new C1170i3();
        }
        AbstractC1165h3 abstractC1165h3 = null;
        if (i6 == 4) {
            return new C1155f3(abstractC1165h3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
