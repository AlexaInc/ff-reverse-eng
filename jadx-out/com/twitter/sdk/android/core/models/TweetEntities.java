package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class TweetEntities {
    static final com.twitter.sdk.android.core.models.TweetEntities EMPTY = new com.twitter.sdk.android.core.models.TweetEntities(null, null, null, null, null);

    @com.google.gson.annotations.SerializedName("hashtags")
    public final java.util.List<com.twitter.sdk.android.core.models.HashtagEntity> hashtags;

    @com.google.gson.annotations.SerializedName("media")
    public final java.util.List<com.twitter.sdk.android.core.models.MediaEntity> media;

    @com.google.gson.annotations.SerializedName("symbols")
    public final java.util.List<com.twitter.sdk.android.core.models.SymbolEntity> symbols;

    @com.google.gson.annotations.SerializedName("urls")
    public final java.util.List<com.twitter.sdk.android.core.models.UrlEntity> urls;

    @com.google.gson.annotations.SerializedName("user_mentions")
    public final java.util.List<com.twitter.sdk.android.core.models.MentionEntity> userMentions;

    private TweetEntities() {
        this(null, null, null, null, null);
    }

    public TweetEntities(java.util.List<com.twitter.sdk.android.core.models.UrlEntity> list, java.util.List<com.twitter.sdk.android.core.models.MentionEntity> list2, java.util.List<com.twitter.sdk.android.core.models.MediaEntity> list3, java.util.List<com.twitter.sdk.android.core.models.HashtagEntity> list4, java.util.List<com.twitter.sdk.android.core.models.SymbolEntity> list5) {
        this.urls = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
        this.userMentions = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list2);
        this.media = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list3);
        this.hashtags = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list4);
        this.symbols = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list5);
    }
}
