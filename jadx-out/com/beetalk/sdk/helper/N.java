package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class N {
    public static void a(java.lang.Object obj, java.lang.Object obj2, java.lang.String str) {
        if (java.lang.String.valueOf(obj).equals(java.lang.String.valueOf(obj2))) {
            return;
        }
        throw new java.lang.IllegalArgumentException("Argument " + str + " is not equal to expected value");
    }

    public static void b(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return;
        }
        throw new java.lang.NullPointerException("Argument '" + str + "' cannot be null");
    }
}
