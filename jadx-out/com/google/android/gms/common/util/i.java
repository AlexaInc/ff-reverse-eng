package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.Boolean f16124a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.Boolean f16125b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.Boolean f16126c;

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.Boolean f16127d;

    public static boolean a(android.content.Context context) {
        return h(context.getPackageManager());
    }

    public static boolean b() {
        int i9 = com.google.android.gms.common.AbstractC1180j.f16027a;
        return "user".equals(android.os.Build.TYPE);
    }

    public static boolean c(android.content.Context context) {
        return e(context.getPackageManager());
    }

    public static boolean d(android.content.Context context) {
        if (c(context) && !com.google.android.gms.common.util.o.f()) {
            return true;
        }
        if (f(context)) {
            return !com.google.android.gms.common.util.o.g() || com.google.android.gms.common.util.o.j();
        }
        return false;
    }

    public static boolean e(android.content.pm.PackageManager packageManager) {
        if (f16124a == null) {
            f16124a = java.lang.Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f16124a.booleanValue();
    }

    public static boolean f(android.content.Context context) {
        if (f16125b == null) {
            f16125b = java.lang.Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f16125b.booleanValue();
    }

    public static boolean g(android.content.Context context) {
        if (f16126c == null) {
            f16126c = java.lang.Boolean.valueOf(com.google.android.gms.common.util.o.g() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f16126c.booleanValue();
    }

    public static boolean h(android.content.pm.PackageManager packageManager) {
        if (f16127d == null) {
            boolean z9 = false;
            if (com.google.android.gms.common.util.o.g() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z9 = true;
            }
            f16127d = java.lang.Boolean.valueOf(z9);
        }
        return f16127d.booleanValue();
    }
}
