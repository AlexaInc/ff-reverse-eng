package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.n0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1228n0 {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Class f17097a = c("libcore.io.Memory");

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f17098b;

    static {
        f17098b = c("org.robolectric.Robolectric") != null;
    }

    static boolean a() {
        return (f17097a == null || f17098b) ? false : true;
    }

    static java.lang.Class b() {
        return f17097a;
    }

    private static java.lang.Class c(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }
}
