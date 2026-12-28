package k4;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class D extends AbstractCollection {

    /* renamed from: a, reason: collision with root package name */
    final Object f19662a;

    /* renamed from: b, reason: collision with root package name */
    Collection f19663b;

    /* renamed from: c, reason: collision with root package name */
    final D f19664c;

    /* renamed from: d, reason: collision with root package name */
    final Collection f19665d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ G f19666e;

    D(G g5, Object obj, Collection collection, D d5) {
        this.f19666e = g5;
        this.f19662a = obj;
        this.f19663b = collection;
        this.f19664c = d5;
        this.f19665d = d5 == null ? null : d5.f19663b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        int i5;
        zzb();
        boolean isEmpty = this.f19663b.isEmpty();
        boolean add = this.f19663b.add(obj);
        if (add) {
            G g5 = this.f19666e;
            i5 = g5.f19815d;
            g5.f19815d = i5 + 1;
            if (isEmpty) {
                b();
                return true;
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i5;
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f19663b.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        int size2 = this.f19663b.size();
        G g5 = this.f19666e;
        i5 = g5.f19815d;
        g5.f19815d = i5 + (size2 - size);
        if (size != 0) {
            return addAll;
        }
        b();
        return true;
    }

    final void b() {
        Map map;
        D d5 = this.f19664c;
        if (d5 != null) {
            d5.b();
            return;
        }
        G g5 = this.f19666e;
        Object obj = this.f19662a;
        map = g5.f19814c;
        map.put(obj, this.f19663b);
    }

    final void c() {
        Map map;
        D d5 = this.f19664c;
        if (d5 != null) {
            d5.c();
        } else if (this.f19663b.isEmpty()) {
            G g5 = this.f19666e;
            Object obj = this.f19662a;
            map = g5.f19814c;
            map.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int i5;
        int size = size();
        if (size == 0) {
            return;
        }
        this.f19663b.clear();
        G g5 = this.f19666e;
        i5 = g5.f19815d;
        g5.f19815d = i5 - size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zzb();
        return this.f19663b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.f19663b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.f19663b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.f19663b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new C(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        int i5;
        zzb();
        boolean remove = this.f19663b.remove(obj);
        if (remove) {
            G g5 = this.f19666e;
            i5 = g5.f19815d;
            g5.f19815d = i5 - 1;
            c();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i5;
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f19663b.removeAll(collection);
        if (removeAll) {
            int size2 = this.f19663b.size();
            G g5 = this.f19666e;
            int i6 = size2 - size;
            i5 = g5.f19815d;
            g5.f19815d = i5 + i6;
            c();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i5;
        collection.getClass();
        int size = size();
        boolean retainAll = this.f19663b.retainAll(collection);
        if (retainAll) {
            int size2 = this.f19663b.size();
            G g5 = this.f19666e;
            int i6 = size2 - size;
            i5 = g5.f19815d;
            g5.f19815d = i5 + i6;
            c();
        }
        return retainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.f19663b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.f19663b.toString();
    }

    final void zzb() {
        Map map;
        D d5 = this.f19664c;
        if (d5 != null) {
            d5.zzb();
            D d6 = this.f19664c;
            if (d6.f19663b != this.f19665d) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f19663b.isEmpty()) {
            G g5 = this.f19666e;
            Object obj = this.f19662a;
            map = g5.f19814c;
            Collection collection = (Collection) map.get(obj);
            if (collection != null) {
                this.f19663b = collection;
            }
        }
    }
}
