package d3;

/* renamed from: d3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1455a implements r7.a {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f18365c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile r7.a f18366a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f18367b = f18365c;

    private C1455a(r7.a aVar) {
        this.f18366a = aVar;
    }

    public static r7.a a(r7.a aVar) {
        AbstractC1458d.b(aVar);
        return aVar instanceof C1455a ? aVar : new C1455a(aVar);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f18365c) {
            return obj2;
        }
        if (obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public Object get() {
        Object obj;
        Object obj2 = this.f18367b;
        Object obj3 = f18365c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f18367b;
                if (obj == obj3) {
                    obj = this.f18366a.get();
                    this.f18367b = b(this.f18367b, obj);
                    this.f18366a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
