package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class TweetProcessingInfo {

    @com.google.gson.annotations.SerializedName("check_after_secs")
    public final long checkAfterSecs;

    @com.google.gson.annotations.SerializedName("error")
    public final com.twitter.sdk.android.core.models.ApiError error;

    @com.google.gson.annotations.SerializedName("progress_percent")
    public final int progressPercent;

    @com.google.gson.annotations.SerializedName("state")
    public final java.lang.String state;

    public TweetProcessingInfo(java.lang.String str, long j9, int i9, com.twitter.sdk.android.core.models.ApiError apiError) {
        this.state = str;
        this.checkAfterSecs = j9;
        this.progressPercent = i9;
        this.error = apiError;
    }
}
