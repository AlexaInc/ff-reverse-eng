package j$.util.stream;

/* renamed from: j$.util.stream.p0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2230p0 implements j$.util.stream.InterfaceC2192h2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f25804a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f25805b;

    @Override // j$.util.stream.InterfaceC2192h2, j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public /* synthetic */ void accept(double d9) {
        j$.util.stream.AbstractC2245s1.a();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public /* synthetic */ void accept(int i9) {
        j$.util.stream.AbstractC2245s1.k();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public /* synthetic */ void accept(long j9) {
        j$.util.stream.AbstractC2245s1.l();
        throw null;
    }

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ void l(long j9) {
    }

    public AbstractC2230p0(j$.util.stream.EnumC2235q0 enumC2235q0) {
        this.f25805b = !enumC2235q0.f25816b;
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final boolean n() {
        return this.f25804a;
    }
}
