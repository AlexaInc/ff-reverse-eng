package com.beetalk.sdk.networking.service;

/* renamed from: com.beetalk.sdk.networking.service.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1084a {

    /* renamed from: com.beetalk.sdk.networking.service.a$a, reason: collision with other inner class name */
    class C0223a extends java.util.HashMap<java.lang.String, java.lang.String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f13493a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.String f13494b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.String f13495c;

        C0223a(java.lang.String str, java.lang.String str2, java.lang.String str3) {
            this.f13493a = str;
            this.f13494b = str2;
            this.f13495c = str3;
            put("app_id", str);
            put("open_id", str2);
            put("feedback", str3);
        }
    }

    public static org.json.JSONObject a(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return new org.json.JSONObject(com.beetalk.sdk.networking.t.b().o(com.beetalk.sdk.A0.w(), new com.beetalk.sdk.networking.service.C1084a.C0223a(str, str2, str3)));
    }
}
