package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.l;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LessIsMoreEventsResp extends BaseResp {
    public List<LessIsMoreEvent> events;
    public String response = "";
    public String version = "";

    public static LessIsMoreEventsResp j(String str) {
        LessIsMoreEventsResp lessIsMoreEventsResp = new LessIsMoreEventsResp();
        if (str == null) {
            lessIsMoreEventsResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return lessIsMoreEventsResp;
        }
        lessIsMoreEventsResp.errorCode = lessIsMoreEventsResp.f(str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            lessIsMoreEventsResp.resultCode = lessIsMoreEventsResp.g(jSONObject);
            lessIsMoreEventsResp.events = LessIsMoreEvent.a(jSONObject.optJSONArray("events"));
            lessIsMoreEventsResp.version = jSONObject.optString("version");
            lessIsMoreEventsResp.response = str;
            return lessIsMoreEventsResp;
        } catch (JSONException e5) {
            C0713k.b(e5);
            return lessIsMoreEventsResp;
        }
    }
}
