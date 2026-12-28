package y3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import z3.AbstractC2546k;

/* renamed from: y3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2514c implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    protected final InterfaceC2513b f24068a;

    /* renamed from: b, reason: collision with root package name */
    protected int f24069b = -1;

    public C2514c(InterfaceC2513b interfaceC2513b) {
        this.f24068a = (InterfaceC2513b) AbstractC2546k.l(interfaceC2513b);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f24069b < this.f24068a.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            InterfaceC2513b interfaceC2513b = this.f24068a;
            int i5 = this.f24069b + 1;
            this.f24069b = i5;
            return interfaceC2513b.get(i5);
        }
        throw new NoSuchElementException("Cannot advance the iterator beyond " + this.f24069b);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
