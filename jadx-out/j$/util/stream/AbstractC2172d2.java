package j$.util.stream;

/* renamed from: j$.util.stream.d2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2172d2 implements j$.util.stream.InterfaceC2192h2 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.InterfaceC2192h2 f25734a;

    @Override // j$.util.stream.InterfaceC2192h2, j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d9) {
        j$.util.stream.AbstractC2245s1.a();
        throw null;
    }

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

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public AbstractC2172d2(j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        this.f25734a = (j$.util.stream.InterfaceC2192h2) j$.util.Objects.requireNonNull(interfaceC2192h2);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        this.f25734a.l(j9);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void k() {
        this.f25734a.k();
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public boolean n() {
        return this.f25734a.n();
    }
}
