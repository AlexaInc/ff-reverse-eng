package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    @com.google.gson.annotations.SerializedName("created_at")
    protected final long createdAt;

    public a() {
        this(java.lang.System.currentTimeMillis());
    }

    protected a(long j9) {
        this.createdAt = j9;
    }
}
