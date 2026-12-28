package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1069s6 implements InterfaceC1061r6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14883a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14884b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC1000k4 f14885c;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        a5.f("measurement.set_default_event_parameters_with_backfill.service", true);
        a5.d("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0L);
        f14883a = a5.f("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f14884b = a5.f("measurement.set_default_event_parameters.fix_deferred_analytics_collection", true);
        f14885c = a5.f("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        a5.f("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1061r6
    public final boolean a() {
        return ((Boolean) f14885c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1061r6
    public final boolean zza() {
        return ((Boolean) f14883a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1061r6
    public final boolean zzb() {
        return ((Boolean) f14884b.b()).booleanValue();
    }
}
