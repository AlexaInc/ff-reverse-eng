package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t7 implements s7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14899a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.client.sessions.background_sessions_enabled", true);
        f14899a = a5.f("measurement.client.sessions.enable_fix_background_engagement", false);
        a5.f("measurement.client.sessions.immediate_start_enabled_foreground", true);
        a5.f("measurement.client.sessions.enable_pause_engagement_in_background", true);
        a5.f("measurement.client.sessions.session_id_enabled", true);
        a5.d("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.s7
    public final boolean zza() {
        return ((Boolean) f14899a.b()).booleanValue();
    }
}
