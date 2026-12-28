package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.l;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class EventPricingResp extends BaseResp {
    private List<GGPayment.PaymentChannel> channels;
    private List<PricingEvent> events;

    public static EventPricingResp l(String str) {
        EventPricingResp eventPricingResp = new EventPricingResp();
        if (str == null) {
            eventPricingResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return eventPricingResp;
        }
        eventPricingResp.errorCode = eventPricingResp.f(str);
        try {
            eventPricingResp.resultCode = eventPricingResp.g(new JSONObject(str));
        } catch (JSONException e5) {
            C0713k.b(e5);
        }
        if (eventPricingResp.errorCode != l.SUCCESS.b().intValue()) {
            return eventPricingResp;
        }
        eventPricingResp.channels = Pricing.b(str);
        eventPricingResp.events = m(str);
        return eventPricingResp;
    }

    private static List m(String str) {
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("events");
            if (optJSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < optJSONArray.length(); i5++) {
                JSONObject jSONObject = optJSONArray.getJSONObject(i5);
                PricingEvent pricingEvent = new PricingEvent();
                pricingEvent.id = jSONObject.optInt("id");
                pricingEvent.type = jSONObject.optString("type");
                pricingEvent.start_time = jSONObject.optLong("start_time");
                pricingEvent.end_time = jSONObject.optLong("end_time");
                pricingEvent.available_times = jSONObject.optInt("available_times");
                pricingEvent.total_times = jSONObject.optInt("total_times");
                pricingEvent.status = jSONObject.optInt("status");
                JSONArray optJSONArray2 = jSONObject.optJSONArray("items");
                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                    if (pricingEvent.items == null) {
                        pricingEvent.items = new int[optJSONArray2.length()];
                    }
                    for (int i6 = 0; i6 < optJSONArray2.length(); i6++) {
                        pricingEvent.items[i6] = optJSONArray2.optInt(i6);
                    }
                }
                arrayList.add(pricingEvent);
            }
            return arrayList;
        } catch (JSONException e5) {
            C0713k.b(e5);
            return null;
        }
    }

    public List j() {
        return this.channels;
    }

    public List k() {
        return this.events;
    }
}
