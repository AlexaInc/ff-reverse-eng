package j$.util;

/* renamed from: j$.util.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2152q implements j$.util.Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.Spliterator f25469a;

    public C2152q(j$.util.Spliterator spliterator) {
        this.f25469a = spliterator;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(java.util.function.Consumer consumer) {
        j$.util.Objects.requireNonNull(consumer);
        return this.f25469a.tryAdvance(new j$.util.C2150o(0, consumer));
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(java.util.function.Consumer consumer) {
        j$.util.Objects.requireNonNull(consumer);
        this.f25469a.forEachRemaining(new j$.util.C2150o(0, consumer));
    }

    @Override // j$.util.Spliterator
    public final j$.util.Spliterator trySplit() {
        j$.util.Spliterator trySplit = this.f25469a.trySplit();
        if (trySplit == null) {
            return null;
        }
        return new j$.util.C2152q(trySplit);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f25469a.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return this.f25469a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f25469a.characteristics();
    }

    @Override // j$.util.Spliterator
    public final boolean hasCharacteristics(int i9) {
        return this.f25469a.hasCharacteristics(i9);
    }

    @Override // j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        return this.f25469a.getComparator();
    }
}
