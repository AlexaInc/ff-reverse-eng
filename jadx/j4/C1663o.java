package j4;

import java.util.Iterator;

/* renamed from: j4.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1663o extends AbstractC1658j {

    /* renamed from: c, reason: collision with root package name */
    private final transient AbstractC1657i f19538c;

    /* renamed from: d, reason: collision with root package name */
    private final transient AbstractC1654f f19539d;

    C1663o(AbstractC1657i abstractC1657i, AbstractC1654f abstractC1654f) {
        this.f19538c = abstractC1657i;
        this.f19539d = abstractC1654f;
    }

    @Override // j4.AbstractC1651c
    final int b(Object[] objArr, int i5) {
        return this.f19539d.b(objArr, 0);
    }

    @Override // j4.AbstractC1651c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19538c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f19539d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19538c.size();
    }
}
