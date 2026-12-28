package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Search {

    @com.google.gson.annotations.SerializedName("search_metadata")
    public final com.twitter.sdk.android.core.models.SearchMetadata searchMetadata;

    @com.google.gson.annotations.SerializedName("statuses")
    public final java.util.List<com.twitter.sdk.android.core.models.Tweet> tweets;

    private Search() {
        this(null, null);
    }

    public Search(java.util.List<com.twitter.sdk.android.core.models.Tweet> list, com.twitter.sdk.android.core.models.SearchMetadata searchMetadata) {
        this.tweets = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
        this.searchMetadata = searchMetadata;
    }
}
