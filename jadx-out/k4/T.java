package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class T implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    int f26872a;

    /* renamed from: b, reason: collision with root package name */
    int f26873b;

    /* renamed from: c, reason: collision with root package name */
    int f26874c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ k4.X f26875d;

    /* synthetic */ T(k4.X x9, k4.S s9) {
        int i9;
        this.f26875d = x9;
        i9 = x9.f26916e;
        this.f26872a = i9;
        this.f26873b = x9.j();
        this.f26874c = -1;
    }

    private final void b() {
        int i9;
        i9 = this.f26875d.f26916e;
        if (i9 != this.f26872a) {
            throw new java.util.ConcurrentModificationException();
        }
    }

    abstract java.lang.Object a(int i9);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26873b >= 0;
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        b();
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        int i9 = this.f26873b;
        this.f26874c = i9;
        java.lang.Object a9 = a(i9);
        this.f26873b = this.f26875d.k(this.f26873b);
        return a9;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        k4.r.e(this.f26874c >= 0, "no calls to next() since the last call to remove()");
        this.f26872a += 32;
        int i9 = this.f26874c;
        k4.X x9 = this.f26875d;
        x9.remove(k4.X.l(x9, i9));
        this.f26873b--;
        this.f26874c = -1;
    }
}
