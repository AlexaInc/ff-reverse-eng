package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class z7 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14950a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        f14950a = a5.f("measurement.tcf.consent_fix", false);
        a5.f("measurement.tcf.client", true);
        a5.d("measurement.id.tcf", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.y7
    public final boolean zza() {
        return ((Boolean) f14950a.b()).booleanValue();
    }
}
