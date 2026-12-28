package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class RecallTokenResponse extends com.beetalk.sdk.networking.model.BaseResponse {

    @com.google.gson.annotations.SerializedName("tokens")
    private java.util.List<com.beetalk.sdk.networking.model.RecallToken> tokens = java.util.Collections.EMPTY_LIST;

    public java.util.List c() {
        return this.tokens;
    }
}
