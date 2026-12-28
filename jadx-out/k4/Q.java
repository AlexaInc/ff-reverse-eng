package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Q extends java.util.AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k4.X f26850a;

    Q(k4.X x9) {
        this.f26850a = x9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f26850a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object obj) {
        int B9;
        java.util.Map q9 = this.f26850a.q();
        if (q9 != null) {
            return q9.entrySet().contains(obj);
        }
        if (obj instanceof java.util.Map.Entry) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            B9 = this.f26850a.B(entry.getKey());
            if (B9 != -1 && k4.AbstractC2554p.a(k4.X.o(this.f26850a, B9), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
        k4.X x9 = this.f26850a;
        java.util.Map q9 = x9.q();
        return q9 != null ? q9.entrySet().iterator() : new k4.O(x9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object obj) {
        int A9;
        int[] c9;
        java.lang.Object[] d9;
        java.lang.Object[] e9;
        int i9;
        java.util.Map q9 = this.f26850a.q();
        if (q9 != null) {
            return q9.entrySet().remove(obj);
        }
        if (!(obj instanceof java.util.Map.Entry)) {
            return false;
        }
        java.util.Map.Entry entry = (java.util.Map.Entry) obj;
        k4.X x9 = this.f26850a;
        if (x9.w()) {
            return false;
        }
        A9 = x9.A();
        java.lang.Object key = entry.getKey();
        java.lang.Object value = entry.getValue();
        k4.X x10 = this.f26850a;
        java.lang.Object n9 = k4.X.n(x10);
        c9 = x10.c();
        d9 = x10.d();
        e9 = x10.e();
        int b9 = k4.Y.b(key, value, A9, n9, c9, d9, e9);
        if (b9 == -1) {
            return false;
        }
        this.f26850a.v(b9, A9);
        k4.X x11 = this.f26850a;
        i9 = x11.f26917f;
        x11.f26917f = i9 - 1;
        this.f26850a.t();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26850a.size();
    }
}
