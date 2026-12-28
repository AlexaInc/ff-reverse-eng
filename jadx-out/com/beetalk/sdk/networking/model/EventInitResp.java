package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class EventInitResp extends com.beetalk.sdk.networking.model.BaseResp {
    public java.lang.String event_txn_id = "";

    public static com.beetalk.sdk.networking.model.EventInitResp j(java.lang.String str) {
        com.beetalk.sdk.networking.model.EventInitResp eventInitResp = new com.beetalk.sdk.networking.model.EventInitResp();
        if (str == null) {
            eventInitResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return eventInitResp;
        }
        eventInitResp.errorCode = eventInitResp.f(str);
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            eventInitResp.resultCode = eventInitResp.g(jSONObject);
            eventInitResp.event_txn_id = jSONObject.optString("event_txn_id");
            return eventInitResp;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return eventInitResp;
        }
    }
}
