package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.e3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1150e3 extends F1 implements InterfaceC1139c2 {
    private static final C1150e3 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C1150e3 c1150e3 = new C1150e3();
        zzb = c1150e3;
        F1.z(C1150e3.class, c1150e3);
    }

    private C1150e3() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new C1150e3();
        }
        AbstractC1145d3 abstractC1145d3 = null;
        if (i6 == 4) {
            return new C1140c3(abstractC1145d3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
