package j$.util.function;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract /* synthetic */ class a {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.c] */
    public static j$.util.function.c c(final java.util.function.DoubleConsumer doubleConsumer, final java.util.function.DoubleConsumer doubleConsumer2) {
        j$.util.Objects.requireNonNull(doubleConsumer2);
        return new java.util.function.DoubleConsumer() { // from class: j$.util.function.c
            public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer3) {
                return j$.util.function.a.c(this, doubleConsumer3);
            }

            @Override // java.util.function.DoubleConsumer
            public final void accept(double d9) {
                java.util.function.DoubleConsumer.this.accept(d9);
                doubleConsumer2.accept(d9);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.e] */
    public static j$.util.function.e d(final java.util.function.IntConsumer intConsumer, final java.util.function.IntConsumer intConsumer2) {
        j$.util.Objects.requireNonNull(intConsumer2);
        return new java.util.function.IntConsumer() { // from class: j$.util.function.e
            public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer3) {
                return j$.util.function.a.d(this, intConsumer3);
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i9) {
                java.util.function.IntConsumer.this.accept(i9);
                intConsumer2.accept(i9);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.f] */
    public static j$.util.function.f e(final java.util.function.LongConsumer longConsumer, final java.util.function.LongConsumer longConsumer2) {
        j$.util.Objects.requireNonNull(longConsumer2);
        return new java.util.function.LongConsumer() { // from class: j$.util.function.f
            public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer3) {
                return j$.util.function.a.e(this, longConsumer3);
            }

            @Override // java.util.function.LongConsumer
            public final void accept(long j9) {
                java.util.function.LongConsumer.this.accept(j9);
                longConsumer2.accept(j9);
            }
        };
    }

    public static j$.util.function.g a(java.util.function.Predicate predicate, java.util.function.Predicate predicate2) {
        j$.util.Objects.requireNonNull(predicate2);
        return new j$.util.function.g(predicate, predicate2, 0);
    }

    public static j$.util.concurrent.t b(java.util.function.BiFunction biFunction, java.util.function.Function function) {
        j$.util.Objects.requireNonNull(function);
        return new j$.util.concurrent.t(biFunction, function);
    }

    public static j$.util.function.g f(java.util.function.Predicate predicate, java.util.function.Predicate predicate2) {
        j$.util.Objects.requireNonNull(predicate2);
        return new j$.util.function.g(predicate, predicate2, 1);
    }
}
