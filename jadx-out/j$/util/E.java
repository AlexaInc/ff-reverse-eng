package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class E implements java.util.PrimitiveIterator.OfDouble {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j$.util.F f25300a;

    public /* synthetic */ E(j$.util.F f9) {
        this.f25300a = f9;
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        j$.util.F f9 = this.f25300a;
        if (obj instanceof j$.util.E) {
            obj = ((j$.util.E) obj).f25300a;
        }
        return f9.equals(obj);
    }

    @Override // java.util.PrimitiveIterator
    public final /* synthetic */ void forEachRemaining(java.util.function.DoubleConsumer doubleConsumer) {
        this.f25300a.forEachRemaining((java.lang.Object) doubleConsumer);
    }

    @Override // java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25300a.forEachRemaining(consumer);
    }

    @Override // java.util.PrimitiveIterator.OfDouble
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(java.util.function.DoubleConsumer doubleConsumer) {
        this.f25300a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f25300a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f25300a.hashCode();
    }

    @Override // java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ java.lang.Double next() {
        return this.f25300a.next();
    }

    @Override // java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        return this.f25300a.next();
    }

    @Override // java.util.PrimitiveIterator.OfDouble
    public final /* synthetic */ double nextDouble() {
        return this.f25300a.nextDouble();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f25300a.remove();
    }
}
