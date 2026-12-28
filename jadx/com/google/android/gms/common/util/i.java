package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.common.AbstractC0820j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f13041a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f13042b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f13043c;

    /* renamed from: d, reason: collision with root package name */
    private static Boolean f13044d;

    public static boolean a(Context context) {
        return h(context.getPackageManager());
    }

    public static boolean b() {
        int i5 = AbstractC0820j.f12944a;
        return "user".equals(Build.TYPE);
    }

    public static boolean c(Context context) {
        return e(context.getPackageManager());
    }

    public static boolean d(Context context) {
        if (c(context) && !o.f()) {
            return true;
        }
        if (f(context)) {
            return !o.g() || o.j();
        }
        return false;
    }

    public static boolean e(PackageManager packageManager) {
        if (f13041a == null) {
            f13041a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f13041a.booleanValue();
    }

    public static boolean f(Context context) {
        if (f13042b == null) {
            f13042b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f13042b.booleanValue();
    }

    public static boolean g(Context context) {
        if (f13043c == null) {
            f13043c = Boolean.valueOf(o.g() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f13043c.booleanValue();
    }

    public static boolean h(PackageManager packageManager) {
        if (f13044d == null) {
            boolean z5 = false;
            if (o.g() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z5 = true;
            }
            f13044d = Boolean.valueOf(z5);
        }
        return f13044d.booleanValue();
    }
}
