package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class N3 extends j$.util.stream.AbstractC2157a2 implements j$.util.stream.Q3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.O3 f25588b;

    @Override // j$.util.stream.Q3
    public final long f() {
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N3(j$.util.stream.O3 o32, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, boolean z9) {
        super(interfaceC2192h2);
        this.f25588b = o32;
    }

    @Override // j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final void accept(double d9) {
        this.f25588b.getClass();
        java.util.function.DoublePredicate doublePredicate = null;
        doublePredicate.test(d9);
        throw null;
    }
}
