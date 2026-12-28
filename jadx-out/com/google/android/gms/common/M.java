package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
final class M {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f15751a = null;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Boolean f15752b = null;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Boolean f15753c = null;

    /* synthetic */ M(byte[] bArr) {
    }

    final com.google.android.gms.common.M a(java.lang.String str) {
        this.f15751a = str;
        return this;
    }

    final com.google.android.gms.common.M b(boolean z9) {
        this.f15752b = java.lang.Boolean.valueOf(z9);
        return this;
    }

    final com.google.android.gms.common.M c(boolean z9) {
        this.f15753c = java.lang.Boolean.valueOf(z9);
        return this;
    }

    final com.google.android.gms.common.N d() {
        java.lang.Boolean bool = this.f15752b;
        if (bool == null) {
            throw new java.lang.IllegalStateException("allowTestKeys must be set");
        }
        if (this.f15753c != null) {
            return new com.google.android.gms.common.N(this.f15751a, bool.booleanValue(), false, false, this.f15753c.booleanValue(), false, null);
        }
        throw new java.lang.IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
