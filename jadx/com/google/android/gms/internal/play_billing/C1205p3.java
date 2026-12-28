package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.p3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1205p3 extends F1 implements InterfaceC1139c2 {
    private static final C1205p3 zzb;
    private int zzd;
    private K1 zze = F1.u();
    private String zzf = "";
    private boolean zzg;

    static {
        C1205p3 c1205p3 = new C1205p3();
        zzb = c1205p3;
        F1.z(C1205p3.class, c1205p3);
    }

    private C1205p3() {
    }

    static /* synthetic */ void C(C1205p3 c1205p3, boolean z5) {
        c1205p3.zzd |= 2;
        c1205p3.zzg = z5;
    }

    public static C1205p3 E() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C1195n3.class, "zzf", "zzg"});
        }
        if (i6 == 3) {
            return new C1205p3();
        }
        AbstractC1200o3 abstractC1200o3 = null;
        if (i6 == 4) {
            return new C1180k3(abstractC1200o3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
