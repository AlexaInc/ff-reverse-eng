package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0475d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f6495a;

    /* renamed from: b, reason: collision with root package name */
    private static final Class f6496b = a("libcore.io.Memory");

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f6497c;

    static {
        f6497c = (f6495a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f6496b;
    }

    static boolean c() {
        if (f6495a) {
            return true;
        }
        return (f6496b == null || f6497c) ? false : true;
    }
}
