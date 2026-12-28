package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class L6 implements K6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14321a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.d("measurement.id.upload_controller_wait_initialization", 0L);
        f14321a = a5.f("measurement.upload_controller.wait_initialization", false);
    }

    @Override // com.google.android.gms.internal.measurement.K6
    public final boolean zza() {
        return ((Boolean) f14321a.b()).booleanValue();
    }
}
