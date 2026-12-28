package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class N extends j$.util.stream.O {

    /* renamed from: b, reason: collision with root package name */
    public final java.util.function.Consumer f25586b;

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ java.lang.Object get() {
        return null;
    }

    @Override // j$.util.stream.A3
    public final java.lang.Object b(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        abstractC2154a.R(spliterator, this);
        return null;
    }

    @Override // j$.util.stream.A3
    public final /* bridge */ /* synthetic */ java.lang.Object c(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        e(abstractC2154a, spliterator);
        return null;
    }

    public N(java.util.function.Consumer consumer, boolean z9) {
        super(z9);
        this.f25586b = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        this.f25586b.accept(obj);
    }
}
