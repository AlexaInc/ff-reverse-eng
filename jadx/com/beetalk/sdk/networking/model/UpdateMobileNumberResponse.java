package com.beetalk.sdk.networking.model;

import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class UpdateMobileNumberResponse extends BaseResp {
    private UpdateMobileNumberResponse() {
    }

    public static UpdateMobileNumberResponse j(JSONObject jSONObject) {
        UpdateMobileNumberResponse updateMobileNumberResponse = new UpdateMobileNumberResponse();
        updateMobileNumberResponse.h(jSONObject);
        return updateMobileNumberResponse;
    }
}
