package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class U6 implements com.google.android.gms.internal.measurement.T6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17597a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.gmscore_feature_tracking", true);
        f17597a = a9.f("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.T6
    public final boolean zza() {
        return ((java.lang.Boolean) f17597a.b()).booleanValue();
    }
}
