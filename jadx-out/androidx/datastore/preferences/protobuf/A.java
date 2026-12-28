package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class A {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.InterfaceC0833y f9380a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.InterfaceC0833y f9381b = new androidx.datastore.preferences.protobuf.C0834z();

    static androidx.datastore.preferences.protobuf.InterfaceC0833y a() {
        return f9380a;
    }

    static androidx.datastore.preferences.protobuf.InterfaceC0833y b() {
        return f9381b;
    }

    private static androidx.datastore.preferences.protobuf.InterfaceC0833y c() {
        if (androidx.datastore.preferences.protobuf.U.f9428d) {
            return null;
        }
        try {
            return (androidx.datastore.preferences.protobuf.InterfaceC0833y) java.lang.Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
