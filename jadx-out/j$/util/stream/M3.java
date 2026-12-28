package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class M3 extends j$.util.stream.AbstractC2157a2 {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25585b;

    public M3(j$.util.stream.C2281z2 c2281z2, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        super(interfaceC2192h2);
        this.f25585b = true;
    }

    @Override // j$.util.stream.AbstractC2157a2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        this.f25710a.l(-1L);
    }

    @Override // j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final void accept(double d9) {
        if (this.f25585b) {
            java.util.function.DoublePredicate doublePredicate = null;
            doublePredicate.test(d9);
            throw null;
        }
    }

    @Override // j$.util.stream.AbstractC2157a2, j$.util.stream.InterfaceC2192h2
    public final boolean n() {
        return !this.f25585b || this.f25710a.n();
    }
}
