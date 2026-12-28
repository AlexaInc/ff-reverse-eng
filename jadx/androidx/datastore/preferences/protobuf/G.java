package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class G {

    /* renamed from: a, reason: collision with root package name */
    private static final E f6429a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final E f6430b = new F();

    static E a() {
        return f6429a;
    }

    static E b() {
        return f6430b;
    }

    private static E c() {
        if (U.f6462d) {
            return null;
        }
        try {
            return (E) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
