package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MediaEntity extends com.twitter.sdk.android.core.models.UrlEntity {

    @com.google.gson.annotations.SerializedName("ext_alt_text")
    public final java.lang.String altText;

    @com.google.gson.annotations.SerializedName("id")
    public final long id;

    @com.google.gson.annotations.SerializedName("id_str")
    public final java.lang.String idStr;

    @com.google.gson.annotations.SerializedName("media_url")
    public final java.lang.String mediaUrl;

    @com.google.gson.annotations.SerializedName("media_url_https")
    public final java.lang.String mediaUrlHttps;

    @com.google.gson.annotations.SerializedName("sizes")
    public final com.twitter.sdk.android.core.models.MediaEntity.Sizes sizes;

    @com.google.gson.annotations.SerializedName("source_status_id")
    public final long sourceStatusId;

    @com.google.gson.annotations.SerializedName("source_status_id_str")
    public final java.lang.String sourceStatusIdStr;

    @com.google.gson.annotations.SerializedName("type")
    public final java.lang.String type;

    @com.google.gson.annotations.SerializedName("video_info")
    public final com.twitter.sdk.android.core.models.VideoInfo videoInfo;

    public static class Size implements java.io.Serializable {

        /* renamed from: h, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("h")
        public final int f22806h;

        @com.google.gson.annotations.SerializedName("resize")
        public final java.lang.String resize;

        /* renamed from: w, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("w")
        public final int f22807w;

        public Size(int i9, int i10, java.lang.String str) {
            this.f22807w = i9;
            this.f22806h = i10;
            this.resize = str;
        }
    }

    public static class Sizes implements java.io.Serializable {

        @com.google.gson.annotations.SerializedName("large")
        public final com.twitter.sdk.android.core.models.MediaEntity.Size large;

        @com.google.gson.annotations.SerializedName("medium")
        public final com.twitter.sdk.android.core.models.MediaEntity.Size medium;

        @com.google.gson.annotations.SerializedName("small")
        public final com.twitter.sdk.android.core.models.MediaEntity.Size small;

        @com.google.gson.annotations.SerializedName("thumb")
        public final com.twitter.sdk.android.core.models.MediaEntity.Size thumb;

        public Sizes(com.twitter.sdk.android.core.models.MediaEntity.Size size, com.twitter.sdk.android.core.models.MediaEntity.Size size2, com.twitter.sdk.android.core.models.MediaEntity.Size size3, com.twitter.sdk.android.core.models.MediaEntity.Size size4) {
            this.thumb = size;
            this.small = size2;
            this.medium = size3;
            this.large = size4;
        }
    }

    public MediaEntity(java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, int i10, long j9, java.lang.String str4, java.lang.String str5, java.lang.String str6, com.twitter.sdk.android.core.models.MediaEntity.Sizes sizes, long j10, java.lang.String str7, java.lang.String str8, com.twitter.sdk.android.core.models.VideoInfo videoInfo, java.lang.String str9) {
        super(str, str2, str3, i9, i10);
        this.id = j9;
        this.idStr = str4;
        this.mediaUrl = str5;
        this.mediaUrlHttps = str6;
        this.sizes = sizes;
        this.sourceStatusId = j10;
        this.sourceStatusIdStr = str7;
        this.type = str8;
        this.videoInfo = videoInfo;
        this.altText = str9;
    }
}
