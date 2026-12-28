package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class UnBindMobileNumberResponse extends com.beetalk.sdk.networking.model.BaseResp {
    private UnBindMobileNumberResponse() {
    }

    public static com.beetalk.sdk.networking.model.UnBindMobileNumberResponse j(org.json.JSONObject jSONObject) {
        com.beetalk.sdk.networking.model.UnBindMobileNumberResponse unBindMobileNumberResponse = new com.beetalk.sdk.networking.model.UnBindMobileNumberResponse();
        unBindMobileNumberResponse.h(jSONObject);
        return unBindMobileNumberResponse;
    }
}
