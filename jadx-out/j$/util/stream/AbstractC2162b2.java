package j$.util.stream;

/* renamed from: j$.util.stream.b2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2162b2 implements j$.util.stream.InterfaceC2182f2 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.InterfaceC2192h2 f25714a;

    @Override // j$.util.stream.InterfaceC2192h2, j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d9) {
        j$.util.stream.AbstractC2245s1.a();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ void accept(long j9) {
        j$.util.stream.AbstractC2245s1.l();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(java.lang.Object obj) {
        m((java.lang.Integer) obj);
    }

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        return j$.util.function.a.d(this, intConsumer);
    }

    @Override // j$.util.stream.InterfaceC2182f2
    public final /* synthetic */ void m(java.lang.Integer num) {
        j$.util.stream.AbstractC2245s1.g(this, num);
    }

    public AbstractC2162b2(j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        this.f25714a = (j$.util.stream.InterfaceC2192h2) j$.util.Objects.requireNonNull(interfaceC2192h2);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        this.f25714a.l(j9);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void k() {
        this.f25714a.k();
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public boolean n() {
        return this.f25714a.n();
    }
}
