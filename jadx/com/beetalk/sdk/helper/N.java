package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N {
    public static void a(Object obj, Object obj2, String str) {
        if (String.valueOf(obj).equals(String.valueOf(obj2))) {
            return;
        }
        throw new IllegalArgumentException("Argument " + str + " is not equal to expected value");
    }

    public static void b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException("Argument '" + str + "' cannot be null");
    }
}
