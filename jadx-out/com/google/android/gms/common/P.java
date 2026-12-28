package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class P {

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.common.P f15758e = new com.google.android.gms.common.P(true, 3, 1, null, null, -1);

    /* renamed from: a, reason: collision with root package name */
    final boolean f15759a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f15760b;

    /* renamed from: c, reason: collision with root package name */
    final java.lang.Throwable f15761c;

    /* renamed from: d, reason: collision with root package name */
    final int f15762d;

    private P(boolean z9, int i9, int i10, java.lang.String str, java.lang.Throwable th, long j9) {
        this.f15759a = z9;
        this.f15762d = i9;
        this.f15760b = str;
        this.f15761c = th;
    }

    static com.google.android.gms.common.P b() {
        return f15758e;
    }

    static com.google.android.gms.common.P c(java.lang.String str) {
        return new com.google.android.gms.common.P(false, 1, 5, str, null, -1L);
    }

    static com.google.android.gms.common.P d(java.lang.String str, java.lang.Throwable th) {
        return new com.google.android.gms.common.P(false, 1, 5, str, th, -1L);
    }

    public static com.google.android.gms.common.P f(int i9, long j9) {
        return new com.google.android.gms.common.P(true, i9, 1, null, null, j9);
    }

    static com.google.android.gms.common.P g(int i9, int i10, java.lang.String str, java.lang.Throwable th) {
        return new com.google.android.gms.common.P(false, i9, i10, str, th, -1L);
    }

    java.lang.String a() {
        return this.f15760b;
    }

    final void e() {
        if (this.f15759a || !android.util.Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        java.lang.Throwable th = this.f15761c;
        if (th != null) {
            android.util.Log.d("GoogleCertificatesRslt", a(), th);
        } else {
            android.util.Log.d("GoogleCertificatesRslt", a());
        }
    }

    /* synthetic */ P(boolean z9, int i9, int i10, java.lang.String str, java.lang.Throwable th, long j9, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
