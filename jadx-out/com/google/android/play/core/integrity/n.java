package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
final class n extends com.google.android.play.core.integrity.IntegrityTokenRequest.Builder {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f21287a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Long f21288b;

    n() {
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final com.google.android.play.core.integrity.IntegrityTokenRequest build() {
        java.lang.String str = this.f21287a;
        if (str == null) {
            throw new java.lang.IllegalStateException("Missing required properties: nonce");
        }
        com.google.android.play.core.integrity.o oVar = null;
        return new com.google.android.play.core.integrity.p(str, this.f21288b, oVar, oVar);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final com.google.android.play.core.integrity.IntegrityTokenRequest.Builder setCloudProjectNumber(long j9) {
        this.f21288b = java.lang.Long.valueOf(j9);
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final com.google.android.play.core.integrity.IntegrityTokenRequest.Builder setNonce(java.lang.String str) {
        if (str == null) {
            throw new java.lang.NullPointerException("Null nonce");
        }
        this.f21287a = str;
        return this;
    }
}
