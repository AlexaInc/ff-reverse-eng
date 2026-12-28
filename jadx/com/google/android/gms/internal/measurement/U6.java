package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class U6 implements T6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14514a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.gmscore_feature_tracking", true);
        f14514a = a5.f("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.T6
    public final boolean zza() {
        return ((Boolean) f14514a.b()).booleanValue();
    }
}
