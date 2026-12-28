package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class f0 implements j$.util.J, java.util.function.IntConsumer, j$.util.InterfaceC2286x {

    /* renamed from: a, reason: collision with root package name */
    public boolean f25415a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f25416b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.W f25417c;

    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        return j$.util.function.a.d(this, intConsumer);
    }

    @Override // j$.util.O
    public final void forEachRemaining(java.util.function.IntConsumer intConsumer) {
        j$.util.Objects.requireNonNull(intConsumer);
        while (hasNext()) {
            intConsumer.accept(nextInt());
        }
    }

    @Override // java.util.Iterator
    public final java.lang.Integer next() {
        if (j$.util.s0.f25479a) {
            j$.util.s0.a(j$.util.f0.class, "{0} calling PrimitiveIterator.OfInt.nextInt()");
            throw null;
        }
        return java.lang.Integer.valueOf(nextInt());
    }

    @Override // j$.util.J, java.util.Iterator, j$.util.InterfaceC2286x
    public final void forEachRemaining(java.util.function.Consumer consumer) {
        if (consumer instanceof java.util.function.IntConsumer) {
            forEachRemaining((java.util.function.IntConsumer) consumer);
            return;
        }
        j$.util.Objects.requireNonNull(consumer);
        if (j$.util.s0.f25479a) {
            j$.util.s0.a(j$.util.f0.class, "{0} calling PrimitiveIterator.OfInt.forEachRemainingInt(action::accept)");
            throw null;
        }
        j$.util.Objects.requireNonNull(consumer);
        forEachRemaining((java.util.function.IntConsumer) new j$.util.G(consumer, 0));
    }

    public f0(j$.util.W w9) {
        this.f25417c = w9;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i9) {
        this.f25415a = true;
        this.f25416b = i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f25415a) {
            this.f25417c.tryAdvance((java.util.function.IntConsumer) this);
        }
        return this.f25415a;
    }

    @Override // j$.util.J
    public final int nextInt() {
        if (!this.f25415a && !hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        this.f25415a = false;
        return this.f25416b;
    }
}
