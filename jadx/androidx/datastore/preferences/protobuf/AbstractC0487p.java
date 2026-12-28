package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0487p {

    /* renamed from: a, reason: collision with root package name */
    private static final AbstractC0485n f6626a = new C0486o();

    /* renamed from: b, reason: collision with root package name */
    private static final AbstractC0485n f6627b = c();

    static AbstractC0485n a() {
        AbstractC0485n abstractC0485n = f6627b;
        if (abstractC0485n != null) {
            return abstractC0485n;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC0485n b() {
        return f6626a;
    }

    private static AbstractC0485n c() {
        if (U.f6462d) {
            return null;
        }
        try {
            return (AbstractC0485n) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
