package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class J3 extends j$.util.stream.AbstractC2167c2 {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25570b;

    public J3(j$.util.stream.B2 b22, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        super(interfaceC2192h2);
        this.f25570b = true;
    }

    @Override // j$.util.stream.AbstractC2167c2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        this.f25723a.l(-1L);
    }

    @Override // j$.util.stream.InterfaceC2187g2, j$.util.stream.InterfaceC2192h2
    public final void accept(long j9) {
        if (this.f25570b) {
            java.util.function.LongPredicate longPredicate = null;
            longPredicate.test(j9);
            throw null;
        }
    }

    @Override // j$.util.stream.AbstractC2167c2, j$.util.stream.InterfaceC2192h2
    public final boolean n() {
        return !this.f25570b || this.f25723a.n();
    }
}
