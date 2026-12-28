package k4;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class F extends D implements List {

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ G f19678f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    F(G g5, Object obj, List list, D d5) {
        super(g5, obj, list, d5);
        this.f19678f = g5;
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        zzb();
        boolean isEmpty = this.f19663b.isEmpty();
        ((List) this.f19663b).add(i5, obj);
        G g5 = this.f19678f;
        i6 = g5.f19815d;
        g5.f19815d = i6 + 1;
        if (isEmpty) {
            b();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        int i6;
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f19663b).addAll(i5, collection);
        if (!addAll) {
            return addAll;
        }
        int size2 = this.f19663b.size();
        G g5 = this.f19678f;
        i6 = g5.f19815d;
        g5.f19815d = i6 + (size2 - size);
        if (size != 0) {
            return addAll;
        }
        b();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        zzb();
        return ((List) this.f19663b).get(i5);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.f19663b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.f19663b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new E(this);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        int i6;
        zzb();
        Object remove = ((List) this.f19663b).remove(i5);
        G g5 = this.f19678f;
        i6 = g5.f19815d;
        g5.f19815d = i6 - 1;
        c();
        return remove;
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        zzb();
        return ((List) this.f19663b).set(i5, obj);
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        zzb();
        List subList = ((List) this.f19663b).subList(i5, i6);
        D d5 = this.f19664c;
        if (d5 == null) {
            d5 = this;
        }
        return this.f19678f.j(this.f19662a, subList, d5);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        zzb();
        return new E(this, i5);
    }
}
