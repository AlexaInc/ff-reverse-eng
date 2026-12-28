package k4;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    final Iterator f19654a;

    /* renamed from: b, reason: collision with root package name */
    final Collection f19655b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ D f19656c;

    C(D d5, Iterator it) {
        this.f19656c = d5;
        this.f19655b = d5.f19663b;
        this.f19654a = it;
    }

    final void a() {
        this.f19656c.zzb();
        if (this.f19656c.f19663b != this.f19655b) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f19654a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.f19654a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i5;
        this.f19654a.remove();
        G g5 = this.f19656c.f19666e;
        i5 = g5.f19815d;
        g5.f19815d = i5 - 1;
        this.f19656c.c();
    }

    C(D d5) {
        this.f19656c = d5;
        Collection collection = d5.f19663b;
        this.f19655b = collection;
        this.f19654a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
