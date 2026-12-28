package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class d0 implements j$.util.Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Spliterator f25409a;

    public /* synthetic */ d0(java.util.Spliterator spliterator) {
        this.f25409a = spliterator;
    }

    public static /* synthetic */ j$.util.Spliterator a(java.util.Spliterator spliterator) {
        if (spliterator == null) {
            return null;
        }
        return spliterator instanceof j$.util.Spliterator.Wrapper ? j$.util.Spliterator.this : spliterator instanceof java.util.Spliterator.OfPrimitive ? j$.util.a0.a((java.util.Spliterator.OfPrimitive) spliterator) : new j$.util.d0(spliterator);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f25409a.characteristics();
    }

    public final /* synthetic */ boolean equals(java.lang.Object obj) {
        java.util.Spliterator spliterator = this.f25409a;
        if (obj instanceof j$.util.d0) {
            obj = ((j$.util.d0) obj).f25409a;
        }
        return spliterator.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f25409a.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(java.util.function.Consumer consumer) {
        this.f25409a.forEachRemaining(consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f25409a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f25409a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return this.f25409a.hasCharacteristics(i9);
    }

    public final /* synthetic */ int hashCode() {
        return this.f25409a.hashCode();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(java.util.function.Consumer consumer) {
        return this.f25409a.tryAdvance(consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ j$.util.Spliterator trySplit() {
        return a(this.f25409a.trySplit());
    }
}
