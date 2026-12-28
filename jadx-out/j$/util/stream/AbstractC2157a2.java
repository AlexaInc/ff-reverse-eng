package j$.util.stream;

/* renamed from: j$.util.stream.a2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2157a2 implements j$.util.stream.InterfaceC2177e2 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.InterfaceC2192h2 f25710a;

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ void accept(int i9) {
        j$.util.stream.AbstractC2245s1.k();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ void accept(long j9) {
        j$.util.stream.AbstractC2245s1.l();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(java.lang.Object obj) {
        p((java.lang.Double) obj);
    }

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer) {
        return j$.util.function.a.c(this, doubleConsumer);
    }

    @Override // j$.util.stream.InterfaceC2177e2
    public final /* synthetic */ void p(java.lang.Double d9) {
        j$.util.stream.AbstractC2245s1.e(this, d9);
    }

    public AbstractC2157a2(j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        this.f25710a = (j$.util.stream.InterfaceC2192h2) j$.util.Objects.requireNonNull(interfaceC2192h2);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        this.f25710a.l(j9);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void k() {
        this.f25710a.k();
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public boolean n() {
        return this.f25710a.n();
    }
}
