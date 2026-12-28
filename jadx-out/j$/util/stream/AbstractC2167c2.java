package j$.util.stream;

/* renamed from: j$.util.stream.c2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2167c2 implements j$.util.stream.InterfaceC2187g2 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.InterfaceC2192h2 f25723a;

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

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(java.lang.Object obj) {
        j((java.lang.Long) obj);
    }

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer) {
        return j$.util.function.a.e(this, longConsumer);
    }

    @Override // j$.util.stream.InterfaceC2187g2
    public final /* synthetic */ void j(java.lang.Long l9) {
        j$.util.stream.AbstractC2245s1.i(this, l9);
    }

    public AbstractC2167c2(j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        this.f25723a = (j$.util.stream.InterfaceC2192h2) j$.util.Objects.requireNonNull(interfaceC2192h2);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        this.f25723a.l(j9);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public void k() {
        this.f25723a.k();
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public boolean n() {
        return this.f25723a.n();
    }
}
