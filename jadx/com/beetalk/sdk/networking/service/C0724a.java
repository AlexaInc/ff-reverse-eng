package com.beetalk.sdk.networking.service;

import com.beetalk.sdk.A0;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.beetalk.sdk.networking.service.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0724a {

    /* renamed from: com.beetalk.sdk.networking.service.a$a, reason: collision with other inner class name */
    class C0155a extends HashMap<String, String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10410a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10411b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10412c;

        C0155a(String str, String str2, String str3) {
            this.f10410a = str;
            this.f10411b = str2;
            this.f10412c = str3;
            put("app_id", str);
            put("open_id", str2);
            put("feedback", str3);
        }
    }

    public static JSONObject a(String str, String str2, String str3) {
        return new JSONObject(com.beetalk.sdk.networking.t.b().o(A0.w(), new C0155a(str, str2, str3)));
    }
}
