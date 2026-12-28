package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String[] f16122a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    public static boolean a(android.content.Context context, java.lang.Throwable th) {
        try {
            z3.AbstractC3519k.l(context);
            z3.AbstractC3519k.l(th);
            return false;
        } catch (java.lang.Exception e9) {
            android.util.Log.e("CrashUtils", "Error adding exception to DropBox!", e9);
            return false;
        }
    }
}
