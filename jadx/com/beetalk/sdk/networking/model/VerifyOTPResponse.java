package com.beetalk.sdk.networking.model;

import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VerifyOTPResponse extends BaseResp {
    private VerifyOTPResponse() {
    }

    public static VerifyOTPResponse j(JSONObject jSONObject) {
        VerifyOTPResponse verifyOTPResponse = new VerifyOTPResponse();
        verifyOTPResponse.h(jSONObject);
        return verifyOTPResponse;
    }
}
