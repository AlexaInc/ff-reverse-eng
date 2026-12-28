package com.beetalk.sdk.networking.service;

import android.text.TextUtils;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.h;
import com.beetalk.sdk.networking.model.BindPlatformInfoResponse;
import com.beetalk.sdk.networking.model.RecallTokenResponse;
import com.beetalk.sdk.networking.model.SaveTokenResponse;
import com.beetalk.sdk.networking.t;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.concurrent.Callable;
import k1.C1678a;
import org.json.JSONException;
import org.json.JSONObject;
import z1.EnumC2523a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j {
    public static c1.i A(final String str, final String str2) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.d(str, str2);
            }
        });
    }

    public static /* synthetic */ Object a(k1.c cVar, h.e eVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("password", cVar.f19600a);
        hashMap.put("client_type", 2);
        hashMap.put("app_id", Integer.valueOf(com.beetalk.sdk.helper.t.f(X.M())));
        hashMap.put("source", X.N());
        eVar.a(com.beetalk.sdk.networking.t.b().n(A0.P(), null, hashMap, true, X.L(), null, true, t.c.f10450b));
        return null;
    }

    public static /* synthetic */ Object b(h.c cVar, c1.i iVar) {
        cVar.onCompleted((JSONObject) iVar.v());
        return null;
    }

    public static /* synthetic */ Object c(String str, String str2, EnumC2523a enumC2523a, String str3, h.c cVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("uid", new BigInteger(str));
        hashMap.put("password", str2);
        hashMap.put("response_type", enumC2523a.b());
        hashMap.put("client_type", 2);
        hashMap.put("client_id", Integer.valueOf(Integer.parseInt(str3)));
        hashMap.put("client_secret", C0755s.w().s());
        hashMap.put("device_id", com.beetalk.sdk.deviceId.g.f());
        cVar.onCompleted(new JSONObject(com.beetalk.sdk.networking.t.b().n(A0.C(), null, hashMap, true, "", null, true, t.c.f10450b)));
        return null;
    }

    public static /* synthetic */ SaveTokenResponse d(String str, String str2) {
        SaveTokenResponse b5 = F.b(str, str2);
        if (b5.b() || b5.d()) {
            throw new IllegalStateException(b5.a());
        }
        return b5;
    }

    public static /* synthetic */ JSONObject e(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", str);
        hashMap.put("app_id", X.J());
        hashMap.put("secondary_access_token", str2);
        return new JSONObject(com.beetalk.sdk.networking.t.b().k(A0.a(), null, hashMap));
    }

    public static /* synthetic */ BindPlatformInfoResponse f(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", str);
        hashMap.put("app_id", X.J());
        return (BindPlatformInfoResponse) com.beetalk.sdk.networking.i.a(h.d.GET, A0.b(), hashMap, BindPlatformInfoResponse.class);
    }

    public static /* synthetic */ Object g(X.e eVar, c1.i iVar) {
        eVar.onPluginResult((BindPlatformInfoResponse) iVar.v());
        return null;
    }

    public static /* synthetic */ RecallTokenResponse h(String str) {
        RecallTokenResponse a5 = F.a(str);
        if (!a5.b()) {
            if (a5.c().isEmpty()) {
                throw new IllegalStateException("No token found");
            }
            return a5;
        }
        com.garena.pay.android.l c5 = com.beetalk.sdk.networking.r.c(a5.a());
        if (c5 != com.garena.pay.android.l.UNKNOWN_ERROR) {
            throw new W2.b(c5, a5.a());
        }
        throw new IllegalStateException(a5.a());
    }

    public static void i(final String str, final String str2, final h.c cVar) {
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.e(str, str2);
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.c
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return j.b(h.c.this, iVar);
            }
        }, c1.i.f9285k);
    }

    private static C0693d.e j(String str, HashMap hashMap, int i5) {
        return w(i5, com.beetalk.sdk.networking.t.b().o(str, hashMap));
    }

    public static C0693d.e k(String str, String str2, String str3, String str4, boolean z5, String str5) {
        HashMap hashMap = new HashMap();
        hashMap.put("facebook_access_token", str);
        hashMap.put("redirect_uri", str2);
        hashMap.put("source", X.N().toString());
        hashMap.put("client_id", str3);
        hashMap.put("client_secret", str4);
        if (z5) {
            hashMap.put("create_grant", "false");
        }
        hashMap.put("login_scenario", str5);
        hashMap.put("device_id", com.beetalk.sdk.deviceId.g.f());
        return j(A0.c(), hashMap, 3);
    }

    public static C0693d.e l(String str, String str2, String str3, String str4, String str5) {
        return m(str, str2, str3, str4, str5, 1);
    }

    public static C0693d.e m(String str, String str2, String str3, String str4, String str5, int i5) {
        HashMap hashMap = new HashMap();
        hashMap.put("grant_type", "authorization_code");
        hashMap.put("code", str);
        hashMap.put("redirect_uri", str2);
        hashMap.put("source", X.N().toString());
        hashMap.put("client_id", str3);
        hashMap.put("client_secret", str4);
        hashMap.put("login_scenario", str5);
        hashMap.put("device_id", com.beetalk.sdk.deviceId.g.f());
        return j(A0.g(), hashMap, i5);
    }

    public static C0693d.e n(String str, String str2, String str3, boolean z5, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("google_access_token", str);
        hashMap.put("source", X.N().toString());
        hashMap.put("client_id", str2);
        hashMap.put("client_secret", str3);
        if (z5) {
            hashMap.put("create_grant", "false");
        }
        hashMap.put("login_scenario", str4);
        hashMap.put("device_id", com.beetalk.sdk.deviceId.g.f());
        return j(A0.d(), hashMap, 8);
    }

    public static C0693d.e o(String str, String str2, boolean z5, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("line_access_token", str);
        hashMap.put("client_id", str2);
        if (z5) {
            hashMap.put("create_grant", "false");
        }
        hashMap.put("version", "v2.1");
        hashMap.put("login_scenario", str3);
        hashMap.put("device_id", com.beetalk.sdk.deviceId.g.f());
        return j(A0.e(), hashMap, 6);
    }

    public static C0693d.e p(String str, String str2, boolean z5, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("google_auth_code", str);
        hashMap.put("client_id", str2);
        if (z5) {
            hashMap.put("create_grant", "false");
        }
        hashMap.put("login_scenario", str3);
        hashMap.put("device_id", com.beetalk.sdk.deviceId.g.f());
        return j(A0.f(), hashMap, 14);
    }

    public static C0693d.e q(String str, String str2, String str3, boolean z5, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("twitter_access_token", str);
        hashMap.put("token_secret", str2);
        hashMap.put("client_id", str3);
        if (z5) {
            hashMap.put("create_grant", "false");
        }
        hashMap.put("login_scenario", str4);
        hashMap.put("device_id", com.beetalk.sdk.deviceId.g.f());
        return j(A0.h(), hashMap, 11);
    }

    public static C0693d.e r(String str, String str2, boolean z5, String str3) {
        return k.a(5, com.beetalk.sdk.networking.t.b().n(A0.i(), null, j1.c.a(str, str3), true, X.L(), null, false, t.c.f10450b));
    }

    public static void s(final String str, final X.e eVar) {
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.f(str);
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.g
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return j.g(X.e.this, iVar);
            }
        }, c1.i.f9285k);
    }

    public static void t(final String str, final String str2, final EnumC2523a enumC2523a, final String str3, final h.c cVar) {
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.c(str, str2, enumC2523a, str3, cVar);
            }
        });
    }

    public static JSONObject u(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("token", str);
        hashMap.put("app_id", X.J());
        return new JSONObject(com.beetalk.sdk.networking.t.b().e(A0.T(), hashMap));
    }

    public static void v(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", str);
        hashMap.put("refresh_token", str2);
        hashMap.put("app_id", X.J());
        com.beetalk.sdk.networking.t.b().e(A0.G(), hashMap);
    }

    private static C0693d.e w(int i5, String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return C0693d.e.a(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue());
        }
        String optString = jSONObject.optString("error", "");
        if (!TextUtils.isEmpty(optString)) {
            return C0693d.e.a(com.beetalk.sdk.networking.r.c(optString).b().intValue());
        }
        if (!jSONObject.has("open_id")) {
            return C0693d.e.a(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue());
        }
        try {
            return C0693d.e.d(C1678a.o(i5, jSONObject));
        } catch (JSONException unused2) {
            return C0693d.e.a(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue());
        }
    }

    public static c1.i x(final String str) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.h(str);
            }
        });
    }

    public static JSONObject y(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("refresh_token", str);
        hashMap.put("grant_type", "refresh_token");
        return new JSONObject(com.beetalk.sdk.networking.t.b().o(A0.U(), hashMap));
    }

    public static void z(final k1.c cVar, final h.e eVar) {
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.a(k1.c.this, eVar);
            }
        });
    }
}
