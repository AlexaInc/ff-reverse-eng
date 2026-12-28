package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    private static final O f6455a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final O f6456b = new P();

    static O a() {
        return f6455a;
    }

    static O b() {
        return f6456b;
    }

    private static O c() {
        if (U.f6462d) {
            return null;
        }
        try {
            return (O) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
