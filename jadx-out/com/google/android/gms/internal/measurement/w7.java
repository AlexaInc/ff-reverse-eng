package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w7 implements com.google.android.gms.internal.measurement.v7 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18004a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18005b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18006c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18007d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18008e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18009f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18010g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18011h;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        f18004a = a9.f("measurement.sgtm.client.scion_upload_action", true);
        f18005b = a9.f("measurement.sgtm.client.upload_on_backgrounded.dev", false);
        f18006c = a9.f("measurement.sgtm.google_signal.enable", true);
        a9.f("measurement.sgtm.no_proxy.client", true);
        f18007d = a9.f("measurement.sgtm.no_proxy.client2", false);
        f18008e = a9.f("measurement.sgtm.no_proxy.service", false);
        a9.f("measurement.sgtm.preview_mode_enabled", true);
        a9.f("measurement.sgtm.rollout_percentage_fix", true);
        a9.f("measurement.sgtm.service", true);
        f18009f = a9.f("measurement.sgtm.service.batching_on_backgrounded", false);
        f18010g = a9.f("measurement.sgtm.upload_queue", true);
        f18011h = a9.f("measurement.sgtm.upload_on_uninstall", true);
        a9.d("measurement.id.sgtm", 0L);
        a9.d("measurement.id.sgtm_noproxy", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean a() {
        return ((java.lang.Boolean) f18006c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean b() {
        return ((java.lang.Boolean) f18008e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean c() {
        return ((java.lang.Boolean) f18007d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean d() {
        return ((java.lang.Boolean) f18011h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean e() {
        return ((java.lang.Boolean) f18010g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean f() {
        return ((java.lang.Boolean) f18009f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean zza() {
        return ((java.lang.Boolean) f18004a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean zzb() {
        return ((java.lang.Boolean) f18005b.b()).booleanValue();
    }
}
