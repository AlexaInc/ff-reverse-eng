package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class h0 implements j$.util.F, java.util.function.DoubleConsumer, j$.util.InterfaceC2286x {

    /* renamed from: a, reason: collision with root package name */
    public boolean f25441a = false;

    /* renamed from: b, reason: collision with root package name */
    public double f25442b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.T f25443c;

    public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer) {
        return j$.util.function.a.c(this, doubleConsumer);
    }

    @Override // j$.util.O
    public final void forEachRemaining(java.util.function.DoubleConsumer doubleConsumer) {
        j$.util.Objects.requireNonNull(doubleConsumer);
        while (hasNext()) {
            doubleConsumer.accept(nextDouble());
        }
    }

    @Override // java.util.Iterator
    public final java.lang.Double next() {
        if (j$.util.s0.f25479a) {
            j$.util.s0.a(j$.util.h0.class, "{0} calling PrimitiveIterator.OfDouble.nextLong()");
            throw null;
        }
        return java.lang.Double.valueOf(nextDouble());
    }

    @Override // j$.util.F, java.util.Iterator, j$.util.InterfaceC2286x
    public final void forEachRemaining(java.util.function.Consumer consumer) {
        if (consumer instanceof java.util.function.DoubleConsumer) {
            forEachRemaining((java.util.function.DoubleConsumer) consumer);
            return;
        }
        j$.util.Objects.requireNonNull(consumer);
        if (j$.util.s0.f25479a) {
            j$.util.s0.a(j$.util.h0.class, "{0} calling PrimitiveIterator.OfDouble.forEachRemainingDouble(action::accept)");
            throw null;
        }
        j$.util.Objects.requireNonNull(consumer);
        forEachRemaining((java.util.function.DoubleConsumer) new j$.util.C(consumer, 0));
    }

    public h0(j$.util.T t9) {
        this.f25443c = t9;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d9) {
        this.f25441a = true;
        this.f25442b = d9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f25441a) {
            this.f25443c.tryAdvance((java.util.function.DoubleConsumer) this);
        }
        return this.f25441a;
    }

    @Override // j$.util.F
    public final double nextDouble() {
        if (!this.f25441a && !hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        this.f25441a = false;
        return this.f25442b;
    }
}
