package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0483l {

    /* renamed from: a, reason: collision with root package name */
    static final Class f6617a = c();

    public static C0484m a() {
        C0484m b5 = b("getEmptyRegistry");
        return b5 != null ? b5 : C0484m.f6622c;
    }

    private static final C0484m b(String str) {
        Class cls = f6617a;
        if (cls == null) {
            return null;
        }
        try {
            return (C0484m) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
