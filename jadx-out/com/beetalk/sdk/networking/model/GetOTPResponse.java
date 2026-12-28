package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class GetOTPResponse extends com.beetalk.sdk.networking.model.BaseResp {
    private GetOTPResponse() {
    }

    public static com.beetalk.sdk.networking.model.GetOTPResponse j(org.json.JSONObject jSONObject) {
        com.beetalk.sdk.networking.model.GetOTPResponse getOTPResponse = new com.beetalk.sdk.networking.model.GetOTPResponse();
        getOTPResponse.h(jSONObject);
        return getOTPResponse;
    }
}
