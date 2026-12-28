package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class k implements V4.o {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f5100c = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile V4.o f5101a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.lang.Object f5102b = f5100c;

    private k(V4.o oVar) {
        this.f5101a = oVar;
    }

    public static V4.o b(V4.o oVar) {
        return oVar instanceof V4.k ? oVar : new V4.k(oVar);
    }

    @Override // V4.o
    public final java.lang.Object a() {
        java.lang.Object obj;
        java.lang.Object obj2 = this.f5102b;
        java.lang.Object obj3 = f5100c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f5102b;
                if (obj == obj3) {
                    obj = this.f5101a.a();
                    java.lang.Object obj4 = this.f5102b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new java.lang.IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f5102b = obj;
                    this.f5101a = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
