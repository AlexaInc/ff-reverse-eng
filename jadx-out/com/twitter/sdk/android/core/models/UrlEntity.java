package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class UrlEntity extends com.twitter.sdk.android.core.models.Entity {

    @com.google.gson.annotations.SerializedName("display_url")
    public final java.lang.String displayUrl;

    @com.google.gson.annotations.SerializedName("expanded_url")
    public final java.lang.String expandedUrl;

    @com.google.gson.annotations.SerializedName("url")
    public final java.lang.String url;

    public UrlEntity(java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, int i10) {
        super(i9, i10);
        this.url = str;
        this.expandedUrl = str2;
        this.displayUrl = str3;
    }

    @Override // com.twitter.sdk.android.core.models.Entity
    public /* bridge */ /* synthetic */ int getEnd() {
        return super.getEnd();
    }

    @Override // com.twitter.sdk.android.core.models.Entity
    public /* bridge */ /* synthetic */ int getStart() {
        return super.getStart();
    }
}
