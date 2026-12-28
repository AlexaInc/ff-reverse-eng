package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X6 implements W6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14552a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        f14552a = a5.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        a5.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.W6
    public final boolean zza() {
        return ((Boolean) f14552a.b()).booleanValue();
    }
}
