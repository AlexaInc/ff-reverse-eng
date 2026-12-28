package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class t7 implements com.google.android.gms.internal.measurement.s7 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17982a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.client.sessions.background_sessions_enabled", true);
        f17982a = a9.f("measurement.client.sessions.enable_fix_background_engagement", false);
        a9.f("measurement.client.sessions.immediate_start_enabled_foreground", true);
        a9.f("measurement.client.sessions.enable_pause_engagement_in_background", true);
        a9.f("measurement.client.sessions.session_id_enabled", true);
        a9.d("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.s7
    public final boolean zza() {
        return ((java.lang.Boolean) f17982a.b()).booleanValue();
    }
}
