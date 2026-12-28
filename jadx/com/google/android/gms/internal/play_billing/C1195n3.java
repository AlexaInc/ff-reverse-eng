package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.n3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1195n3 extends F1 implements InterfaceC1139c2 {
    private static final C1195n3 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C1195n3 c1195n3 = new C1195n3();
        zzb = c1195n3;
        F1.z(C1195n3.class, c1195n3);
    }

    private C1195n3() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C1190m3.f15533a, "zzf"});
        }
        if (i6 == 3) {
            return new C1195n3();
        }
        AbstractC1200o3 abstractC1200o3 = null;
        if (i6 == 4) {
            return new C1185l3(abstractC1200o3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
