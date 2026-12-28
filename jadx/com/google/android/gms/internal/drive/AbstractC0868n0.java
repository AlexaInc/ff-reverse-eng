package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.n0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0868n0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Class f14014a = c("libcore.io.Memory");

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f14015b;

    static {
        f14015b = c("org.robolectric.Robolectric") != null;
    }

    static boolean a() {
        return (f14014a == null || f14015b) ? false : true;
    }

    static Class b() {
        return f14014a;
    }

    private static Class c(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
