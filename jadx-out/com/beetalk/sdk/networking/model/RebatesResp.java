package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class RebatesResp extends com.beetalk.sdk.networking.model.BaseResp {
    private java.util.List<com.garena.pay.android.ndk.RebateOptionItem> rebates;

    public static com.beetalk.sdk.networking.model.RebatesResp k(java.lang.String str) {
        com.beetalk.sdk.networking.model.RebatesResp rebatesResp = new com.beetalk.sdk.networking.model.RebatesResp();
        if (str == null) {
            rebatesResp.errorCode = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return rebatesResp;
        }
        int f9 = rebatesResp.f(str);
        rebatesResp.errorCode = f9;
        if (f9 != com.garena.pay.android.l.SUCCESS.b().intValue()) {
            return rebatesResp;
        }
        rebatesResp.rebates = com.garena.pay.android.ndk.RebateOptionItem.a(str);
        return rebatesResp;
    }

    public java.util.List j() {
        return this.rebates;
    }
}
