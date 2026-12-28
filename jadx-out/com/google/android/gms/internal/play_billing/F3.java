package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class F3 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.F3 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        com.google.android.gms.internal.play_billing.F3 f32 = new com.google.android.gms.internal.play_billing.F3();
        zzb = f32;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.F3.class, f32);
    }

    private F3() {
    }

    static /* synthetic */ void C(com.google.android.gms.internal.play_billing.F3 f32, boolean z9) {
        f32.zzd |= 8;
        f32.zzh = z9;
    }

    static /* synthetic */ void D(com.google.android.gms.internal.play_billing.F3 f32, int i9) {
        f32.zzd |= 16;
        f32.zzi = i9;
    }

    static /* synthetic */ void E(com.google.android.gms.internal.play_billing.F3 f32, long j9) {
        f32.zzd |= 4;
        f32.zzg = j9;
    }

    static /* synthetic */ void F(com.google.android.gms.internal.play_billing.F3 f32, boolean z9) {
        f32.zzd |= 2;
        f32.zzf = true;
    }

    public static com.google.android.gms.internal.play_billing.D3 G() {
        return (com.google.android.gms.internal.play_billing.D3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.F3();
        }
        com.google.android.gms.internal.play_billing.E3 e32 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.D3(e32);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
