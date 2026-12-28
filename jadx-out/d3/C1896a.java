package d3;

/* renamed from: d3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1896a implements r7.InterfaceC3206a {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f23306c = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile r7.InterfaceC3206a f23307a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.lang.Object f23308b = f23306c;

    private C1896a(r7.InterfaceC3206a interfaceC3206a) {
        this.f23307a = interfaceC3206a;
    }

    public static r7.InterfaceC3206a a(r7.InterfaceC3206a interfaceC3206a) {
        d3.AbstractC1899d.b(interfaceC3206a);
        return interfaceC3206a instanceof d3.C1896a ? interfaceC3206a : new d3.C1896a(interfaceC3206a);
    }

    private static java.lang.Object b(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == f23306c) {
            return obj2;
        }
        if (obj == obj2) {
            return obj2;
        }
        throw new java.lang.IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // r7.InterfaceC3206a
    public java.lang.Object get() {
        java.lang.Object obj;
        java.lang.Object obj2 = this.f23308b;
        java.lang.Object obj3 = f23306c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f23308b;
                if (obj == obj3) {
                    obj = this.f23307a.get();
                    this.f23308b = b(this.f23308b, obj);
                    this.f23307a = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
