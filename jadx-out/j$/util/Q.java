package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class Q implements j$.util.T {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Spliterator.OfDouble f25312a;

    public /* synthetic */ Q(java.util.Spliterator.OfDouble ofDouble) {
        this.f25312a = ofDouble;
    }

    public static /* synthetic */ j$.util.T a(java.util.Spliterator.OfDouble ofDouble) {
        if (ofDouble == null) {
            return null;
        }
        return ofDouble instanceof j$.util.S ? ((j$.util.S) ofDouble).f25313a : new j$.util.Q(ofDouble);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f25312a.characteristics();
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.Spliterator.OfDouble ofDouble = this.f25312a;
        if (obj instanceof j$.util.Q) {
            obj = ((j$.util.Q) obj).f25312a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f25312a.estimateSize();
    }

    @Override // j$.util.c0
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25312a.forEachRemaining((java.util.Spliterator.OfDouble) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25312a.forEachRemaining((java.util.function.Consumer<? super java.lang.Double>) consumer);
    }

    @Override // j$.util.T
    public final /* synthetic */ void forEachRemaining(java.util.function.DoubleConsumer doubleConsumer) {
        this.f25312a.forEachRemaining(doubleConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f25312a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f25312a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return this.f25312a.hasCharacteristics(i9);
    }

    public final /* synthetic */ int hashCode() {
        return this.f25312a.hashCode();
    }

    @Override // j$.util.c0
    public final /* synthetic */ boolean tryAdvance(java.lang.Object obj) {
        return this.f25312a.tryAdvance((java.util.Spliterator.OfDouble) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(java.util.function.Consumer consumer) {
        return this.f25312a.tryAdvance((java.util.function.Consumer<? super java.lang.Double>) consumer);
    }

    @Override // j$.util.T
    public final /* synthetic */ boolean tryAdvance(java.util.function.DoubleConsumer doubleConsumer) {
        return this.f25312a.tryAdvance(doubleConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ j$.util.Spliterator trySplit() {
        return j$.util.d0.a(this.f25312a.trySplit());
    }

    @Override // j$.util.T, j$.util.c0, j$.util.Spliterator
    public final /* synthetic */ j$.util.T trySplit() {
        return a(this.f25312a.trySplit());
    }

    @Override // j$.util.c0, j$.util.Spliterator
    public final /* synthetic */ j$.util.c0 trySplit() {
        return j$.util.a0.a(this.f25312a.trySplit());
    }
}
