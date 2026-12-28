package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.l;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class EventInitResp extends BaseResp {
    public String event_txn_id = "";

    public static EventInitResp j(String str) {
        EventInitResp eventInitResp = new EventInitResp();
        if (str == null) {
            eventInitResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return eventInitResp;
        }
        eventInitResp.errorCode = eventInitResp.f(str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            eventInitResp.resultCode = eventInitResp.g(jSONObject);
            eventInitResp.event_txn_id = jSONObject.optString("event_txn_id");
            return eventInitResp;
        } catch (JSONException e5) {
            C0713k.b(e5);
            return eventInitResp;
        }
    }
}
