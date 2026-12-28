package com.beetalk.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class A0 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f13090a = true;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f13091b = Z();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f13092c = !Z();

    /* renamed from: d, reason: collision with root package name */
    private static java.util.List f13093d = java.util.Arrays.asList("public_profile", "user_friends", "email");

    /* renamed from: e, reason: collision with root package name */
    private static java.lang.String f13094e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final java.util.List f13095f = new java.util.ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private static com.beetalk.sdk.A0.e f13096g = com.beetalk.sdk.A0.e.TEST;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f13097h = false;

    /* renamed from: i, reason: collision with root package name */
    private static java.lang.String f13098i;

    /* renamed from: j, reason: collision with root package name */
    private static java.lang.String f13099j;

    /* renamed from: k, reason: collision with root package name */
    private static java.lang.String f13100k;

    /* renamed from: l, reason: collision with root package name */
    private static boolean f13101l;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface a {
    }

    public interface b {
    }

    public interface c {
    }

    public interface d {
    }

    public enum e {
        PRODUCTION,
        TEST;

        public boolean b() {
            return this == PRODUCTION;
        }
    }

    public interface f {
    }

    public interface g {
    }

    public interface h {
    }

    public interface i {
    }

    public interface j {
    }

    public static final class k {
        public static int a() {
            return D2.a.f540a.d() ? 999999 : 201069;
        }
    }

    public interface l {
    }

    public interface m {
    }

    public interface n {
    }

    public interface o {
    }

    public interface p {
    }

    public interface q {
    }

    public interface r {
    }

    public static java.lang.String A() {
        return H() + "/v2/pay/eligibility";
    }

    public static boolean B() {
        return f13097h;
    }

    public static java.lang.String C() {
        return R() + "/api/v2/oauth/guest/token:grant";
    }

    public static java.lang.String D() {
        return R() + "/oauth/user/friends/get/v2";
    }

    public static java.lang.String E() {
        return R() + "/oauth/user/friends/info/get/v2";
    }

    public static java.lang.String F() {
        return R() + "/oauth/user/friends/inapp/get/v2";
    }

    public static java.lang.String G() {
        return R() + "/oauth/logout";
    }

    public static java.lang.String H() {
        return I() + "/api/msdk";
    }

    public static java.lang.String I() {
        java.lang.String str = f13099j;
        if (str != null && str.length() > 0) {
            return f13099j;
        }
        if (f13096g == com.beetalk.sdk.A0.e.TEST) {
            return f13097h ? "https://devmsdk.garena.com" : "https://testmsdk.garena.com";
        }
        java.lang.String J9 = com.beetalk.sdk.X.J();
        return android.text.TextUtils.isEmpty(J9) ? "https://msdk.garena.com" : java.lang.String.format("https://%s.msdk.garena.com", J9);
    }

    public static java.lang.String J() {
        return f13099j;
    }

    public static java.lang.String K() {
        return f13098i;
    }

    public static java.lang.String L() {
        return H() + "/v2/pay/event/cancel";
    }

    public static java.lang.String M() {
        return H() + "/v2/pay/event/init";
    }

    public static java.lang.String N() {
        return H() + "/v2/info/rebates";
    }

    public static java.lang.String O() {
        return H() + "/v2/rebates/redeem";
    }

    public static java.lang.String P() {
        return R() + "/api/v2/oauth/guest:register";
    }

    public static java.lang.String Q() {
        return R() + "/game/get_mobile_info";
    }

    public static java.lang.String R() {
        java.lang.String str = f13098i;
        if (str != null && str.length() > 0) {
            return f13098i;
        }
        if (f13096g == com.beetalk.sdk.A0.e.TEST) {
            return f13097h ? "https://devconnect.garena.com" : "https://testconnect.garena.com";
        }
        java.lang.String J9 = com.beetalk.sdk.X.J();
        return android.text.TextUtils.isEmpty(J9) ? "https://connect.garena.com" : java.lang.String.format("https://%s.connect.garena.com", J9);
    }

    public static java.lang.String S() {
        return H() + "/v2/pay/test-channel/commit";
    }

    public static java.lang.String T() {
        return R() + "/oauth/token/inspect";
    }

    public static java.lang.String U() {
        return R() + "/oauth/token/refresh";
    }

    public static java.lang.String V() {
        return R() + "/game/unbind_mobile_no";
    }

    public static java.lang.String W() {
        return R() + "/game/bind_mobile_no";
    }

    public static java.lang.String X() {
        return R() + "/oauth/user/info/get";
    }

    private static void Y(com.beetalk.sdk.A0.e eVar) {
        if (eVar == com.beetalk.sdk.A0.e.TEST) {
            E2.a.f604a = true;
            E2.a.f605b = true;
        } else {
            E2.a.f604a = false;
            E2.a.f605b = false;
        }
    }

    public static boolean Z() {
        return f13096g == com.beetalk.sdk.A0.e.TEST;
    }

    public static java.lang.String a() {
        return R() + "/bind/app/platform/create";
    }

    private static void a0() {
        java.util.List list = f13095f;
        list.clear();
        list.add(U());
        list.add(T());
        list.add(X());
        list.add(D());
        list.add(F());
        list.add(E());
        list.add(j());
    }

    public static java.lang.String b() {
        return R() + "/bind/app/platform/info/get";
    }

    public static void b0(boolean z9) {
        f13101l = z9;
    }

    public static java.lang.String c() {
        return R() + "/oauth/token/facebook/exchange";
    }

    public static void c0(java.lang.String str) {
        f13100k = str;
    }

    public static java.lang.String d() {
        return R() + "/oauth/token/google/exchange";
    }

    public static void d0(boolean z9) {
        f13092c = !z9;
        f13091b = z9;
    }

    public static java.lang.String e() {
        return R() + "/oauth/token/line/exchange";
    }

    public static void e0(boolean z9) {
        f13097h = z9;
        a0();
    }

    public static java.lang.String f() {
        return R() + "/oauth/token/pgs/exchange";
    }

    public static void f0(java.lang.String str) {
        f13099j = str;
    }

    public static java.lang.String g() {
        return R() + "/oauth/token/exchange";
    }

    public static void g0(java.lang.String str) {
        f13098i = str;
    }

    public static java.lang.String h() {
        return R() + "/oauth/token/twitter/exchange";
    }

    public static void h0(com.beetalk.sdk.A0.e eVar) {
        f13096g = eVar;
        a0();
        Y(eVar);
    }

    public static java.lang.String i() {
        return R() + "/oauth/token/vk/exchange/v3";
    }

    public static java.lang.String j() {
        return R() + "/game/guest/bind";
    }

    public static java.lang.String k() {
        return R() + "/game/send_sms_otp";
    }

    public static java.lang.String l() {
        return R() + "/game/verify_sms_otp";
    }

    public static java.lang.String m() {
        return H() + "/v2/info/pricing";
    }

    public static java.lang.String n() {
        return H() + "/v2/options/get";
    }

    public static long o() {
        return s() == com.beetalk.sdk.A0.e.TEST ? 600000L : 604800000L;
    }

    public static boolean p() {
        return f13101l;
    }

    public static java.lang.String q() {
        return f13100k;
    }

    public static java.lang.String r() {
        return R() + "/universal/email/login?";
    }

    public static com.beetalk.sdk.A0.e s() {
        return f13096g;
    }

    public static java.lang.String t() {
        return H() + "/v2/info/event/config";
    }

    public static java.lang.String u() {
        return H() + "/v2/info/event/pricing";
    }

    public static java.util.List v() {
        return f13093d;
    }

    public static java.lang.String w() {
        return "https://connect.garenanow.com/app/feedback";
    }

    public static java.lang.String x() {
        return R() + "/oauth/garena?";
    }

    public static java.lang.String y() {
        return R() + "/universal/oauth?";
    }

    public static java.lang.String z() {
        return H() + "/v2/pay/google/commit";
    }
}
