package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC1814d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f21571a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Class f21572b = a("libcore.io.Memory");

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f21573c;

    static {
        f21573c = (f21571a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static java.lang.Class a(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    static java.lang.Class b() {
        return f21572b;
    }

    static boolean c() {
        if (f21571a) {
            return true;
        }
        return (f21572b == null || f21573c) ? false : true;
    }
}
