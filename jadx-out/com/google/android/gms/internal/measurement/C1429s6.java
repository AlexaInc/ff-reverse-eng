package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1429s6 implements com.google.android.gms.internal.measurement.InterfaceC1421r6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17966a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17967b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17968c;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        a9.f("measurement.set_default_event_parameters_with_backfill.service", true);
        a9.d("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0L);
        f17966a = a9.f("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f17967b = a9.f("measurement.set_default_event_parameters.fix_deferred_analytics_collection", true);
        f17968c = a9.f("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        a9.f("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1421r6
    public final boolean a() {
        return ((java.lang.Boolean) f17968c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1421r6
    public final boolean zza() {
        return ((java.lang.Boolean) f17966a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1421r6
    public final boolean zzb() {
        return ((java.lang.Boolean) f17967b.b()).booleanValue();
    }
}
