package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LessIsMoreEventsResp extends com.beetalk.sdk.networking.model.BaseResp {
    public java.util.List<com.beetalk.sdk.networking.model.LessIsMoreEvent> events;
    public java.lang.String response = "";
    public java.lang.String version = "";

    public static com.beetalk.sdk.networking.model.LessIsMoreEventsResp j(java.lang.String str) {
        com.beetalk.sdk.networking.model.LessIsMoreEventsResp lessIsMoreEventsResp = new com.beetalk.sdk.networking.model.LessIsMoreEventsResp();
        if (str == null) {
            lessIsMoreEventsResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return lessIsMoreEventsResp;
        }
        lessIsMoreEventsResp.errorCode = lessIsMoreEventsResp.f(str);
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            lessIsMoreEventsResp.resultCode = lessIsMoreEventsResp.g(jSONObject);
            lessIsMoreEventsResp.events = com.beetalk.sdk.networking.model.LessIsMoreEvent.a(jSONObject.optJSONArray("events"));
            lessIsMoreEventsResp.version = jSONObject.optString("version");
            lessIsMoreEventsResp.response = str;
            return lessIsMoreEventsResp;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return lessIsMoreEventsResp;
        }
    }
}
