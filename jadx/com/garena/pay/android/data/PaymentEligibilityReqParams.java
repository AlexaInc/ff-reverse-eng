package com.garena.pay.android.data;

import android.text.TextUtils;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.t;
import com.garena.pay.android.E;
import com.garena.pay.android.p;
import java.util.HashMap;
import java.util.Map;
import k1.C1678a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PaymentEligibilityReqParams {
    public static Map a(C1678a c1678a, String str, Integer num, E e5, p pVar) {
        String c5 = c1678a.c();
        String h5 = c1678a.h();
        int g5 = c1678a.g();
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", c5);
        hashMap.put("open_id", h5);
        hashMap.put("platform", String.valueOf(g5));
        hashMap.put("user_region", str);
        String i5 = pVar.c().i();
        if (!TextUtils.isEmpty(i5)) {
            hashMap.put("ip_country", i5);
        }
        hashMap.put("local_currency", e5.d());
        hashMap.put("display_local_currency_amount", String.valueOf(e5.c()));
        hashMap.put("app_id", String.valueOf(t.f(X.M())));
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("channel_id", String.valueOf(201069));
        hashMap.put("item_id", e5.f());
        if (num != null) {
            hashMap.put("topup_limit", num.toString());
        }
        if (C0755s.w().D().intValue() == C0755s.i.GUEST.b()) {
            hashMap.put("uid", X.S());
        }
        return hashMap;
    }
}
