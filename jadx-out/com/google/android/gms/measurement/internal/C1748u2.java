package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.u2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1748u2 {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f19696a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f19697b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19698c;

    /* renamed from: d, reason: collision with root package name */
    public final android.os.Bundle f19699d;

    public C1748u2(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, long j9) {
        this.f19696a = str;
        this.f19697b = str2;
        this.f19699d = bundle;
        this.f19698c = j9;
    }

    public static com.google.android.gms.measurement.internal.C1748u2 b(com.google.android.gms.measurement.internal.zzbh zzbhVar) {
        return new com.google.android.gms.measurement.internal.C1748u2(zzbhVar.f19802a, zzbhVar.f19804c, zzbhVar.f19803b.J2(), zzbhVar.f19805d);
    }

    public final com.google.android.gms.measurement.internal.zzbh a() {
        return new com.google.android.gms.measurement.internal.zzbh(this.f19696a, new com.google.android.gms.measurement.internal.zzbf(new android.os.Bundle(this.f19699d)), this.f19697b, this.f19698c);
    }

    public final java.lang.String toString() {
        return "origin=" + this.f19697b + ",name=" + this.f19696a + ",params=" + this.f19699d.toString();
    }
}
