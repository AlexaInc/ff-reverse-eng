package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class VerifyOTPResponse extends com.beetalk.sdk.networking.model.BaseResp {
    private VerifyOTPResponse() {
    }

    public static com.beetalk.sdk.networking.model.VerifyOTPResponse j(org.json.JSONObject jSONObject) {
        com.beetalk.sdk.networking.model.VerifyOTPResponse verifyOTPResponse = new com.beetalk.sdk.networking.model.VerifyOTPResponse();
        verifyOTPResponse.h(jSONObject);
        return verifyOTPResponse;
    }
}
