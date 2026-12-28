package k4;

/* renamed from: k4.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2641x implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    final java.util.Iterator f27218a;

    /* renamed from: b, reason: collision with root package name */
    java.util.Collection f27219b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ k4.C2652y f27220c;

    C2641x(k4.C2652y c2652y) {
        this.f27220c = c2652y;
        this.f27218a = c2652y.f27254c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27218a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
        java.util.Map.Entry entry = (java.util.Map.Entry) this.f27218a.next();
        this.f27219b = (java.util.Collection) entry.getValue();
        java.lang.Object key = entry.getKey();
        return new k4.C2423d0(key, this.f27220c.f27255d.f(key, (java.util.Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i9;
        k4.r.e(this.f27219b != null, "no calls to next() since the last call to remove()");
        this.f27218a.remove();
        k4.G g9 = this.f27220c.f27255d;
        i9 = g9.f26391d;
        g9.f26391d = i9 - this.f27219b.size();
        this.f27219b.clear();
        this.f27219b = null;
    }
}
