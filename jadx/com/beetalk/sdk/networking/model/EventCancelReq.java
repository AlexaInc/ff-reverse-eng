package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.p;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class EventCancelReq extends BaseReq {
    public static Map a(p pVar, String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", pVar.c().q());
        hashMap.put("app_id", pVar.c().d());
        hashMap.put("client_type", String.valueOf(2));
        hashMap.put("app_server_id", String.valueOf(pVar.c().f()));
        hashMap.put("app_role_id", String.valueOf(pVar.c().p()));
        hashMap.put("source", X.N().toString());
        hashMap.put("open_id", pVar.c().g());
        hashMap.put("item_id", str);
        hashMap.put("event_id", str2);
        hashMap.put("for_channel_id", String.valueOf(201069));
        hashMap.put("event_txn_id", str3);
        C0713k.a("EventInit Post Request Data %s", hashMap.toString());
        return hashMap;
    }
}
