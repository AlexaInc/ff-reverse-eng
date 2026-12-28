package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C1836a extends com.google.firebase.crashlytics.internal.common.A {

    /* renamed from: a, reason: collision with root package name */
    private final x5.F f22051a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22052b;

    /* renamed from: c, reason: collision with root package name */
    private final java.io.File f22053c;

    C1836a(x5.F f9, java.lang.String str, java.io.File file) {
        if (f9 == null) {
            throw new java.lang.NullPointerException("Null report");
        }
        this.f22051a = f9;
        if (str == null) {
            throw new java.lang.NullPointerException("Null sessionId");
        }
        this.f22052b = str;
        if (file == null) {
            throw new java.lang.NullPointerException("Null reportFile");
        }
        this.f22053c = file;
    }

    @Override // com.google.firebase.crashlytics.internal.common.A
    public x5.F b() {
        return this.f22051a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.A
    public java.io.File c() {
        return this.f22053c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.A
    public java.lang.String d() {
        return this.f22052b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.firebase.crashlytics.internal.common.A) {
            com.google.firebase.crashlytics.internal.common.A a9 = (com.google.firebase.crashlytics.internal.common.A) obj;
            if (this.f22051a.equals(a9.b()) && this.f22052b.equals(a9.d()) && this.f22053c.equals(a9.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f22051a.hashCode() ^ 1000003) * 1000003) ^ this.f22052b.hashCode()) * 1000003) ^ this.f22053c.hashCode();
    }

    public java.lang.String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f22051a + ", sessionId=" + this.f22052b + ", reportFile=" + this.f22053c + "}";
    }
}
