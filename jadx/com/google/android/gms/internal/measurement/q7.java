package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class q7 implements p7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14861a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.collection.enable_session_stitching_token.client.dev", true);
        f14861a = a5.f("measurement.session_stitching_token_enabled", false);
        a5.f("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.p7
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.p7
    public final boolean zzb() {
        return ((Boolean) f14861a.b()).booleanValue();
    }
}
