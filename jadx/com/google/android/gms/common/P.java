package com.google.android.gms.common;

import android.util.Log;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class P {

    /* renamed from: e, reason: collision with root package name */
    private static final P f12675e = new P(true, 3, 1, null, null, -1);

    /* renamed from: a, reason: collision with root package name */
    final boolean f12676a;

    /* renamed from: b, reason: collision with root package name */
    final String f12677b;

    /* renamed from: c, reason: collision with root package name */
    final Throwable f12678c;

    /* renamed from: d, reason: collision with root package name */
    final int f12679d;

    private P(boolean z5, int i5, int i6, String str, Throwable th, long j5) {
        this.f12676a = z5;
        this.f12679d = i5;
        this.f12677b = str;
        this.f12678c = th;
    }

    static P b() {
        return f12675e;
    }

    static P c(String str) {
        return new P(false, 1, 5, str, null, -1L);
    }

    static P d(String str, Throwable th) {
        return new P(false, 1, 5, str, th, -1L);
    }

    public static P f(int i5, long j5) {
        return new P(true, i5, 1, null, null, j5);
    }

    static P g(int i5, int i6, String str, Throwable th) {
        return new P(false, i5, i6, str, th, -1L);
    }

    String a() {
        return this.f12677b;
    }

    final void e() {
        if (this.f12676a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th = this.f12678c;
        if (th != null) {
            Log.d("GoogleCertificatesRslt", a(), th);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }

    /* synthetic */ P(boolean z5, int i5, int i6, String str, Throwable th, long j5, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
