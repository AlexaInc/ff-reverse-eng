package com.beetalk.sdk.networking.model;

import android.content.Context;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.A;
import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.p;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class EventPriceReq extends BaseReq {
    public static Map a(Context context, p pVar, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", pVar.c().q());
        hashMap.put("open_id", pVar.c().g());
        hashMap.put("app_id", pVar.c().d());
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("app_server_id", String.valueOf(pVar.c().f()));
        hashMap.put("app_role_id", String.valueOf(pVar.c().p()));
        hashMap.put("platform", String.valueOf(pVar.c().l()));
        hashMap.put("source", X.N().toString());
        if (pVar.c().k() != null) {
            hashMap.put("locale", A.f(pVar.c().k()));
        } else {
            hashMap.put("locale", A.f(A.e(context)));
        }
        hashMap.put("for_channel_id", String.valueOf(201069));
        hashMap.put("user_region", str);
        C0713k.a("EventPrice Get Request Data %s", hashMap.toString());
        return hashMap;
    }
}
