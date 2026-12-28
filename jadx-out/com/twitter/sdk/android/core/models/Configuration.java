package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Configuration {

    @com.google.gson.annotations.SerializedName("dm_text_character_limit")
    public final int dmTextCharacterLimit;

    @com.google.gson.annotations.SerializedName("non_username_paths")
    public final java.util.List<java.lang.String> nonUsernamePaths;

    @com.google.gson.annotations.SerializedName("photo_size_limit")
    public final long photoSizeLimit;

    @com.google.gson.annotations.SerializedName("photo_sizes")
    public final com.twitter.sdk.android.core.models.MediaEntity.Sizes photoSizes;

    @com.google.gson.annotations.SerializedName("short_url_length_https")
    public final int shortUrlLengthHttps;

    private Configuration() {
        this(0, null, 0L, null, 0);
    }

    public Configuration(int i9, java.util.List<java.lang.String> list, long j9, com.twitter.sdk.android.core.models.MediaEntity.Sizes sizes, int i10) {
        this.dmTextCharacterLimit = i9;
        this.nonUsernamePaths = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
        this.photoSizeLimit = j9;
        this.photoSizes = sizes;
        this.shortUrlLengthHttps = i10;
    }
}
