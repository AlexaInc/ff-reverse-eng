package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d7, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1300d7 implements com.google.android.gms.internal.measurement.InterfaceC1291c7 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17690a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17691b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17692c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17693d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17694e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17695f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17696g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17697h;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.rb.attribution.ad_campaign_info", true);
        a9.f("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f17690a = a9.f("measurement.rb.attribution.client2", true);
        a9.f("measurement.rb.attribution.dma_fix", true);
        f17691b = a9.f("measurement.rb.attribution.followup1.service", false);
        a9.f("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f17692c = a9.f("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        a9.f("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f17693d = a9.f("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f17694e = a9.f("measurement.rb.attribution.retry_disposition", false);
        f17695f = a9.f("measurement.rb.attribution.service", true);
        f17696g = a9.f("measurement.rb.attribution.enable_trigger_redaction", true);
        f17697h = a9.f("measurement.rb.attribution.uuid_generation", true);
        a9.d("measurement.id.rb.attribution.retry_disposition", 0L);
        a9.f("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean a() {
        return ((java.lang.Boolean) f17691b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean b() {
        return ((java.lang.Boolean) f17693d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean c() {
        return ((java.lang.Boolean) f17692c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean d() {
        return ((java.lang.Boolean) f17696g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean e() {
        return ((java.lang.Boolean) f17695f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean f() {
        return ((java.lang.Boolean) f17694e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean g() {
        return ((java.lang.Boolean) f17697h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1291c7
    public final boolean zzb() {
        return ((java.lang.Boolean) f17690a.b()).booleanValue();
    }
}
