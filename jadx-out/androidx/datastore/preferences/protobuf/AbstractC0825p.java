package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC0825p {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.AbstractC0823n f9592a = new androidx.datastore.preferences.protobuf.C0824o();

    /* renamed from: b, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.AbstractC0823n f9593b = c();

    static androidx.datastore.preferences.protobuf.AbstractC0823n a() {
        androidx.datastore.preferences.protobuf.AbstractC0823n abstractC0823n = f9593b;
        if (abstractC0823n != null) {
            return abstractC0823n;
        }
        throw new java.lang.IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static androidx.datastore.preferences.protobuf.AbstractC0823n b() {
        return f9592a;
    }

    private static androidx.datastore.preferences.protobuf.AbstractC0823n c() {
        if (androidx.datastore.preferences.protobuf.U.f9428d) {
            return null;
        }
        try {
            return (androidx.datastore.preferences.protobuf.AbstractC0823n) java.lang.Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
