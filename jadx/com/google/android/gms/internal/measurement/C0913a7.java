package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.a7, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0913a7 implements Z6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14577a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14578b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC1000k4 f14579c;

    /* renamed from: d, reason: collision with root package name */
    public static final AbstractC1000k4 f14580d;

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC1000k4 f14581e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC1000k4 f14582f;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        f14577a = a5.f("measurement.test.boolean_flag", false);
        f14578b = a5.d("measurement.test.cached_long_flag", -1L);
        f14579c = a5.c("measurement.test.double_flag", -3.0d);
        f14580d = a5.d("measurement.test.int_flag", -2L);
        f14581e = a5.d("measurement.test.long_flag", -1L);
        f14582f = a5.e("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final long a() {
        return ((Long) f14580d.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final String b() {
        return (String) f14582f.b();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final long c() {
        return ((Long) f14581e.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final boolean f() {
        return ((Boolean) f14577a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final double zza() {
        return ((Double) f14579c.b()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.Z6
    public final long zzb() {
        return ((Long) f14578b.b()).longValue();
    }
}
