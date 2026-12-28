package com.beetalk.sdk;

import com.beetalk.sdk.helper.C0713k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class o0 {
    public static String a(p0 p0Var) {
        try {
            return com.beetalk.sdk.networking.h.f10358f.toJson(p0Var);
        } catch (Exception e5) {
            C0713k.b(e5);
            return "{}";
        }
    }
}
