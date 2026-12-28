package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ApiError {

    @com.google.gson.annotations.SerializedName("code")
    public final int code;

    @com.google.gson.annotations.SerializedName("message")
    public final java.lang.String message;

    public ApiError(java.lang.String str, int i9) {
        this.message = str;
        this.code = i9;
    }
}
