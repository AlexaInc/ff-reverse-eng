package com.beetalk.sdk.cache;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l {
    private java.lang.String e() {
        if (com.beetalk.sdk.A0.s() == com.beetalk.sdk.A0.e.TEST) {
            return "com.garena.msdk.guest_token_sandbox";
        }
        com.beetalk.sdk.A0.s();
        com.beetalk.sdk.A0.e eVar = com.beetalk.sdk.A0.e.PRODUCTION;
        return "com.garena.msdk.guest_token";
    }

    public void a() {
        m("com.garena.msdk.token");
        m("com.garena.msdk.guest_token");
        m("com.garena.msdk.guest_token_sandbox");
    }

    public java.lang.String b() {
        java.lang.String f9 = f();
        m(g());
        m(d());
        return f9;
    }

    public java.lang.String c() {
        return (java.lang.String) i().get(d());
    }

    public java.lang.String d() {
        if (com.beetalk.sdk.A0.s() == com.beetalk.sdk.A0.e.TEST) {
            return "com.garena.msdk.guest_password_sandbox";
        }
        com.beetalk.sdk.A0.s();
        com.beetalk.sdk.A0.e eVar = com.beetalk.sdk.A0.e.PRODUCTION;
        return "com.garena.msdk.guest_password";
    }

    public java.lang.String f() {
        return (java.lang.String) i().get(g());
    }

    public java.lang.String g() {
        if (com.beetalk.sdk.A0.s() == com.beetalk.sdk.A0.e.TEST) {
            return "com.garena.msdk.guest_uid_sandbox";
        }
        com.beetalk.sdk.A0.s();
        com.beetalk.sdk.A0.e eVar = com.beetalk.sdk.A0.e.PRODUCTION;
        return "com.garena.msdk.guest_uid";
    }

    public k1.C2378a h() {
        java.lang.String str = (java.lang.String) i().get("com.garena.msdk.token");
        if (str == null) {
            return null;
        }
        return k1.C2378a.b(str);
    }

    public abstract java.util.Map i();

    public void j(java.lang.String str, java.lang.String str2) {
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put(g(), str);
        hashMap.put(d(), str2);
        o(hashMap);
    }

    public void k(k1.C2378a c2378a) {
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put(e(), k1.C2378a.x(c2378a));
        o(hashMap);
    }

    public void l(k1.C2378a c2378a) {
        if (c2378a == null) {
            m("com.garena.msdk.token");
            return;
        }
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put("com.garena.msdk.token", k1.C2378a.x(c2378a));
        o(hashMap);
    }

    public abstract void m(java.lang.String str);

    public void n() {
        m(e());
    }

    public abstract void o(java.util.Map map);
}
