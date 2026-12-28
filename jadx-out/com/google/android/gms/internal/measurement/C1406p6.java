package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1406p6 implements com.google.android.gms.internal.measurement.InterfaceC1398o6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17931a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.client.3p_consent_state_v1", true);
        a9.f("measurement.service.consent_state_v1_W36", true);
        f17931a = a9.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1398o6
    public final long zza() {
        return ((java.lang.Long) f17931a.b()).longValue();
    }
}
