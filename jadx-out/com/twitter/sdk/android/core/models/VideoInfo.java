package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class VideoInfo implements java.io.Serializable {

    @com.google.gson.annotations.SerializedName("aspect_ratio")
    public final java.util.List<java.lang.Integer> aspectRatio;

    @com.google.gson.annotations.SerializedName("duration_millis")
    public final long durationMillis;

    @com.google.gson.annotations.SerializedName("variants")
    public final java.util.List<com.twitter.sdk.android.core.models.VideoInfo.Variant> variants;

    public static class Variant implements java.io.Serializable {

        @com.google.gson.annotations.SerializedName("bitrate")
        public final long bitrate;

        @com.google.gson.annotations.SerializedName("content_type")
        public final java.lang.String contentType;

        @com.google.gson.annotations.SerializedName("url")
        public final java.lang.String url;

        public Variant(long j9, java.lang.String str, java.lang.String str2) {
            this.bitrate = j9;
            this.contentType = str;
            this.url = str2;
        }
    }

    private VideoInfo() {
        this(null, 0L, null);
    }

    public VideoInfo(java.util.List<java.lang.Integer> list, long j9, java.util.List<com.twitter.sdk.android.core.models.VideoInfo.Variant> list2) {
        this.aspectRatio = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
        this.durationMillis = j9;
        this.variants = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list2);
    }
}
