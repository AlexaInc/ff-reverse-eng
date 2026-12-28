package com.beetalk.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class o0 {
    public static java.lang.String a(com.beetalk.sdk.p0 p0Var) {
        try {
            return com.beetalk.sdk.networking.h.f13441f.toJson(p0Var);
        } catch (java.lang.Exception e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return "{}";
        }
    }
}
