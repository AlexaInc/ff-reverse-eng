package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class K3 extends j$.util.stream.AbstractC2167c2 implements j$.util.stream.Q3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.L3 f25575b;

    @Override // j$.util.stream.Q3
    public final long f() {
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K3(j$.util.stream.L3 l32, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, boolean z9) {
        super(interfaceC2192h2);
        this.f25575b = l32;
    }

    @Override // j$.util.stream.InterfaceC2187g2, j$.util.stream.InterfaceC2192h2
    public final void accept(long j9) {
        this.f25575b.getClass();
        java.util.function.LongPredicate longPredicate = null;
        longPredicate.test(j9);
        throw null;
    }
}
