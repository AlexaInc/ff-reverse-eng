package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class BaseResponse {

    @com.google.gson.annotations.SerializedName("error")
    public java.lang.String error = "";

    public java.lang.String a() {
        return this.error;
    }

    public boolean b() {
        return !android.text.TextUtils.isEmpty(this.error);
    }
}
