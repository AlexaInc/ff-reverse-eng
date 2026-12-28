package com.beetalk.sdk.networking.model;

import android.content.Context;
import android.text.TextUtils;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.A;
import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.p;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ChannelsReq extends BaseReq {
    public static Map a(Context context, p pVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", pVar.c().q());
        if (pVar.c().k() != null) {
            hashMap.put("locale", A.f(pVar.c().k()));
        } else {
            hashMap.put("locale", A.f(A.e(context)));
        }
        hashMap.put("app_id", pVar.c().d());
        hashMap.put("open_id", pVar.c().g());
        hashMap.put("source", X.N().toString());
        hashMap.put("platform", String.valueOf(pVar.c().l()));
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("app_server_id", String.valueOf(pVar.c().f()));
        hashMap.put("app_role_id", String.valueOf(pVar.c().p()));
        List j5 = pVar.c().j();
        if (j5 != null && !j5.isEmpty()) {
            hashMap.put("for_item_ids", TextUtils.join(",", j5));
        }
        List n5 = pVar.c().n();
        if (n5 != null && !n5.isEmpty()) {
            hashMap.put("for_rebate_ids", TextUtils.join(",", n5));
        }
        List e5 = pVar.c().e();
        if (e5 != null && !e5.isEmpty()) {
            hashMap.put("for_app_item_ids", TextUtils.join(",", e5));
        }
        if (D2.a.f344a.d()) {
            hashMap.put("for_channel_id", String.valueOf(999999));
        }
        C0713k.a("Channel Get Request Data %s", hashMap.toString());
        return hashMap;
    }
}
