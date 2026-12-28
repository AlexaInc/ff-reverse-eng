package androidx.datastore.preferences.protobuf;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U {

    /* renamed from: c, reason: collision with root package name */
    private static final U f6461c = new U();

    /* renamed from: d, reason: collision with root package name */
    static boolean f6462d = false;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f6464b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Z f6463a = new B();

    private U() {
    }

    public static U a() {
        return f6461c;
    }

    public Y b(Class cls, Y y5) {
        AbstractC0491u.b(cls, "messageType");
        AbstractC0491u.b(y5, "schema");
        return (Y) this.f6464b.putIfAbsent(cls, y5);
    }

    public Y c(Class cls) {
        Y b5;
        AbstractC0491u.b(cls, "messageType");
        Y y5 = (Y) this.f6464b.get(cls);
        return (y5 != null || (b5 = b(cls, (y5 = this.f6463a.createSchema(cls)))) == null) ? y5 : b5;
    }

    public Y d(Object obj) {
        return c(obj.getClass());
    }
}
