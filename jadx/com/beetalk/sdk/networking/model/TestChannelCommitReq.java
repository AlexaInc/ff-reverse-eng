package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.t;
import java.util.HashMap;
import java.util.Map;
import k1.C1678a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TestChannelCommitReq extends BaseReq {
    public static Map a(int i5, int i6, String str, C0755s c0755s, C1678a c1678a) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", c1678a.c());
        hashMap.put("open_id", c0755s.C());
        hashMap.put("platform", String.valueOf(c0755s.D()));
        hashMap.put("app_id", String.valueOf(t.f(X.M())));
        hashMap.put("app_role_id", String.valueOf(i6));
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("app_server_id", String.valueOf(i5));
        hashMap.put("item_id", String.valueOf(str));
        hashMap.put("bundle_id", X.M().getPackageName());
        hashMap.put("receipt", "dummyChannel");
        hashMap.put("transaction_id", "999999");
        return hashMap;
    }
}
