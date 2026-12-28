package M7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class g extends M7.h implements java.util.Iterator, v7.InterfaceC3351c, H7.a {

    /* renamed from: a, reason: collision with root package name */
    private int f2656a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object f2657b;

    /* renamed from: c, reason: collision with root package name */
    private java.util.Iterator f2658c;

    /* renamed from: d, reason: collision with root package name */
    private v7.InterfaceC3351c f2659d;

    private final java.lang.Throwable c() {
        int i9 = this.f2656a;
        if (i9 == 4) {
            return new java.util.NoSuchElementException();
        }
        if (i9 == 5) {
            return new java.lang.IllegalStateException("Iterator has failed.");
        }
        return new java.lang.IllegalStateException("Unexpected state of the iterator: " + this.f2656a);
    }

    private final java.lang.Object d() {
        if (hasNext()) {
            return next();
        }
        throw new java.util.NoSuchElementException();
    }

    @Override // M7.h
    public java.lang.Object b(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
        this.f2657b = obj;
        this.f2656a = 3;
        this.f2659d = interfaceC3351c;
        java.lang.Object e9 = w7.b.e();
        if (e9 == w7.b.e()) {
            x7.h.c(interfaceC3351c);
        }
        return e9 == w7.b.e() ? e9 : kotlin.Unit.f27331a;
    }

    public final void e(v7.InterfaceC3351c interfaceC3351c) {
        this.f2659d = interfaceC3351c;
    }

    @Override // v7.InterfaceC3351c
    public kotlin.coroutines.CoroutineContext getContext() {
        return kotlin.coroutines.e.f27367a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i9 = this.f2656a;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 == 2 || i9 == 3) {
                        return true;
                    }
                    if (i9 == 4) {
                        return false;
                    }
                    throw c();
                }
                java.util.Iterator it = this.f2658c;
                kotlin.jvm.internal.Intrinsics.c(it);
                if (it.hasNext()) {
                    this.f2656a = 2;
                    return true;
                }
                this.f2658c = null;
            }
            this.f2656a = 5;
            v7.InterfaceC3351c interfaceC3351c = this.f2659d;
            kotlin.jvm.internal.Intrinsics.c(interfaceC3351c);
            this.f2659d = null;
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            interfaceC3351c.resumeWith(s7.C3243p.b(kotlin.Unit.f27331a));
        }
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
        int i9 = this.f2656a;
        if (i9 == 0 || i9 == 1) {
            return d();
        }
        if (i9 == 2) {
            this.f2656a = 1;
            java.util.Iterator it = this.f2658c;
            kotlin.jvm.internal.Intrinsics.c(it);
            return it.next();
        }
        if (i9 != 3) {
            throw c();
        }
        this.f2656a = 0;
        java.lang.Object obj = this.f2657b;
        this.f2657b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // v7.InterfaceC3351c
    public void resumeWith(java.lang.Object obj) {
        s7.AbstractC3244q.b(obj);
        this.f2656a = 4;
    }
}
