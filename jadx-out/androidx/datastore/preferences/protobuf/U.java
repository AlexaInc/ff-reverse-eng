package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
final class U {

    /* renamed from: c, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.U f9427c = new androidx.datastore.preferences.protobuf.U();

    /* renamed from: d, reason: collision with root package name */
    static boolean f9428d = false;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ConcurrentMap f9430b = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final androidx.datastore.preferences.protobuf.Z f9429a = new androidx.datastore.preferences.protobuf.B();

    private U() {
    }

    public static androidx.datastore.preferences.protobuf.U a() {
        return f9427c;
    }

    public androidx.datastore.preferences.protobuf.Y b(java.lang.Class cls, androidx.datastore.preferences.protobuf.Y y9) {
        androidx.datastore.preferences.protobuf.AbstractC0829u.b(cls, "messageType");
        androidx.datastore.preferences.protobuf.AbstractC0829u.b(y9, "schema");
        return (androidx.datastore.preferences.protobuf.Y) this.f9430b.putIfAbsent(cls, y9);
    }

    public androidx.datastore.preferences.protobuf.Y c(java.lang.Class cls) {
        androidx.datastore.preferences.protobuf.Y b9;
        androidx.datastore.preferences.protobuf.AbstractC0829u.b(cls, "messageType");
        androidx.datastore.preferences.protobuf.Y y9 = (androidx.datastore.preferences.protobuf.Y) this.f9430b.get(cls);
        return (y9 != null || (b9 = b(cls, (y9 = this.f9429a.createSchema(cls)))) == null) ? y9 : b9;
    }

    public androidx.datastore.preferences.protobuf.Y d(java.lang.Object obj) {
        return c(obj.getClass());
    }
}
