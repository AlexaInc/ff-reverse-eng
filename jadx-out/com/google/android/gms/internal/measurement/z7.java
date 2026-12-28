package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class z7 implements com.google.android.gms.internal.measurement.y7 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18033a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        f18033a = a9.f("measurement.tcf.consent_fix", false);
        a9.f("measurement.tcf.client", true);
        a9.d("measurement.id.tcf", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.y7
    public final boolean zza() {
        return ((java.lang.Boolean) f18033a.b()).booleanValue();
    }
}
