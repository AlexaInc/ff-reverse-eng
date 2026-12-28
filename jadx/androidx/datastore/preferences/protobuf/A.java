package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class A {

    /* renamed from: a, reason: collision with root package name */
    private static final InterfaceC0495y f6414a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC0495y f6415b = new C0496z();

    static InterfaceC0495y a() {
        return f6414a;
    }

    static InterfaceC0495y b() {
        return f6415b;
    }

    private static InterfaceC0495y c() {
        if (U.f6462d) {
            return null;
        }
        try {
            return (InterfaceC0495y) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
