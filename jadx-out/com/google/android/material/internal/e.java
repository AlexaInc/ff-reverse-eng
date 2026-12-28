package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {
    private static java.lang.String a() {
        java.lang.String str = android.os.Build.MANUFACTURER;
        return str != null ? str.toLowerCase(java.util.Locale.ENGLISH) : "";
    }

    public static boolean b() {
        return c() || e();
    }

    public static boolean c() {
        return a().equals("lge");
    }

    public static boolean d() {
        return a().equals("meizu");
    }

    public static boolean e() {
        return a().equals("samsung");
    }
}
