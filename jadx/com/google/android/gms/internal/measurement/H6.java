package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class H6 implements G6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14288a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.d("measurement.id.prune_ees_config", 0L);
        f14288a = a5.f("measurement.fix_high_memory.prune_ees_config", false);
    }

    @Override // com.google.android.gms.internal.measurement.G6
    public final boolean zza() {
        return ((Boolean) f14288a.b()).booleanValue();
    }
}
