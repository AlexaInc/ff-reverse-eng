package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d7, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0940d7 implements InterfaceC0931c7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14607a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14608b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC1000k4 f14609c;

    /* renamed from: d, reason: collision with root package name */
    public static final AbstractC1000k4 f14610d;

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC1000k4 f14611e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC1000k4 f14612f;

    /* renamed from: g, reason: collision with root package name */
    public static final AbstractC1000k4 f14613g;

    /* renamed from: h, reason: collision with root package name */
    public static final AbstractC1000k4 f14614h;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.rb.attribution.ad_campaign_info", true);
        a5.f("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f14607a = a5.f("measurement.rb.attribution.client2", true);
        a5.f("measurement.rb.attribution.dma_fix", true);
        f14608b = a5.f("measurement.rb.attribution.followup1.service", false);
        a5.f("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f14609c = a5.f("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        a5.f("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f14610d = a5.f("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f14611e = a5.f("measurement.rb.attribution.retry_disposition", false);
        f14612f = a5.f("measurement.rb.attribution.service", true);
        f14613g = a5.f("measurement.rb.attribution.enable_trigger_redaction", true);
        f14614h = a5.f("measurement.rb.attribution.uuid_generation", true);
        a5.d("measurement.id.rb.attribution.retry_disposition", 0L);
        a5.f("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean a() {
        return ((Boolean) f14608b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean b() {
        return ((Boolean) f14610d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean c() {
        return ((Boolean) f14609c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean d() {
        return ((Boolean) f14613g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean e() {
        return ((Boolean) f14612f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean f() {
        return ((Boolean) f14611e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean g() {
        return ((Boolean) f14614h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0931c7
    public final boolean zzb() {
        return ((Boolean) f14607a.b()).booleanValue();
    }
}
