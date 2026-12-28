package com.google.android.gms.common;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M {

    /* renamed from: a, reason: collision with root package name */
    private String f12668a = null;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f12669b = null;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f12670c = null;

    /* synthetic */ M(byte[] bArr) {
    }

    final M a(String str) {
        this.f12668a = str;
        return this;
    }

    final M b(boolean z5) {
        this.f12669b = Boolean.valueOf(z5);
        return this;
    }

    final M c(boolean z5) {
        this.f12670c = Boolean.valueOf(z5);
        return this;
    }

    final N d() {
        Boolean bool = this.f12669b;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.f12670c != null) {
            return new N(this.f12668a, bool.booleanValue(), false, false, this.f12670c.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
