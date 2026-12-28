package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.b3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1135b3 extends F1 implements InterfaceC1139c2 {
    private static final C1135b3 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        C1135b3 c1135b3 = new C1135b3();
        zzb = c1135b3;
        F1.z(C1135b3.class, c1135b3);
    }

    private C1135b3() {
    }

    static /* synthetic */ void C(C1135b3 c1135b3, int i5) {
        c1135b3.zzd |= 128;
        c1135b3.zzl = i5;
    }

    static /* synthetic */ void D(C1135b3 c1135b3, int i5) {
        c1135b3.zzd |= 256;
        c1135b3.zzm = i5;
    }

    static /* synthetic */ void E(C1135b3 c1135b3, int i5) {
        c1135b3.zzd |= 8;
        c1135b3.zzh = i5;
    }

    static /* synthetic */ void F(C1135b3 c1135b3, long j5) {
        c1135b3.zzd |= 16;
        c1135b3.zzi = j5;
    }

    static /* synthetic */ void G(C1135b3 c1135b3, long j5) {
        c1135b3.zzd |= 32;
        c1135b3.zzj = j5;
    }

    static /* synthetic */ void H(C1135b3 c1135b3, long j5) {
        c1135b3.zzd |= 512;
        c1135b3.zzn = 772604006L;
    }

    static /* synthetic */ void I(C1135b3 c1135b3, String str) {
        str.getClass();
        c1135b3.zzd |= 4;
        c1135b3.zzg = str;
    }

    static /* synthetic */ void J(C1135b3 c1135b3, boolean z5) {
        c1135b3.zzd |= 64;
        c1135b3.zzk = z5;
    }

    static /* synthetic */ void K(C1135b3 c1135b3, String str) {
        str.getClass();
        c1135b3.zzd |= 1;
        c1135b3.zze = str;
    }

    static /* synthetic */ void L(C1135b3 c1135b3, String str) {
        c1135b3.zzd |= 2;
        c1135b3.zzf = str;
    }

    public static Z2 M() {
        return (Z2) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i6 == 3) {
            return new C1135b3();
        }
        AbstractC1130a3 abstractC1130a3 = null;
        if (i6 == 4) {
            return new Z2(abstractC1130a3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
