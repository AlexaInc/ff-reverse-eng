package com.twitter.sdk.android.core.models;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes3.dex */
public class Media {

    @com.google.gson.annotations.SerializedName("expires_after_secs")
    public final long expiresAfterSecs;

    @com.google.gson.annotations.SerializedName("image")
    public final com.twitter.sdk.android.core.models.Image image;

    @com.google.gson.annotations.SerializedName("media_id")
    public final long mediaId;

    @com.google.gson.annotations.SerializedName("media_id_string")
    public final java.lang.String mediaIdString;

    @com.google.gson.annotations.SerializedName("processing_info")
    public final com.twitter.sdk.android.core.models.TweetProcessingInfo processingInfo;

    @com.google.gson.annotations.SerializedName("size")
    public final long size;

    @com.google.gson.annotations.SerializedName(org.webrtc.MediaStreamTrack.VIDEO_TRACK_KIND)
    public final com.twitter.sdk.android.core.models.TweetVideo video;

    public Media(long j9, java.lang.String str, long j10, long j11, com.twitter.sdk.android.core.models.TweetProcessingInfo tweetProcessingInfo, com.twitter.sdk.android.core.models.Image image, com.twitter.sdk.android.core.models.TweetVideo tweetVideo) {
        this.mediaId = j9;
        this.mediaIdString = str;
        this.size = j10;
        this.expiresAfterSecs = j11;
        this.processingInfo = tweetProcessingInfo;
        this.image = image;
        this.video = tweetVideo;
    }
}
