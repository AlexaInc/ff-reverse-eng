package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class D implements j$.util.F, j$.util.InterfaceC2286x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.PrimitiveIterator.OfDouble f25299a;

    public /* synthetic */ D(java.util.PrimitiveIterator.OfDouble ofDouble) {
        this.f25299a = ofDouble;
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.PrimitiveIterator.OfDouble ofDouble = this.f25299a;
        if (obj instanceof j$.util.D) {
            obj = ((j$.util.D) obj).f25299a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.O
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25299a.forEachRemaining((java.util.PrimitiveIterator.OfDouble) obj);
    }

    @Override // j$.util.F, java.util.Iterator, j$.util.InterfaceC2286x
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25299a.forEachRemaining((java.util.function.Consumer<? super java.lang.Double>) consumer);
    }

    @Override // j$.util.F
    public final /* synthetic */ void forEachRemaining(java.util.function.DoubleConsumer doubleConsumer) {
        this.f25299a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f25299a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f25299a.hashCode();
    }

    @Override // j$.util.F, java.util.Iterator
    public final /* synthetic */ java.lang.Double next() {
        return this.f25299a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        return this.f25299a.next();
    }

    @Override // j$.util.F
    public final /* synthetic */ double nextDouble() {
        return this.f25299a.nextDouble();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f25299a.remove();
    }
}
