package com.beetalk.sdk.networking.service;

import android.text.TextUtils;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.h;
import com.beetalk.sdk.networking.model.GetFriendGroupsResponse;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class H {
    public static GetFriendGroupsResponse a() {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", C0755s.w().H().c());
        hashMap.put("show_uid", "1");
        hashMap.put("app_id", X.J());
        return (GetFriendGroupsResponse) com.beetalk.sdk.networking.i.a(h.d.GET, A0.F(), hashMap, GetFriendGroupsResponse.class);
    }

    public static GetFriendGroupsResponse b() {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", C0755s.w().H().c());
        hashMap.put("show_uid", "1");
        return (GetFriendGroupsResponse) com.beetalk.sdk.networking.i.a(h.d.GET, A0.D(), hashMap, GetFriendGroupsResponse.class);
    }

    public static JSONObject c(List list) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", C0755s.w().H().c());
        hashMap.put("friends", TextUtils.join(",", list));
        hashMap.put("platform", String.valueOf(C0755s.w().F().b()));
        hashMap.put("app_id", X.J());
        return new JSONObject(com.beetalk.sdk.networking.t.b().g(A0.E(), hashMap, true));
    }
}
