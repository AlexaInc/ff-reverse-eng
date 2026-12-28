package com.beetalk.sdk.networking.model;

import com.android.billingclient.api.Purchase;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.cache.d;
import com.garena.pay.android.data.UserTransactionInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CommitReq extends BaseReq {
    public static Map a(Purchase purchase, int i5, int i6, String str) {
        HashMap hashMap = new HashMap();
        C0755s w5 = C0755s.w();
        if (w5 != null) {
            if (w5.H() != null) {
                hashMap.put("access_token", w5.H().c());
            }
            hashMap.put("open_id", w5.C());
        }
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("app_server_id", String.valueOf(i5));
        hashMap.put("app_role_id", String.valueOf(i6));
        hashMap.put("purchase_data", purchase.c());
        hashMap.put("quantity", String.valueOf(purchase.h()));
        hashMap.put("data_signature", purchase.i());
        hashMap.put("flag", "1");
        ArrayList j5 = purchase.j();
        if (!j5.isEmpty()) {
            UserTransactionInfo f5 = d.f(str, (String) j5.get(0));
            hashMap.put("user_region", f5.region);
            String str2 = f5.ipCountry;
            if (str2 != null && !str2.isEmpty()) {
                hashMap.put("ip_country", f5.ipCountry);
            }
            hashMap.put("display_local_currency", f5.currency);
            long j6 = f5.priceAmount;
            if (j6 >= 0) {
                hashMap.put("display_local_currency_amount", String.valueOf(j6));
            }
        }
        return hashMap;
    }
}
