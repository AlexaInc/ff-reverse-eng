package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class E extends k4.C implements java.util.ListIterator {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ k4.F f26249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    E(k4.F f9) {
        super(f9);
        this.f26249d = f9;
    }

    @Override // java.util.ListIterator
    public final void add(java.lang.Object obj) {
        int i9;
        boolean isEmpty = this.f26249d.isEmpty();
        a();
        ((java.util.ListIterator) this.f26230a).add(obj);
        k4.G g9 = this.f26249d.f26254f;
        i9 = g9.f26391d;
        g9.f26391d = i9 + 1;
        if (isEmpty) {
            this.f26249d.b();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((java.util.ListIterator) this.f26230a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((java.util.ListIterator) this.f26230a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
        a();
        return ((java.util.ListIterator) this.f26230a).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((java.util.ListIterator) this.f26230a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(java.lang.Object obj) {
        a();
        ((java.util.ListIterator) this.f26230a).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(k4.F f9, int i9) {
        super(f9, ((java.util.List) f9.f26239b).listIterator(i9));
        this.f26249d = f9;
    }
}
