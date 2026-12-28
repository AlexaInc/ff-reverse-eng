package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class X implements j$.util.Z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Spliterator.OfLong f25321a;

    public /* synthetic */ X(java.util.Spliterator.OfLong ofLong) {
        this.f25321a = ofLong;
    }

    public static /* synthetic */ j$.util.Z a(java.util.Spliterator.OfLong ofLong) {
        if (ofLong == null) {
            return null;
        }
        return ofLong instanceof j$.util.Y ? ((j$.util.Y) ofLong).f25322a : new j$.util.X(ofLong);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f25321a.characteristics();
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.Spliterator.OfLong ofLong = this.f25321a;
        if (obj instanceof j$.util.X) {
            obj = ((j$.util.X) obj).f25321a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f25321a.estimateSize();
    }

    @Override // j$.util.c0
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25321a.forEachRemaining((java.util.Spliterator.OfLong) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25321a.forEachRemaining((java.util.function.Consumer<? super java.lang.Long>) consumer);
    }

    @Override // j$.util.Z
    public final /* synthetic */ void forEachRemaining(java.util.function.LongConsumer longConsumer) {
        this.f25321a.forEachRemaining(longConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f25321a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f25321a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return this.f25321a.hasCharacteristics(i9);
    }

    public final /* synthetic */ int hashCode() {
        return this.f25321a.hashCode();
    }

    @Override // j$.util.c0
    public final /* synthetic */ boolean tryAdvance(java.lang.Object obj) {
        return this.f25321a.tryAdvance((java.util.Spliterator.OfLong) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(java.util.function.Consumer consumer) {
        return this.f25321a.tryAdvance((java.util.function.Consumer<? super java.lang.Long>) consumer);
    }

    @Override // j$.util.Z
    public final /* synthetic */ boolean tryAdvance(java.util.function.LongConsumer longConsumer) {
        return this.f25321a.tryAdvance(longConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ j$.util.Spliterator trySplit() {
        return j$.util.d0.a(this.f25321a.trySplit());
    }

    @Override // j$.util.Z, j$.util.c0, j$.util.Spliterator
    public final /* synthetic */ j$.util.Z trySplit() {
        return a(this.f25321a.trySplit());
    }

    @Override // j$.util.c0, j$.util.Spliterator
    public final /* synthetic */ j$.util.c0 trySplit() {
        return j$.util.a0.a(this.f25321a.trySplit());
    }
}
