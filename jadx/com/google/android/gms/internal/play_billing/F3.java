package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F3 extends F1 implements InterfaceC1139c2 {
    private static final F3 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        F3 f32 = new F3();
        zzb = f32;
        F1.z(F3.class, f32);
    }

    private F3() {
    }

    static /* synthetic */ void C(F3 f32, boolean z5) {
        f32.zzd |= 8;
        f32.zzh = z5;
    }

    static /* synthetic */ void D(F3 f32, int i5) {
        f32.zzd |= 16;
        f32.zzi = i5;
    }

    static /* synthetic */ void E(F3 f32, long j5) {
        f32.zzd |= 4;
        f32.zzg = j5;
    }

    static /* synthetic */ void F(F3 f32, boolean z5) {
        f32.zzd |= 2;
        f32.zzf = true;
    }

    public static D3 G() {
        return (D3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new F3();
        }
        E3 e32 = null;
        if (i6 == 4) {
            return new D3(e32);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
