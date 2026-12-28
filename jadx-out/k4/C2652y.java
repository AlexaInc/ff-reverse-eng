package k4;

/* renamed from: k4.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2652y extends k4.AbstractC2576r0 {

    /* renamed from: c, reason: collision with root package name */
    final transient java.util.Map f27254c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ k4.G f27255d;

    C2652y(k4.G g9, java.util.Map map) {
        this.f27255d = g9;
        this.f27254c = map;
    }

    @Override // k4.AbstractC2576r0
    protected final java.util.Set c() {
        return new k4.C2630w(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        java.util.Map map;
        k4.G g9 = this.f27255d;
        java.util.Map map2 = this.f27254c;
        map = g9.f26390c;
        if (map2 == map) {
            g9.o();
        } else {
            k4.AbstractC2511l0.a(new k4.C2641x(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object obj) {
        return k4.AbstractC2587s0.b(this.f27254c, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final java.util.Collection get(java.lang.Object obj) {
        java.util.Collection collection = (java.util.Collection) k4.AbstractC2587s0.a(this.f27254c, obj);
        if (collection == null) {
            return null;
        }
        return this.f27255d.f(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object obj) {
        return this == obj || this.f27254c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f27254c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set keySet() {
        return this.f27255d.i();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object remove(java.lang.Object obj) {
        int i9;
        java.util.Collection collection = (java.util.Collection) this.f27254c.remove(obj);
        if (collection == null) {
            return null;
        }
        java.util.Collection e9 = this.f27255d.e();
        e9.addAll(collection);
        k4.G g9 = this.f27255d;
        i9 = g9.f26391d;
        g9.f26391d = i9 - collection.size();
        collection.clear();
        return e9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f27254c.size();
    }

    @Override // java.util.AbstractMap
    public final java.lang.String toString() {
        return this.f27254c.toString();
    }
}
