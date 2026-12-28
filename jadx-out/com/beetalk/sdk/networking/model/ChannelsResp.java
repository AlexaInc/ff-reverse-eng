package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ChannelsResp extends com.beetalk.sdk.networking.model.BaseResp {
    private java.util.List<com.garena.pay.android.data.GGPayment.PaymentChannel> channels;

    public static com.beetalk.sdk.networking.model.ChannelsResp k(java.lang.String str) {
        com.beetalk.sdk.networking.model.ChannelsResp channelsResp = new com.beetalk.sdk.networking.model.ChannelsResp();
        if (str == null) {
            channelsResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return channelsResp;
        }
        int f9 = channelsResp.f(str);
        channelsResp.errorCode = f9;
        if (f9 != com.garena.pay.android.l.SUCCESS.b().intValue()) {
            return channelsResp;
        }
        channelsResp.channels = com.beetalk.sdk.networking.model.Pricing.b(str);
        return channelsResp;
    }

    public static com.beetalk.sdk.networking.model.ChannelsResp l(java.lang.String str, long j9) {
        com.beetalk.sdk.networking.model.ChannelsResp channelsResp = new com.beetalk.sdk.networking.model.ChannelsResp();
        if (str == null) {
            channelsResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return channelsResp;
        }
        int f9 = channelsResp.f(str);
        channelsResp.errorCode = f9;
        if (f9 != com.garena.pay.android.l.SUCCESS.b().intValue()) {
            return channelsResp;
        }
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            channelsResp.channels = com.garena.pay.android.helper.b.e(com.garena.pay.android.data.GGPayment.PaymentChannel.h(jSONObject.optJSONArray("channels")), com.garena.pay.android.data.GGRebateItem.d(jSONObject.optJSONArray("rebates")), java.lang.Long.valueOf(j9));
            return channelsResp;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return channelsResp;
        }
    }

    public java.util.List j() {
        return this.channels;
    }

    public void m(java.util.List list) {
        this.channels = list;
    }
}
