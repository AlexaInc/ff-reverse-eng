package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class g0 implements j$.util.N, java.util.function.LongConsumer, j$.util.InterfaceC2286x {

    /* renamed from: a, reason: collision with root package name */
    public boolean f25433a = false;

    /* renamed from: b, reason: collision with root package name */
    public long f25434b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.Z f25435c;

    public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer) {
        return j$.util.function.a.e(this, longConsumer);
    }

    @Override // j$.util.O
    public final void forEachRemaining(java.util.function.LongConsumer longConsumer) {
        j$.util.Objects.requireNonNull(longConsumer);
        while (hasNext()) {
            longConsumer.accept(nextLong());
        }
    }

    @Override // java.util.Iterator
    public final java.lang.Long next() {
        if (j$.util.s0.f25479a) {
            j$.util.s0.a(j$.util.g0.class, "{0} calling PrimitiveIterator.OfLong.nextLong()");
            throw null;
        }
        return java.lang.Long.valueOf(nextLong());
    }

    @Override // j$.util.N, java.util.Iterator, j$.util.InterfaceC2286x
    public final void forEachRemaining(java.util.function.Consumer consumer) {
        if (consumer instanceof java.util.function.LongConsumer) {
            forEachRemaining((java.util.function.LongConsumer) consumer);
            return;
        }
        j$.util.Objects.requireNonNull(consumer);
        if (j$.util.s0.f25479a) {
            j$.util.s0.a(j$.util.g0.class, "{0} calling PrimitiveIterator.OfLong.forEachRemainingLong(action::accept)");
            throw null;
        }
        j$.util.Objects.requireNonNull(consumer);
        forEachRemaining((java.util.function.LongConsumer) new j$.util.K(consumer, 0));
    }

    public g0(j$.util.Z z9) {
        this.f25435c = z9;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j9) {
        this.f25433a = true;
        this.f25434b = j9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f25433a) {
            this.f25435c.tryAdvance((java.util.function.LongConsumer) this);
        }
        return this.f25433a;
    }

    @Override // j$.util.N
    public final long nextLong() {
        if (!this.f25433a && !hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        this.f25433a = false;
        return this.f25434b;
    }
}
