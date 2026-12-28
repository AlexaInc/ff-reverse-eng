package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class L implements j$.util.N, j$.util.InterfaceC2286x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.PrimitiveIterator.OfLong f25307a;

    public /* synthetic */ L(java.util.PrimitiveIterator.OfLong ofLong) {
        this.f25307a = ofLong;
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.PrimitiveIterator.OfLong ofLong = this.f25307a;
        if (obj instanceof j$.util.L) {
            obj = ((j$.util.L) obj).f25307a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.O
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25307a.forEachRemaining((java.util.PrimitiveIterator.OfLong) obj);
    }

    @Override // j$.util.N, java.util.Iterator, j$.util.InterfaceC2286x
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25307a.forEachRemaining((java.util.function.Consumer<? super java.lang.Long>) consumer);
    }

    @Override // j$.util.N
    public final /* synthetic */ void forEachRemaining(java.util.function.LongConsumer longConsumer) {
        this.f25307a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f25307a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f25307a.hashCode();
    }

    @Override // j$.util.N, java.util.Iterator
    public final /* synthetic */ java.lang.Long next() {
        return this.f25307a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        return this.f25307a.next();
    }

    @Override // j$.util.N
    public final /* synthetic */ long nextLong() {
        return this.f25307a.nextLong();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f25307a.remove();
    }
}
