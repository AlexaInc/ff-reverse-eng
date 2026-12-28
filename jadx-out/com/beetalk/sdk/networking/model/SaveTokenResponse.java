package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SaveTokenResponse extends com.beetalk.sdk.networking.model.BaseResponse {

    @com.google.gson.annotations.SerializedName("result")
    @com.google.gson.annotations.JsonAdapter(com.beetalk.sdk.networking.ResultCodeAdapter.class)
    private com.beetalk.sdk.networking.s result;

    public com.beetalk.sdk.networking.s c() {
        return this.result;
    }

    public boolean d() {
        return this.result != com.beetalk.sdk.networking.s.SUCCESS;
    }
}
