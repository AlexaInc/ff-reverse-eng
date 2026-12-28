package com.beetalk.sdk.networking.model;

import com.garena.pay.android.l;
import com.garena.pay.android.ndk.RebateOptionItem;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RebatesResp extends BaseResp {
    private List<RebateOptionItem> rebates;

    public static RebatesResp k(String str) {
        RebatesResp rebatesResp = new RebatesResp();
        if (str == null) {
            rebatesResp.errorCode = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            return rebatesResp;
        }
        int f5 = rebatesResp.f(str);
        rebatesResp.errorCode = f5;
        if (f5 != l.SUCCESS.b().intValue()) {
            return rebatesResp;
        }
        rebatesResp.rebates = RebateOptionItem.a(str);
        return rebatesResp;
    }

    public List j() {
        return this.rebates;
    }
}
