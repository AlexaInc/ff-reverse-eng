package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC0813d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f9461a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Class f9462b = a("libcore.io.Memory");

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f9463c;

    static {
        f9463c = (f9461a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static java.lang.Class a(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    static java.lang.Class b() {
        return f9462b;
    }

    static boolean c() {
        if (f9461a) {
            return true;
        }
        return (f9462b == null || f9463c) ? false : true;
    }
}
