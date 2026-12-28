package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.i3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1530i3 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.C1530i3 zzb;
    private int zzd;
    private int zze;

    static {
        com.google.android.gms.internal.play_billing.C1530i3 c1530i3 = new com.google.android.gms.internal.play_billing.C1530i3();
        zzb = c1530i3;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.C1530i3.class, c1530i3);
    }

    private C1530i3() {
    }

    static /* synthetic */ void C(com.google.android.gms.internal.play_billing.C1530i3 c1530i3, int i9) {
        c1530i3.zze = i9 - 1;
        c1530i3.zzd |= 1;
    }

    public static com.google.android.gms.internal.play_billing.C1515f3 D() {
        return (com.google.android.gms.internal.play_billing.C1515f3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.play_billing.C1520g3.f18570a});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.C1530i3();
        }
        com.google.android.gms.internal.play_billing.AbstractC1525h3 abstractC1525h3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.C1515f3(abstractC1525h3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
