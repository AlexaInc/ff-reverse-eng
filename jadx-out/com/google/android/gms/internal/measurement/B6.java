package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class B6 implements com.google.android.gms.internal.measurement.A6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17322a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17323b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17324c;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f17322a = a9.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        f17323b = a9.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f17324c = a9.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean a() {
        return ((java.lang.Boolean) f17323b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean c() {
        return ((java.lang.Boolean) f17324c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.A6
    public final boolean zzb() {
        return ((java.lang.Boolean) f17322a.b()).booleanValue();
    }
}
