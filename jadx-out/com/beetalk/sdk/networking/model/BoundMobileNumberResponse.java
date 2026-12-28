package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class BoundMobileNumberResponse extends com.beetalk.sdk.networking.model.BaseResp {
    public final long lastUpdateTime;
    public final java.lang.String phoneNumber;

    public BoundMobileNumberResponse(org.json.JSONObject jSONObject) {
        this.phoneNumber = jSONObject.optString("mobile_no", "");
        this.lastUpdateTime = jSONObject.optLong("mobile_update_time", 0L);
        h(jSONObject);
    }
}
