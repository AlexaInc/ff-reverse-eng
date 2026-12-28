package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.a7, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1273a7 implements com.google.android.gms.internal.measurement.Z6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17660a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17661b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17662c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17663d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17664e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17665f;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        f17660a = a9.f("measurement.test.boolean_flag", false);
        f17661b = a9.d("measurement.test.cached_long_flag", -1L);
        f17662c = a9.c("measurement.test.double_flag", -3.0d);
        f17663d = a9.d("measurement.test.int_flag", -2L);
        f17664e = a9.d("measurement.test.long_flag", -1L);
        f17665f = a9.e("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final long a() {
        return ((java.lang.Long) f17663d.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final java.lang.String b() {
        return (java.lang.String) f17665f.b();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final long c() {
        return ((java.lang.Long) f17664e.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final boolean f() {
        return ((java.lang.Boolean) f17660a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final double zza() {
        return ((java.lang.Double) f17662c.b()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final long zzb() {
        return ((java.lang.Long) f17661b.b()).longValue();
    }
}
