package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class L6 implements com.google.android.gms.internal.measurement.K6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17404a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.d("measurement.id.upload_controller_wait_initialization", 0L);
        f17404a = a9.f("measurement.upload_controller.wait_initialization", false);
    }

    @Override // com.google.android.gms.internal.measurement.K6
    public final boolean zza() {
        return ((java.lang.Boolean) f17404a.b()).booleanValue();
    }
}
