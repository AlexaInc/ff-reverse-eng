package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class IntegrityTokenRequest {

    public static abstract class Builder {
        public abstract com.google.android.play.core.integrity.IntegrityTokenRequest build();

        public abstract com.google.android.play.core.integrity.IntegrityTokenRequest.Builder setCloudProjectNumber(long j9);

        public abstract com.google.android.play.core.integrity.IntegrityTokenRequest.Builder setNonce(java.lang.String str);
    }

    public static com.google.android.play.core.integrity.IntegrityTokenRequest.Builder builder() {
        return new com.google.android.play.core.integrity.n();
    }

    public abstract java.lang.Long a();

    public abstract java.lang.String b();
}
