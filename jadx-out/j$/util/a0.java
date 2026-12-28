package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class a0 implements j$.util.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Spliterator.OfPrimitive f25326a;

    public /* synthetic */ a0(java.util.Spliterator.OfPrimitive ofPrimitive) {
        this.f25326a = ofPrimitive;
    }

    public static /* synthetic */ j$.util.c0 a(java.util.Spliterator.OfPrimitive ofPrimitive) {
        if (ofPrimitive == null) {
            return null;
        }
        return ofPrimitive instanceof j$.util.b0 ? ((j$.util.b0) ofPrimitive).f25329a : ofPrimitive instanceof java.util.Spliterator.OfDouble ? j$.util.Q.a((java.util.Spliterator.OfDouble) ofPrimitive) : ofPrimitive instanceof java.util.Spliterator.OfInt ? j$.util.U.a((java.util.Spliterator.OfInt) ofPrimitive) : ofPrimitive instanceof java.util.Spliterator.OfLong ? j$.util.X.a((java.util.Spliterator.OfLong) ofPrimitive) : new j$.util.a0(ofPrimitive);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f25326a.characteristics();
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.Spliterator.OfPrimitive ofPrimitive = this.f25326a;
        if (obj instanceof j$.util.a0) {
            obj = ((j$.util.a0) obj).f25326a;
        }
        return ofPrimitive.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f25326a.estimateSize();
    }

    @Override // j$.util.c0
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25326a.forEachRemaining((java.util.Spliterator.OfPrimitive) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25326a.forEachRemaining(consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f25326a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f25326a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return this.f25326a.hasCharacteristics(i9);
    }

    public final /* synthetic */ int hashCode() {
        return this.f25326a.hashCode();
    }

    @Override // j$.util.c0
    public final /* synthetic */ boolean tryAdvance(java.lang.Object obj) {
        return this.f25326a.tryAdvance((java.util.Spliterator.OfPrimitive) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(java.util.function.Consumer consumer) {
        return this.f25326a.tryAdvance(consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ j$.util.Spliterator trySplit() {
        return j$.util.d0.a(this.f25326a.trySplit());
    }

    @Override // j$.util.c0, j$.util.Spliterator
    public final /* synthetic */ j$.util.c0 trySplit() {
        return a(this.f25326a.trySplit());
    }
}
