package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class H implements j$.util.J, j$.util.InterfaceC2286x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.PrimitiveIterator.OfInt f25303a;

    public /* synthetic */ H(java.util.PrimitiveIterator.OfInt ofInt) {
        this.f25303a = ofInt;
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.PrimitiveIterator.OfInt ofInt = this.f25303a;
        if (obj instanceof j$.util.H) {
            obj = ((j$.util.H) obj).f25303a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.O
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25303a.forEachRemaining((java.util.PrimitiveIterator.OfInt) obj);
    }

    @Override // j$.util.J, java.util.Iterator, j$.util.InterfaceC2286x
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25303a.forEachRemaining((java.util.function.Consumer<? super java.lang.Integer>) consumer);
    }

    @Override // j$.util.J
    public final /* synthetic */ void forEachRemaining(java.util.function.IntConsumer intConsumer) {
        this.f25303a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f25303a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f25303a.hashCode();
    }

    @Override // j$.util.J, java.util.Iterator
    public final /* synthetic */ java.lang.Integer next() {
        return this.f25303a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        return this.f25303a.next();
    }

    @Override // j$.util.J
    public final /* synthetic */ int nextInt() {
        return this.f25303a.nextInt();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f25303a.remove();
    }
}
