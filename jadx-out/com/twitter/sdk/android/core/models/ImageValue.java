package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ImageValue {

    @com.google.gson.annotations.SerializedName("alt")
    public final java.lang.String alt;

    @com.google.gson.annotations.SerializedName("height")
    public final int height;

    @com.google.gson.annotations.SerializedName("url")
    public final java.lang.String url;

    @com.google.gson.annotations.SerializedName("width")
    public final int width;

    public ImageValue(int i9, int i10, java.lang.String str, java.lang.String str2) {
        this.height = i9;
        this.width = i10;
        this.url = str;
        this.alt = str2;
    }
}
