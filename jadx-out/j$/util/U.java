package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class U implements j$.util.W {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Spliterator.OfInt f25319a;

    public /* synthetic */ U(java.util.Spliterator.OfInt ofInt) {
        this.f25319a = ofInt;
    }

    public static /* synthetic */ j$.util.W a(java.util.Spliterator.OfInt ofInt) {
        if (ofInt == null) {
            return null;
        }
        return ofInt instanceof j$.util.V ? ((j$.util.V) ofInt).f25320a : new j$.util.U(ofInt);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f25319a.characteristics();
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.Spliterator.OfInt ofInt = this.f25319a;
        if (obj instanceof j$.util.U) {
            obj = ((j$.util.U) obj).f25319a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f25319a.estimateSize();
    }

    @Override // j$.util.c0
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25319a.forEachRemaining((java.util.Spliterator.OfInt) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25319a.forEachRemaining((java.util.function.Consumer<? super java.lang.Integer>) consumer);
    }

    @Override // j$.util.W
    public final /* synthetic */ void forEachRemaining(java.util.function.IntConsumer intConsumer) {
        this.f25319a.forEachRemaining(intConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f25319a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f25319a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return this.f25319a.hasCharacteristics(i9);
    }

    public final /* synthetic */ int hashCode() {
        return this.f25319a.hashCode();
    }

    @Override // j$.util.c0
    public final /* synthetic */ boolean tryAdvance(java.lang.Object obj) {
        return this.f25319a.tryAdvance((java.util.Spliterator.OfInt) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(java.util.function.Consumer consumer) {
        return this.f25319a.tryAdvance((java.util.function.Consumer<? super java.lang.Integer>) consumer);
    }

    @Override // j$.util.W
    public final /* synthetic */ boolean tryAdvance(java.util.function.IntConsumer intConsumer) {
        return this.f25319a.tryAdvance(intConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ j$.util.Spliterator trySplit() {
        return j$.util.d0.a(this.f25319a.trySplit());
    }

    @Override // j$.util.W, j$.util.c0, j$.util.Spliterator
    public final /* synthetic */ j$.util.W trySplit() {
        return a(this.f25319a.trySplit());
    }

    @Override // j$.util.c0, j$.util.Spliterator
    public final /* synthetic */ j$.util.c0 trySplit() {
        return j$.util.a0.a(this.f25319a.trySplit());
    }
}
