package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class EventCancelResp extends com.beetalk.sdk.networking.model.BaseResp {
    public static com.beetalk.sdk.networking.model.EventCancelResp j(java.lang.String str) {
        com.beetalk.sdk.networking.model.EventCancelResp eventCancelResp = new com.beetalk.sdk.networking.model.EventCancelResp();
        if (str == null) {
            eventCancelResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return eventCancelResp;
        }
        eventCancelResp.errorCode = eventCancelResp.f(str);
        try {
            eventCancelResp.resultCode = eventCancelResp.g(new org.json.JSONObject(str));
            return eventCancelResp;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return eventCancelResp;
        }
    }
}
