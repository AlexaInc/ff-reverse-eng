package V4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k implements o {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f3019c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile o f3020a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f3021b = f3019c;

    private k(o oVar) {
        this.f3020a = oVar;
    }

    public static o b(o oVar) {
        return oVar instanceof k ? oVar : new k(oVar);
    }

    @Override // V4.o
    public final Object a() {
        Object obj;
        Object obj2 = this.f3021b;
        Object obj3 = f3019c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f3021b;
                if (obj == obj3) {
                    obj = this.f3020a.a();
                    Object obj4 = this.f3021b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f3021b = obj;
                    this.f3020a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
