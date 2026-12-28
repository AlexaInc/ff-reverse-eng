package j$.util.stream;

/* renamed from: j$.util.stream.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2209l extends j$.util.stream.AbstractC2172d2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25774b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.Object f25775c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2209l(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, int i9) {
        super(interfaceC2192h2);
        this.f25774b = i9;
        this.f25775c = abstractC2154a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2209l(j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        super(interfaceC2192h2);
        this.f25774b = 0;
    }

    @Override // j$.util.stream.AbstractC2172d2, j$.util.stream.InterfaceC2192h2
    public void k() {
        switch (this.f25774b) {
            case 0:
                this.f25775c = null;
                this.f25734a.k();
                break;
            default:
                super.k();
                break;
        }
    }

    @Override // j$.util.stream.AbstractC2172d2, j$.util.stream.InterfaceC2192h2
    public void l(long j9) {
        switch (this.f25774b) {
            case 0:
                this.f25775c = new java.util.HashSet();
                this.f25734a.l(-1L);
                break;
            case 1:
            default:
                super.l(j9);
                break;
            case 2:
                this.f25734a.l(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        switch (this.f25774b) {
            case 0:
                if (!((java.util.HashSet) this.f25775c).contains(obj)) {
                    ((java.util.HashSet) this.f25775c).add(obj);
                    this.f25734a.accept((j$.util.stream.InterfaceC2192h2) obj);
                    break;
                }
                break;
            case 1:
                ((java.util.function.Consumer) ((j$.util.stream.C2229p) this.f25775c).f25803n).accept(obj);
                this.f25734a.accept((j$.util.stream.InterfaceC2192h2) obj);
                break;
            case 2:
                if (((java.util.function.Predicate) ((j$.util.stream.C2229p) this.f25775c).f25803n).test(obj)) {
                    this.f25734a.accept((j$.util.stream.InterfaceC2192h2) obj);
                    break;
                }
                break;
            case 3:
                this.f25734a.accept((j$.util.stream.InterfaceC2192h2) ((java.util.function.Function) ((j$.util.stream.C2229p) this.f25775c).f25803n).apply(obj));
                break;
            case 4:
                this.f25734a.accept(((java.util.function.ToIntFunction) ((j$.util.stream.T) this.f25775c).f25630n).applyAsInt(obj));
                break;
            case 5:
                this.f25734a.accept(((java.util.function.ToLongFunction) ((j$.util.stream.C2170d0) this.f25775c).f25733n).applyAsLong(obj));
                break;
            default:
                this.f25734a.accept(((java.util.function.ToDoubleFunction) ((j$.util.stream.C2253u) this.f25775c).f25849n).applyAsDouble(obj));
                break;
        }
    }
}
