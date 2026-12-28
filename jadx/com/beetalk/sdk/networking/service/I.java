package com.beetalk.sdk.networking.service;

import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class I {
    private I() {
    }

    public static JSONObject a() {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", C0755s.w().H().c());
        hashMap.put("app_id", X.J());
        return new JSONObject(com.beetalk.sdk.networking.t.b().g(A0.X(), hashMap, true));
    }
}
