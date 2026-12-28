package k4;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ X f20246a;

    U(X x5) {
        this.f20246a = x5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20246a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f20246a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        X x5 = this.f20246a;
        Map q5 = x5.q();
        return q5 != null ? q5.keySet().iterator() : new M(x5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object D5;
        Object obj2;
        Map q5 = this.f20246a.q();
        if (q5 != null) {
            return q5.keySet().remove(obj);
        }
        D5 = this.f20246a.D(obj);
        obj2 = X.f20273j;
        return D5 != obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20246a.size();
    }
}
