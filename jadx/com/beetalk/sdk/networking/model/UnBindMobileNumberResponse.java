package com.beetalk.sdk.networking.model;

import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class UnBindMobileNumberResponse extends BaseResp {
    private UnBindMobileNumberResponse() {
    }

    public static UnBindMobileNumberResponse j(JSONObject jSONObject) {
        UnBindMobileNumberResponse unBindMobileNumberResponse = new UnBindMobileNumberResponse();
        unBindMobileNumberResponse.h(jSONObject);
        return unBindMobileNumberResponse;
    }
}
