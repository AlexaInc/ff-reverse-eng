package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class EventPricingResp extends com.beetalk.sdk.networking.model.BaseResp {
    private java.util.List<com.garena.pay.android.data.GGPayment.PaymentChannel> channels;
    private java.util.List<com.beetalk.sdk.networking.model.PricingEvent> events;

    public static com.beetalk.sdk.networking.model.EventPricingResp l(java.lang.String str) {
        com.beetalk.sdk.networking.model.EventPricingResp eventPricingResp = new com.beetalk.sdk.networking.model.EventPricingResp();
        if (str == null) {
            eventPricingResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return eventPricingResp;
        }
        eventPricingResp.errorCode = eventPricingResp.f(str);
        try {
            eventPricingResp.resultCode = eventPricingResp.g(new org.json.JSONObject(str));
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
        }
        if (eventPricingResp.errorCode != com.garena.pay.android.l.SUCCESS.b().intValue()) {
            return eventPricingResp;
        }
        eventPricingResp.channels = com.beetalk.sdk.networking.model.Pricing.b(str);
        eventPricingResp.events = m(str);
        return eventPricingResp;
    }

    private static java.util.List m(java.lang.String str) {
        try {
            org.json.JSONArray optJSONArray = new org.json.JSONObject(str).optJSONArray("events");
            if (optJSONArray == null) {
                return null;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i9 = 0; i9 < optJSONArray.length(); i9++) {
                org.json.JSONObject jSONObject = optJSONArray.getJSONObject(i9);
                com.beetalk.sdk.networking.model.PricingEvent pricingEvent = new com.beetalk.sdk.networking.model.PricingEvent();
                pricingEvent.id = jSONObject.optInt("id");
                pricingEvent.type = jSONObject.optString("type");
                pricingEvent.start_time = jSONObject.optLong("start_time");
                pricingEvent.end_time = jSONObject.optLong("end_time");
                pricingEvent.available_times = jSONObject.optInt("available_times");
                pricingEvent.total_times = jSONObject.optInt("total_times");
                pricingEvent.status = jSONObject.optInt("status");
                org.json.JSONArray optJSONArray2 = jSONObject.optJSONArray("items");
                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                    if (pricingEvent.items == null) {
                        pricingEvent.items = new int[optJSONArray2.length()];
                    }
                    for (int i10 = 0; i10 < optJSONArray2.length(); i10++) {
                        pricingEvent.items[i10] = optJSONArray2.optInt(i10);
                    }
                }
                arrayList.add(pricingEvent);
            }
            return arrayList;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        }
    }

    public java.util.List j() {
        return this.channels;
    }

    public java.util.List k() {
        return this.events;
    }
}
