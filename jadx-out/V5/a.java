package V5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements r7.InterfaceC3206a {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f5109c = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile r7.InterfaceC3206a f5110a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.lang.Object f5111b = f5109c;

    private a(r7.InterfaceC3206a interfaceC3206a) {
        this.f5110a = interfaceC3206a;
    }

    public static r7.InterfaceC3206a a(r7.InterfaceC3206a interfaceC3206a) {
        V5.d.b(interfaceC3206a);
        return interfaceC3206a instanceof V5.a ? interfaceC3206a : new V5.a(interfaceC3206a);
    }

    private static java.lang.Object b(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == f5109c) {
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
        java.lang.Object obj2 = this.f5111b;
        java.lang.Object obj3 = f5109c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f5111b;
                if (obj == obj3) {
                    obj = this.f5110a.get();
                    this.f5111b = b(this.f5111b, obj);
                    this.f5110a = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
