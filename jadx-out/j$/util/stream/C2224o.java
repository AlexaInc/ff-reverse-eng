package j$.util.stream;

/* renamed from: j$.util.stream.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2224o extends j$.util.stream.AbstractC2157a2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25790b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.AbstractC2154a f25791c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2224o(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, int i9) {
        super(interfaceC2192h2);
        this.f25790b = i9;
        this.f25791c = abstractC2154a;
    }

    @Override // j$.util.stream.AbstractC2157a2, j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        switch (this.f25790b) {
            case 4:
                this.f25710a.l(-1L);
                break;
            default:
                super.l(j9);
                break;
        }
    }

    @Override // j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final void accept(double d9) {
        switch (this.f25790b) {
            case 0:
                this.f25710a.accept((j$.util.stream.InterfaceC2192h2) ((java.util.function.DoubleFunction) ((j$.util.stream.C2229p) this.f25791c).f25803n).apply(d9));
                return;
            case 1:
                ((j$.util.stream.C2234q) this.f25791c).getClass();
                java.util.function.DoubleUnaryOperator doubleUnaryOperator = null;
                doubleUnaryOperator.applyAsDouble(d9);
                throw null;
            case 2:
                ((j$.util.stream.r) this.f25791c).getClass();
                java.util.function.DoubleToIntFunction doubleToIntFunction = null;
                doubleToIntFunction.applyAsInt(d9);
                throw null;
            case 3:
                ((j$.util.stream.C2243s) this.f25791c).getClass();
                java.util.function.DoubleToLongFunction doubleToLongFunction = null;
                doubleToLongFunction.applyAsLong(d9);
                throw null;
            case 4:
                ((j$.util.stream.C2234q) this.f25791c).getClass();
                java.util.function.DoublePredicate doublePredicate = null;
                doublePredicate.test(d9);
                throw null;
            default:
                ((java.util.function.DoubleConsumer) ((j$.util.stream.C2253u) this.f25791c).f25849n).accept(d9);
                this.f25710a.accept(d9);
                return;
        }
    }
}
