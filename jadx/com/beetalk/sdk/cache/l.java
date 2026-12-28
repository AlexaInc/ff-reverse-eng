package com.beetalk.sdk.cache;

import com.beetalk.sdk.A0;
import java.util.HashMap;
import java.util.Map;
import k1.C1678a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {
    private String e() {
        if (A0.s() == A0.e.TEST) {
            return "com.garena.msdk.guest_token_sandbox";
        }
        A0.s();
        A0.e eVar = A0.e.PRODUCTION;
        return "com.garena.msdk.guest_token";
    }

    public void a() {
        m("com.garena.msdk.token");
        m("com.garena.msdk.guest_token");
        m("com.garena.msdk.guest_token_sandbox");
    }

    public String b() {
        String f5 = f();
        m(g());
        m(d());
        return f5;
    }

    public String c() {
        return (String) i().get(d());
    }

    public String d() {
        if (A0.s() == A0.e.TEST) {
            return "com.garena.msdk.guest_password_sandbox";
        }
        A0.s();
        A0.e eVar = A0.e.PRODUCTION;
        return "com.garena.msdk.guest_password";
    }

    public String f() {
        return (String) i().get(g());
    }

    public String g() {
        if (A0.s() == A0.e.TEST) {
            return "com.garena.msdk.guest_uid_sandbox";
        }
        A0.s();
        A0.e eVar = A0.e.PRODUCTION;
        return "com.garena.msdk.guest_uid";
    }

    public C1678a h() {
        String str = (String) i().get("com.garena.msdk.token");
        if (str == null) {
            return null;
        }
        return C1678a.b(str);
    }

    public abstract Map i();

    public void j(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(g(), str);
        hashMap.put(d(), str2);
        o(hashMap);
    }

    public void k(C1678a c1678a) {
        HashMap hashMap = new HashMap();
        hashMap.put(e(), C1678a.x(c1678a));
        o(hashMap);
    }

    public void l(C1678a c1678a) {
        if (c1678a == null) {
            m("com.garena.msdk.token");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("com.garena.msdk.token", C1678a.x(c1678a));
        o(hashMap);
    }

    public abstract void m(String str);

    public void n() {
        m(e());
    }

    public abstract void o(Map map);
}
