package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class e0 implements java.util.Iterator, java.util.function.Consumer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f25410a = false;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.Object f25411b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.Spliterator f25412c;

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public e0(j$.util.Spliterator spliterator) {
        this.f25412c = spliterator;
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        this.f25410a = true;
        this.f25411b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f25410a) {
            this.f25412c.tryAdvance(this);
        }
        return this.f25410a;
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        if (!this.f25410a && !hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        this.f25410a = false;
        return this.f25411b;
    }
}
