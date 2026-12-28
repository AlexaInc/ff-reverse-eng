package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class S extends j$.util.stream.AbstractC2162b2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25619b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.AbstractC2154a f25620c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, int i9) {
        super(interfaceC2192h2);
        this.f25619b = i9;
        this.f25620c = abstractC2154a;
    }

    @Override // j$.util.stream.AbstractC2162b2, j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        switch (this.f25619b) {
            case 5:
                this.f25714a.l(-1L);
                break;
            default:
                super.l(j9);
                break;
        }
    }

    @Override // j$.util.stream.InterfaceC2182f2, j$.util.stream.InterfaceC2192h2
    public final void accept(int i9) {
        switch (this.f25619b) {
            case 0:
                this.f25714a.accept((j$.util.stream.InterfaceC2192h2) ((java.util.function.IntFunction) ((j$.util.stream.C2229p) this.f25620c).f25803n).apply(i9));
                return;
            case 1:
                ((java.util.function.IntConsumer) ((j$.util.stream.T) this.f25620c).f25630n).accept(i9);
                this.f25714a.accept(i9);
                return;
            case 2:
                ((j$.util.stream.r) this.f25620c).getClass();
                java.util.function.IntUnaryOperator intUnaryOperator = null;
                intUnaryOperator.applyAsInt(i9);
                throw null;
            case 3:
                ((j$.util.stream.C2243s) this.f25620c).getClass();
                java.util.function.IntToLongFunction intToLongFunction = null;
                intToLongFunction.applyAsLong(i9);
                throw null;
            case 4:
                ((j$.util.stream.C2234q) this.f25620c).getClass();
                java.util.function.IntToDoubleFunction intToDoubleFunction = null;
                intToDoubleFunction.applyAsDouble(i9);
                throw null;
            default:
                ((j$.util.stream.r) this.f25620c).getClass();
                java.util.function.IntPredicate intPredicate = null;
                intPredicate.test(i9);
                throw null;
        }
    }
}
