package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B6 implements A6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14239a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14240b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC1000k4 f14241c;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f14239a = a5.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        f14240b = a5.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f14241c = a5.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean a() {
        return ((Boolean) f14240b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean c() {
        return ((Boolean) f14241c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean zzb() {
        return ((Boolean) f14239a.b()).booleanValue();
    }
}
