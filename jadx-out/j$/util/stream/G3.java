package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class G3 extends j$.util.stream.AbstractC2162b2 {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25539b;

    public G3(j$.util.stream.A2 a22, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        super(interfaceC2192h2);
        this.f25539b = true;
    }

    @Override // j$.util.stream.AbstractC2162b2, j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        this.f25714a.l(-1L);
    }

    @Override // j$.util.stream.InterfaceC2182f2, j$.util.stream.InterfaceC2192h2
    public final void accept(int i9) {
        if (this.f25539b) {
            java.util.function.IntPredicate intPredicate = null;
            intPredicate.test(i9);
            throw null;
        }
    }

    @Override // j$.util.stream.AbstractC2162b2, j$.util.stream.InterfaceC2192h2
    public final boolean n() {
        return !this.f25539b || this.f25714a.n();
    }
}
