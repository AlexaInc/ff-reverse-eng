package j$.util.stream;

/* renamed from: j$.util.stream.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2155a0 extends j$.util.stream.AbstractC2167c2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25708b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.AbstractC2154a f25709c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2155a0(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, int i9) {
        super(interfaceC2192h2);
        this.f25708b = i9;
        this.f25709c = abstractC2154a;
    }

    @Override // j$.util.stream.AbstractC2167c2, j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        switch (this.f25708b) {
            case 4:
                this.f25723a.l(-1L);
                break;
            default:
                super.l(j9);
                break;
        }
    }

    @Override // j$.util.stream.InterfaceC2187g2, j$.util.stream.InterfaceC2192h2
    public final void accept(long j9) {
        switch (this.f25708b) {
            case 0:
                this.f25723a.accept((j$.util.stream.InterfaceC2192h2) ((java.util.function.LongFunction) ((j$.util.stream.C2229p) this.f25709c).f25803n).apply(j9));
                return;
            case 1:
                ((j$.util.stream.C2243s) this.f25709c).getClass();
                java.util.function.LongUnaryOperator longUnaryOperator = null;
                longUnaryOperator.applyAsLong(j9);
                throw null;
            case 2:
                ((j$.util.stream.r) this.f25709c).getClass();
                java.util.function.LongToIntFunction longToIntFunction = null;
                longToIntFunction.applyAsInt(j9);
                throw null;
            case 3:
                ((j$.util.stream.C2234q) this.f25709c).getClass();
                java.util.function.LongToDoubleFunction longToDoubleFunction = null;
                longToDoubleFunction.applyAsDouble(j9);
                throw null;
            case 4:
                ((j$.util.stream.C2243s) this.f25709c).getClass();
                java.util.function.LongPredicate longPredicate = null;
                longPredicate.test(j9);
                throw null;
            default:
                ((java.util.function.LongConsumer) ((j$.util.stream.C2170d0) this.f25709c).f25733n).accept(j9);
                this.f25723a.accept(j9);
                return;
        }
    }
}
