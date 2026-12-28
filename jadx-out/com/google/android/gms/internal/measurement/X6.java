package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class X6 implements com.google.android.gms.internal.measurement.W6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17635a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        f17635a = a9.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        a9.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.W6
    public final boolean zza() {
        return ((java.lang.Boolean) f17635a.b()).booleanValue();
    }
}
