package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC0821l {

    /* renamed from: a, reason: collision with root package name */
    static final java.lang.Class f9583a = c();

    public static androidx.datastore.preferences.protobuf.C0822m a() {
        androidx.datastore.preferences.protobuf.C0822m b9 = b("getEmptyRegistry");
        return b9 != null ? b9 : androidx.datastore.preferences.protobuf.C0822m.f9588c;
    }

    private static final androidx.datastore.preferences.protobuf.C0822m b(java.lang.String str) {
        java.lang.Class cls = f9583a;
        if (cls == null) {
            return null;
        }
        try {
            return (androidx.datastore.preferences.protobuf.C0822m) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    static java.lang.Class c() {
        try {
            return java.lang.Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        }
    }
}
