package k4;

/* renamed from: k4.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2630w extends k4.AbstractC2544o0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k4.C2652y f27212a;

    C2630w(k4.C2652y c2652y) {
        this.f27212a = c2652y;
    }

    @Override // k4.AbstractC2544o0
    final java.util.Map b() {
        return this.f27212a;
    }

    @Override // k4.AbstractC2544o0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object obj) {
        java.util.Set entrySet = this.f27212a.f27254c.entrySet();
        entrySet.getClass();
        try {
            return entrySet.contains(obj);
        } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
        return new k4.C2641x(this.f27212a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object obj) {
        if (!contains(obj)) {
            return false;
        }
        java.util.Map.Entry entry = (java.util.Map.Entry) obj;
        j$.util.Objects.requireNonNull(entry);
        k4.C2652y c2652y = this.f27212a;
        k4.G.n(c2652y.f27255d, entry.getKey());
        return true;
    }
}
