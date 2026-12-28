package k4;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class D0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    final Iterator f19667a;

    D0(Iterator it) {
        it.getClass();
        this.f19667a = it;
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19667a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f19667a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f19667a.remove();
    }
}
