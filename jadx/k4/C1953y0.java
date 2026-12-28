package k4;

import java.util.Iterator;

/* renamed from: k4.y0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1953y0 extends AbstractC1800k0 {

    /* renamed from: c, reason: collision with root package name */
    private final transient AbstractC1789j0 f20618c;

    /* renamed from: d, reason: collision with root package name */
    private final transient AbstractC1767h0 f20619d;

    C1953y0(AbstractC1789j0 abstractC1789j0, AbstractC1767h0 abstractC1767h0) {
        this.f20618c = abstractC1789j0;
        this.f20619d = abstractC1767h0;
    }

    @Override // k4.AbstractC1712c0
    final int b(Object[] objArr, int i5) {
        return this.f20619d.b(objArr, i5);
    }

    @Override // k4.AbstractC1712c0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f20618c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f20619d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
