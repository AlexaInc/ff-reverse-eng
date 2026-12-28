package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class G {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.E f9395a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.E f9396b = new androidx.datastore.preferences.protobuf.F();

    static androidx.datastore.preferences.protobuf.E a() {
        return f9395a;
    }

    static androidx.datastore.preferences.protobuf.E b() {
        return f9396b;
    }

    private static androidx.datastore.preferences.protobuf.E c() {
        if (androidx.datastore.preferences.protobuf.U.f9428d) {
            return null;
        }
        try {
            return (androidx.datastore.preferences.protobuf.E) java.lang.Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
