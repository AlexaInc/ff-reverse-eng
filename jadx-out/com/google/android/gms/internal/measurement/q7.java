package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class q7 implements com.google.android.gms.internal.measurement.p7 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17944a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.collection.enable_session_stitching_token.client.dev", true);
        f17944a = a9.f("measurement.session_stitching_token_enabled", false);
        a9.f("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.p7
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.p7
    public final boolean zzb() {
        return ((java.lang.Boolean) f17944a.b()).booleanValue();
    }
}
