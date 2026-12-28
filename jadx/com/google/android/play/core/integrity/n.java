package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class n extends IntegrityTokenRequest.Builder {

    /* renamed from: a, reason: collision with root package name */
    private String f18204a;

    /* renamed from: b, reason: collision with root package name */
    private Long f18205b;

    n() {
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest build() {
        String str = this.f18204a;
        if (str == null) {
            throw new IllegalStateException("Missing required properties: nonce");
        }
        o oVar = null;
        return new p(str, this.f18205b, oVar, oVar);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setCloudProjectNumber(long j5) {
        this.f18205b = Long.valueOf(j5);
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setNonce(String str) {
        if (str == null) {
            throw new NullPointerException("Null nonce");
        }
        this.f18204a = str;
        return this;
    }
}
