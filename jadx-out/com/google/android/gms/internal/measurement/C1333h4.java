package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.h4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1333h4 {

    /* renamed from: a, reason: collision with root package name */
    final android.net.Uri f17740a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f17741b;

    /* renamed from: c, reason: collision with root package name */
    final java.lang.String f17742c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f17743d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f17744e;

    private C1333h4(java.lang.String str, android.net.Uri uri, java.lang.String str2, java.lang.String str3, boolean z9, boolean z10, boolean z11, boolean z12, X4.c cVar) {
        this.f17740a = uri;
        this.f17741b = "";
        this.f17742c = "";
        this.f17743d = z9;
        this.f17744e = z11;
    }

    public final com.google.android.gms.internal.measurement.C1333h4 a() {
        return new com.google.android.gms.internal.measurement.C1333h4(null, this.f17740a, this.f17741b, this.f17742c, this.f17743d, false, true, false, null);
    }

    public final com.google.android.gms.internal.measurement.C1333h4 b() {
        java.lang.String str = this.f17741b;
        if (str.isEmpty()) {
            return new com.google.android.gms.internal.measurement.C1333h4(null, this.f17740a, str, this.f17742c, true, false, this.f17744e, false, null);
        }
        throw new java.lang.IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final com.google.android.gms.internal.measurement.AbstractC1360k4 c(java.lang.String str, double d9) {
        java.lang.Double valueOf = java.lang.Double.valueOf(-3.0d);
        int i9 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17784j;
        return new com.google.android.gms.internal.measurement.C1315f4(this, "measurement.test.double_flag", valueOf, true);
    }

    public final com.google.android.gms.internal.measurement.AbstractC1360k4 d(java.lang.String str, long j9) {
        java.lang.Long valueOf = java.lang.Long.valueOf(j9);
        int i9 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17784j;
        return new com.google.android.gms.internal.measurement.C1297d4(this, str, valueOf, true);
    }

    public final com.google.android.gms.internal.measurement.AbstractC1360k4 e(java.lang.String str, java.lang.String str2) {
        int i9 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17784j;
        return new com.google.android.gms.internal.measurement.C1324g4(this, str, str2, true);
    }

    public final com.google.android.gms.internal.measurement.AbstractC1360k4 f(java.lang.String str, boolean z9) {
        java.lang.Boolean valueOf = java.lang.Boolean.valueOf(z9);
        int i9 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17784j;
        return new com.google.android.gms.internal.measurement.C1306e4(this, str, valueOf, true);
    }

    public C1333h4(android.net.Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
