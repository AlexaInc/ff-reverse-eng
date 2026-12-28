package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class U2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.U2 zzb;
    private int zzd;
    private com.google.android.gms.internal.measurement.InterfaceC1316f5 zze = com.google.android.gms.internal.measurement.Z4.t();
    private java.lang.String zzf = "";
    private java.lang.String zzg = "";
    private int zzh;

    static {
        com.google.android.gms.internal.measurement.U2 u22 = new com.google.android.gms.internal.measurement.U2();
        zzb = u22;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.U2.class, u22);
    }

    private U2() {
    }

    public static com.google.android.gms.internal.measurement.S2 G() {
        return (com.google.android.gms.internal.measurement.S2) zzb.k();
    }

    public static com.google.android.gms.internal.measurement.S2 H(com.google.android.gms.internal.measurement.U2 u22) {
        com.google.android.gms.internal.measurement.W4 k9 = zzb.k();
        k9.q(u22);
        return (com.google.android.gms.internal.measurement.S2) k9;
    }

    static /* synthetic */ void N(com.google.android.gms.internal.measurement.U2 u22, java.lang.Iterable iterable) {
        u22.V();
        com.google.android.gms.internal.measurement.AbstractC1412q4.f(iterable, u22.zze);
    }

    static /* synthetic */ void O(com.google.android.gms.internal.measurement.U2 u22, com.google.android.gms.internal.measurement.W2 w22) {
        w22.getClass();
        u22.V();
        u22.zze.add(w22);
    }

    static /* synthetic */ void Q(com.google.android.gms.internal.measurement.U2 u22, int i9, com.google.android.gms.internal.measurement.W2 w22) {
        w22.getClass();
        u22.V();
        u22.zze.set(i9, w22);
    }

    static /* synthetic */ void R(com.google.android.gms.internal.measurement.U2 u22, java.lang.String str) {
        str.getClass();
        u22.zzd |= 1;
        u22.zzf = str;
    }

    static /* synthetic */ void S(com.google.android.gms.internal.measurement.U2 u22, java.lang.String str) {
        str.getClass();
        u22.zzd |= 2;
        u22.zzg = str;
    }

    private final void V() {
        com.google.android.gms.internal.measurement.InterfaceC1316f5 interfaceC1316f5 = this.zze;
        if (interfaceC1316f5.a()) {
            return;
        }
        this.zze = com.google.android.gms.internal.measurement.Z4.u(interfaceC1316f5);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.measurement.W2.class, "zzf", "zzg", "zzh", com.google.android.gms.internal.measurement.T2.f17537a});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.U2();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.S2(abstractC1403p3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zze.size();
    }

    public final com.google.android.gms.internal.measurement.W2 J(int i9) {
        return (com.google.android.gms.internal.measurement.W2) this.zze.get(i9);
    }

    public final java.lang.String K() {
        return this.zzf;
    }

    public final java.lang.String L() {
        return this.zzg;
    }

    public final java.util.List M() {
        return this.zze;
    }

    public final boolean T() {
        return (this.zzd & 1) != 0;
    }

    public final boolean U() {
        return (this.zzd & 2) != 0;
    }
}
