package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* renamed from: com.google.android.gms.internal.measurement.h4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0973h4 {

    /* renamed from: a, reason: collision with root package name */
    final Uri f14657a;

    /* renamed from: b, reason: collision with root package name */
    final String f14658b;

    /* renamed from: c, reason: collision with root package name */
    final String f14659c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f14660d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f14661e;

    private C0973h4(String str, Uri uri, String str2, String str3, boolean z5, boolean z6, boolean z7, boolean z8, X4.c cVar) {
        this.f14657a = uri;
        this.f14658b = "";
        this.f14659c = "";
        this.f14660d = z5;
        this.f14661e = z7;
    }

    public final C0973h4 a() {
        return new C0973h4(null, this.f14657a, this.f14658b, this.f14659c, this.f14660d, false, true, false, null);
    }

    public final C0973h4 b() {
        String str = this.f14658b;
        if (str.isEmpty()) {
            return new C0973h4(null, this.f14657a, str, this.f14659c, true, false, this.f14661e, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final AbstractC1000k4 c(String str, double d5) {
        Double valueOf = Double.valueOf(-3.0d);
        int i5 = AbstractC1000k4.f14701j;
        return new C0955f4(this, "measurement.test.double_flag", valueOf, true);
    }

    public final AbstractC1000k4 d(String str, long j5) {
        Long valueOf = Long.valueOf(j5);
        int i5 = AbstractC1000k4.f14701j;
        return new C0937d4(this, str, valueOf, true);
    }

    public final AbstractC1000k4 e(String str, String str2) {
        int i5 = AbstractC1000k4.f14701j;
        return new C0964g4(this, str, str2, true);
    }

    public final AbstractC1000k4 f(String str, boolean z5) {
        Boolean valueOf = Boolean.valueOf(z5);
        int i5 = AbstractC1000k4.f14701j;
        return new C0946e4(this, str, valueOf, true);
    }

    public C0973h4(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
