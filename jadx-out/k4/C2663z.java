package k4;

/* renamed from: k4.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2663z implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    java.util.Map.Entry f27269a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ java.util.Iterator f27270b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ k4.C2387A f27271c;

    C2663z(k4.C2387A c2387a, java.util.Iterator it) {
        this.f27270b = it;
        this.f27271c = c2387a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27270b.hasNext();
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        java.util.Map.Entry entry = (java.util.Map.Entry) this.f27270b.next();
        this.f27269a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i9;
        k4.r.e(this.f27269a != null, "no calls to next() since the last call to remove()");
        java.util.Collection collection = (java.util.Collection) this.f27269a.getValue();
        this.f27270b.remove();
        k4.G g9 = this.f27271c.f26212b;
        i9 = g9.f26391d;
        g9.f26391d = i9 - collection.size();
        collection.clear();
        this.f27269a = null;
    }
}
