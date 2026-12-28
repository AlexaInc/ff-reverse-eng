package kotlin.collections;

/* renamed from: kotlin.collections.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC2694c implements java.util.Iterator, H7.a {

    /* renamed from: a, reason: collision with root package name */
    private int f27340a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object f27341b;

    private final boolean d() {
        this.f27340a = 3;
        a();
        return this.f27340a == 1;
    }

    protected abstract void a();

    protected final void b() {
        this.f27340a = 2;
    }

    protected final void c(java.lang.Object obj) {
        this.f27341b = obj;
        this.f27340a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i9 = this.f27340a;
        if (i9 == 0) {
            return d();
        }
        if (i9 == 1) {
            return true;
        }
        if (i9 == 2) {
            return false;
        }
        throw new java.lang.IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
        int i9 = this.f27340a;
        if (i9 == 1) {
            this.f27340a = 0;
            return this.f27341b;
        }
        if (i9 == 2 || !d()) {
            throw new java.util.NoSuchElementException();
        }
        this.f27340a = 0;
        return this.f27341b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
