package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.b3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1495b3 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.C1495b3 zzb;
    private int zzd;
    private java.lang.String zze = "";
    private java.lang.String zzf = "";
    private java.lang.String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        com.google.android.gms.internal.play_billing.C1495b3 c1495b3 = new com.google.android.gms.internal.play_billing.C1495b3();
        zzb = c1495b3;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.C1495b3.class, c1495b3);
    }

    private C1495b3() {
    }

    static /* synthetic */ void C(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, int i9) {
        c1495b3.zzd |= 128;
        c1495b3.zzl = i9;
    }

    static /* synthetic */ void D(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, int i9) {
        c1495b3.zzd |= 256;
        c1495b3.zzm = i9;
    }

    static /* synthetic */ void E(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, int i9) {
        c1495b3.zzd |= 8;
        c1495b3.zzh = i9;
    }

    static /* synthetic */ void F(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, long j9) {
        c1495b3.zzd |= 16;
        c1495b3.zzi = j9;
    }

    static /* synthetic */ void G(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, long j9) {
        c1495b3.zzd |= 32;
        c1495b3.zzj = j9;
    }

    static /* synthetic */ void H(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, long j9) {
        c1495b3.zzd |= 512;
        c1495b3.zzn = 772604006L;
    }

    static /* synthetic */ void I(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, java.lang.String str) {
        str.getClass();
        c1495b3.zzd |= 4;
        c1495b3.zzg = str;
    }

    static /* synthetic */ void J(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, boolean z9) {
        c1495b3.zzd |= 64;
        c1495b3.zzk = z9;
    }

    static /* synthetic */ void K(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, java.lang.String str) {
        str.getClass();
        c1495b3.zzd |= 1;
        c1495b3.zze = str;
    }

    static /* synthetic */ void L(com.google.android.gms.internal.play_billing.C1495b3 c1495b3, java.lang.String str) {
        c1495b3.zzd |= 2;
        c1495b3.zzf = str;
    }

    public static com.google.android.gms.internal.play_billing.Z2 M() {
        return (com.google.android.gms.internal.play_billing.Z2) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new java.lang.Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.C1495b3();
        }
        com.google.android.gms.internal.play_billing.AbstractC1490a3 abstractC1490a3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.Z2(abstractC1490a3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
