package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.l;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class EventCancelResp extends BaseResp {
    public static EventCancelResp j(String str) {
        EventCancelResp eventCancelResp = new EventCancelResp();
        if (str == null) {
            eventCancelResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return eventCancelResp;
        }
        eventCancelResp.errorCode = eventCancelResp.f(str);
        try {
            eventCancelResp.resultCode = eventCancelResp.g(new JSONObject(str));
            return eventCancelResp;
        } catch (JSONException e5) {
            C0713k.b(e5);
            return eventCancelResp;
        }
    }
}
