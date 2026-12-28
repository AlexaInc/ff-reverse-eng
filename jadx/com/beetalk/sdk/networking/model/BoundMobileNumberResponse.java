package com.beetalk.sdk.networking.model;

import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BoundMobileNumberResponse extends BaseResp {
    public final long lastUpdateTime;
    public final String phoneNumber;

    public BoundMobileNumberResponse(JSONObject jSONObject) {
        this.phoneNumber = jSONObject.optString("mobile_no", "");
        this.lastUpdateTime = jSONObject.optLong("mobile_update_time", 0L);
        h(jSONObject);
    }
}
