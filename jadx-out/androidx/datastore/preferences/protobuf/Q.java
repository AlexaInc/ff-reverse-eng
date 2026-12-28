package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.O f9421a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.O f9422b = new androidx.datastore.preferences.protobuf.P();

    static androidx.datastore.preferences.protobuf.O a() {
        return f9421a;
    }

    static androidx.datastore.preferences.protobuf.O b() {
        return f9422b;
    }

    private static androidx.datastore.preferences.protobuf.O c() {
        if (androidx.datastore.preferences.protobuf.U.f9428d) {
            return null;
        }
        try {
            return (androidx.datastore.preferences.protobuf.O) java.lang.Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
