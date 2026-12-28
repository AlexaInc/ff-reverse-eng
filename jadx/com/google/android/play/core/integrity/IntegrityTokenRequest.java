package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class IntegrityTokenRequest {

    public static abstract class Builder {
        public abstract IntegrityTokenRequest build();

        public abstract Builder setCloudProjectNumber(long j5);

        public abstract Builder setNonce(String str);
    }

    public static Builder builder() {
        return new n();
    }

    public abstract Long a();

    public abstract String b();
}
