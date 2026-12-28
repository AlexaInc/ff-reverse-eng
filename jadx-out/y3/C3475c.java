package y3;

/* renamed from: y3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3475c implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    protected final y3.InterfaceC3474b f32865a;

    /* renamed from: b, reason: collision with root package name */
    protected int f32866b = -1;

    public C3475c(y3.InterfaceC3474b interfaceC3474b) {
        this.f32865a = (y3.InterfaceC3474b) z3.AbstractC3519k.l(interfaceC3474b);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32866b < this.f32865a.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
        if (hasNext()) {
            y3.InterfaceC3474b interfaceC3474b = this.f32865a;
            int i9 = this.f32866b + 1;
            this.f32866b = i9;
            return interfaceC3474b.get(i9);
        }
        throw new java.util.NoSuchElementException("Cannot advance the iterator beyond " + this.f32866b);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new java.lang.UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
