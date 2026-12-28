package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class b0 implements java.util.Spliterator.OfPrimitive {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j$.util.c0 f25329a;

    public /* synthetic */ b0(j$.util.c0 c0Var) {
        this.f25329a = c0Var;
    }

    public static /* synthetic */ java.util.Spliterator.OfPrimitive a(j$.util.c0 c0Var) {
        if (c0Var == null) {
            return null;
        }
        return c0Var instanceof j$.util.a0 ? ((j$.util.a0) c0Var).f25326a : c0Var instanceof j$.util.T ? j$.util.S.a((j$.util.T) c0Var) : c0Var instanceof j$.util.W ? j$.util.V.a((j$.util.W) c0Var) : c0Var instanceof j$.util.Z ? j$.util.Y.a((j$.util.Z) c0Var) : new j$.util.b0(c0Var);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f25329a.characteristics();
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        j$.util.c0 c0Var = this.f25329a;
        if (obj instanceof j$.util.b0) {
            obj = ((j$.util.b0) obj).f25329a;
        }
        return c0Var.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f25329a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(java.lang.Object obj) {
        this.f25329a.forEachRemaining(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25329a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f25329a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f25329a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return this.f25329a.hasCharacteristics(i9);
    }

    public final /* synthetic */ int hashCode() {
        return this.f25329a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(java.lang.Object obj) {
        return this.f25329a.tryAdvance(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(java.util.function.Consumer consumer) {
        return this.f25329a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ java.util.Spliterator.OfPrimitive trySplit() {
        return a(this.f25329a.trySplit());
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ java.util.Spliterator trySplit() {
        return j$.util.Spliterator.Wrapper.convert(this.f25329a.trySplit());
    }
}
