package com.beetalk.sdk;

import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class A0 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f10007a = true;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f10008b = Z();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f10009c = !Z();

    /* renamed from: d, reason: collision with root package name */
    private static List f10010d = Arrays.asList("public_profile", "user_friends", "email");

    /* renamed from: e, reason: collision with root package name */
    private static String f10011e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final List f10012f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private static e f10013g = e.TEST;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f10014h = false;

    /* renamed from: i, reason: collision with root package name */
    private static String f10015i;

    /* renamed from: j, reason: collision with root package name */
    private static String f10016j;

    /* renamed from: k, reason: collision with root package name */
    private static String f10017k;

    /* renamed from: l, reason: collision with root package name */
    private static boolean f10018l;

    @Retention(RetentionPolicy.SOURCE)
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
            return D2.a.f344a.d() ? 999999 : 201069;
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

    public static String A() {
        return H() + "/v2/pay/eligibility";
    }

    public static boolean B() {
        return f10014h;
    }

    public static String C() {
        return R() + "/api/v2/oauth/guest/token:grant";
    }

    public static String D() {
        return R() + "/oauth/user/friends/get/v2";
    }

    public static String E() {
        return R() + "/oauth/user/friends/info/get/v2";
    }

    public static String F() {
        return R() + "/oauth/user/friends/inapp/get/v2";
    }

    public static String G() {
        return R() + "/oauth/logout";
    }

    public static String H() {
        return I() + "/api/msdk";
    }

    public static String I() {
        String str = f10016j;
        if (str != null && str.length() > 0) {
            return f10016j;
        }
        if (f10013g == e.TEST) {
            return f10014h ? "https://devmsdk.garena.com" : "https://testmsdk.garena.com";
        }
        String J5 = X.J();
        return TextUtils.isEmpty(J5) ? "https://msdk.garena.com" : String.format("https://%s.msdk.garena.com", J5);
    }

    public static String J() {
        return f10016j;
    }

    public static String K() {
        return f10015i;
    }

    public static String L() {
        return H() + "/v2/pay/event/cancel";
    }

    public static String M() {
        return H() + "/v2/pay/event/init";
    }

    public static String N() {
        return H() + "/v2/info/rebates";
    }

    public static String O() {
        return H() + "/v2/rebates/redeem";
    }

    public static String P() {
        return R() + "/api/v2/oauth/guest:register";
    }

    public static String Q() {
        return R() + "/game/get_mobile_info";
    }

    public static String R() {
        String str = f10015i;
        if (str != null && str.length() > 0) {
            return f10015i;
        }
        if (f10013g == e.TEST) {
            return f10014h ? "https://devconnect.garena.com" : "https://testconnect.garena.com";
        }
        String J5 = X.J();
        return TextUtils.isEmpty(J5) ? "https://connect.garena.com" : String.format("https://%s.connect.garena.com", J5);
    }

    public static String S() {
        return H() + "/v2/pay/test-channel/commit";
    }

    public static String T() {
        return R() + "/oauth/token/inspect";
    }

    public static String U() {
        return R() + "/oauth/token/refresh";
    }

    public static String V() {
        return R() + "/game/unbind_mobile_no";
    }

    public static String W() {
        return R() + "/game/bind_mobile_no";
    }

    public static String X() {
        return R() + "/oauth/user/info/get";
    }

    private static void Y(e eVar) {
        if (eVar == e.TEST) {
            E2.a.f388a = true;
            E2.a.f389b = true;
        } else {
            E2.a.f388a = false;
            E2.a.f389b = false;
        }
    }

    public static boolean Z() {
        return f10013g == e.TEST;
    }

    public static String a() {
        return R() + "/bind/app/platform/create";
    }

    private static void a0() {
        List list = f10012f;
        list.clear();
        list.add(U());
        list.add(T());
        list.add(X());
        list.add(D());
        list.add(F());
        list.add(E());
        list.add(j());
    }

    public static String b() {
        return R() + "/bind/app/platform/info/get";
    }

    public static void b0(boolean z5) {
        f10018l = z5;
    }

    public static String c() {
        return R() + "/oauth/token/facebook/exchange";
    }

    public static void c0(String str) {
        f10017k = str;
    }

    public static String d() {
        return R() + "/oauth/token/google/exchange";
    }

    public static void d0(boolean z5) {
        f10009c = !z5;
        f10008b = z5;
    }

    public static String e() {
        return R() + "/oauth/token/line/exchange";
    }

    public static void e0(boolean z5) {
        f10014h = z5;
        a0();
    }

    public static String f() {
        return R() + "/oauth/token/pgs/exchange";
    }

    public static void f0(String str) {
        f10016j = str;
    }

    public static String g() {
        return R() + "/oauth/token/exchange";
    }

    public static void g0(String str) {
        f10015i = str;
    }

    public static String h() {
        return R() + "/oauth/token/twitter/exchange";
    }

    public static void h0(e eVar) {
        f10013g = eVar;
        a0();
        Y(eVar);
    }

    public static String i() {
        return R() + "/oauth/token/vk/exchange/v3";
    }

    public static String j() {
        return R() + "/game/guest/bind";
    }

    public static String k() {
        return R() + "/game/send_sms_otp";
    }

    public static String l() {
        return R() + "/game/verify_sms_otp";
    }

    public static String m() {
        return H() + "/v2/info/pricing";
    }

    public static String n() {
        return H() + "/v2/options/get";
    }

    public static long o() {
        return s() == e.TEST ? 600000L : 604800000L;
    }

    public static boolean p() {
        return f10018l;
    }

    public static String q() {
        return f10017k;
    }

    public static String r() {
        return R() + "/universal/email/login?";
    }

    public static e s() {
        return f10013g;
    }

    public static String t() {
        return H() + "/v2/info/event/config";
    }

    public static String u() {
        return H() + "/v2/info/event/pricing";
    }

    public static List v() {
        return f10010d;
    }

    public static String w() {
        return "https://connect.garenanow.com/app/feedback";
    }

    public static String x() {
        return R() + "/oauth/garena?";
    }

    public static String y() {
        return R() + "/universal/oauth?";
    }

    public static String z() {
        return H() + "/v2/pay/google/commit";
    }
}
