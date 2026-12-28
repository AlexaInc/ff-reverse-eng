package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w7 implements v7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14921a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14922b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC1000k4 f14923c;

    /* renamed from: d, reason: collision with root package name */
    public static final AbstractC1000k4 f14924d;

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC1000k4 f14925e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC1000k4 f14926f;

    /* renamed from: g, reason: collision with root package name */
    public static final AbstractC1000k4 f14927g;

    /* renamed from: h, reason: collision with root package name */
    public static final AbstractC1000k4 f14928h;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        f14921a = a5.f("measurement.sgtm.client.scion_upload_action", true);
        f14922b = a5.f("measurement.sgtm.client.upload_on_backgrounded.dev", false);
        f14923c = a5.f("measurement.sgtm.google_signal.enable", true);
        a5.f("measurement.sgtm.no_proxy.client", true);
        f14924d = a5.f("measurement.sgtm.no_proxy.client2", false);
        f14925e = a5.f("measurement.sgtm.no_proxy.service", false);
        a5.f("measurement.sgtm.preview_mode_enabled", true);
        a5.f("measurement.sgtm.rollout_percentage_fix", true);
        a5.f("measurement.sgtm.service", true);
        f14926f = a5.f("measurement.sgtm.service.batching_on_backgrounded", false);
        f14927g = a5.f("measurement.sgtm.upload_queue", true);
        f14928h = a5.f("measurement.sgtm.upload_on_uninstall", true);
        a5.d("measurement.id.sgtm", 0L);
        a5.d("measurement.id.sgtm_noproxy", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean a() {
        return ((Boolean) f14923c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean b() {
        return ((Boolean) f14925e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean c() {
        return ((Boolean) f14924d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean d() {
        return ((Boolean) f14928h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean e() {
        return ((Boolean) f14927g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean f() {
        return ((Boolean) f14926f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean zza() {
        return ((Boolean) f14921a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v7
    public final boolean zzb() {
        return ((Boolean) f14922b.b()).booleanValue();
    }
}
