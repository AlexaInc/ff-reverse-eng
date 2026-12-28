package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class SearchMetadata {

    @com.google.gson.annotations.SerializedName("completed_in")
    public final double completedIn;

    @com.google.gson.annotations.SerializedName("count")
    public final long count;

    @com.google.gson.annotations.SerializedName("max_id")
    public final long maxId;

    @com.google.gson.annotations.SerializedName("max_id_str")
    public final java.lang.String maxIdStr;

    @com.google.gson.annotations.SerializedName("next_results")
    public final java.lang.String nextResults;

    @com.google.gson.annotations.SerializedName("query")
    public final java.lang.String query;

    @com.google.gson.annotations.SerializedName("refresh_url")
    public final java.lang.String refreshUrl;

    @com.google.gson.annotations.SerializedName("since_id")
    public final long sinceId;

    @com.google.gson.annotations.SerializedName("since_id_str")
    public final java.lang.String sinceIdStr;

    public SearchMetadata(int i9, int i10, java.lang.String str, java.lang.String str2, int i11, double d9, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        this.maxId = i9;
        this.sinceId = i10;
        this.refreshUrl = str;
        this.nextResults = str2;
        this.count = i11;
        this.completedIn = d9;
        this.sinceIdStr = str3;
        this.query = str4;
        this.maxIdStr = str5;
    }
}
