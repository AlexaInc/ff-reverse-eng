package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class H3 extends j$.util.stream.AbstractC2162b2 implements j$.util.stream.Q3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.I3 f25548b;

    @Override // j$.util.stream.Q3
    public final long f() {
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H3(j$.util.stream.I3 i32, j$.util.stream.InterfaceC2192h2 interfaceC2192h2, boolean z9) {
        super(interfaceC2192h2);
        this.f25548b = i32;
    }

    @Override // j$.util.stream.InterfaceC2182f2, j$.util.stream.InterfaceC2192h2
    public final void accept(int i9) {
        this.f25548b.getClass();
        java.util.function.IntPredicate intPredicate = null;
        intPredicate.test(i9);
        throw null;
    }
}
