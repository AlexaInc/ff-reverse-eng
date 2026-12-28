package com.beetalk.sdk.networking.model;

import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GetOTPResponse extends BaseResp {
    private GetOTPResponse() {
    }

    public static GetOTPResponse j(JSONObject jSONObject) {
        GetOTPResponse getOTPResponse = new GetOTPResponse();
        getOTPResponse.h(jSONObject);
        return getOTPResponse;
    }
}
