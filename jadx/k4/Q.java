package k4;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Q extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ X f20212a;

    Q(X x5) {
        this.f20212a = x5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20212a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int B5;
        Map q5 = this.f20212a.q();
        if (q5 != null) {
            return q5.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            B5 = this.f20212a.B(entry.getKey());
            if (B5 != -1 && AbstractC1854p.a(X.o(this.f20212a, B5), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        X x5 = this.f20212a;
        Map q5 = x5.q();
        return q5 != null ? q5.entrySet().iterator() : new O(x5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int A5;
        int[] c5;
        Object[] d5;
        Object[] e5;
        int i5;
        Map q5 = this.f20212a.q();
        if (q5 != null) {
            return q5.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        X x5 = this.f20212a;
        if (x5.w()) {
            return false;
        }
        A5 = x5.A();
        Object key = entry.getKey();
        Object value = entry.getValue();
        X x6 = this.f20212a;
        Object n5 = X.n(x6);
        c5 = x6.c();
        d5 = x6.d();
        e5 = x6.e();
        int b5 = Y.b(key, value, A5, n5, c5, d5, e5);
        if (b5 == -1) {
            return false;
        }
        this.f20212a.v(b5, A5);
        X x7 = this.f20212a;
        i5 = x7.f20279f;
        x7.f20279f = i5 - 1;
        this.f20212a.t();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20212a.size();
    }
}
