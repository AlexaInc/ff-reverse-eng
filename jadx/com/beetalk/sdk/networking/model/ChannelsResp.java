package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.data.GGRebateItem;
import com.garena.pay.android.helper.b;
import com.garena.pay.android.l;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ChannelsResp extends BaseResp {
    private List<GGPayment.PaymentChannel> channels;

    public static ChannelsResp k(String str) {
        ChannelsResp channelsResp = new ChannelsResp();
        if (str == null) {
            channelsResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return channelsResp;
        }
        int f5 = channelsResp.f(str);
        channelsResp.errorCode = f5;
        if (f5 != l.SUCCESS.b().intValue()) {
            return channelsResp;
        }
        channelsResp.channels = Pricing.b(str);
        return channelsResp;
    }

    public static ChannelsResp l(String str, long j5) {
        ChannelsResp channelsResp = new ChannelsResp();
        if (str == null) {
            channelsResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return channelsResp;
        }
        int f5 = channelsResp.f(str);
        channelsResp.errorCode = f5;
        if (f5 != l.SUCCESS.b().intValue()) {
            return channelsResp;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            channelsResp.channels = b.e(GGPayment.PaymentChannel.h(jSONObject.optJSONArray("channels")), GGRebateItem.d(jSONObject.optJSONArray("rebates")), Long.valueOf(j5));
            return channelsResp;
        } catch (JSONException e5) {
            C0713k.b(e5);
            return channelsResp;
        }
    }

    public List j() {
        return this.channels;
    }

    public void m(List list) {
        this.channels = list;
    }
}
