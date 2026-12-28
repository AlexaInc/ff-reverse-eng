package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Image {

    /* renamed from: h, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("h")
    public final int f22804h;

    @com.google.gson.annotations.SerializedName("image_type")
    public final java.lang.String imageType;

    /* renamed from: w, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("w")
    public final int f22805w;

    public Image(int i9, int i10, java.lang.String str) {
        this.f22805w = i9;
        this.f22804h = i10;
        this.imageType = str;
    }
}
