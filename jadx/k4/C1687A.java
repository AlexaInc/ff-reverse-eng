package k4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: k4.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1687A extends AbstractC1855p0 {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ G f19636b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1687A(G g5, Map map) {
        super(map);
        this.f19636b = g5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        AbstractC1811l0.a(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f20485a.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f20485a.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20485a.keySet().hashCode();
    }

    @Override // k4.AbstractC1855p0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1963z(this, this.f20485a.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i5;
        Collection collection = (Collection) this.f20485a.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        G g5 = this.f19636b;
        i5 = g5.f19815d;
        g5.f19815d = i5 - size;
        return size > 0;
    }
}
