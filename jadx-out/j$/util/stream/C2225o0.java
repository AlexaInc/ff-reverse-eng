package j$.util.stream;

/* renamed from: j$.util.stream.o0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2225o0 extends j$.util.stream.AbstractC2230p0 implements j$.util.stream.InterfaceC2177e2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(java.lang.Object obj) {
        p((java.lang.Double) obj);
    }

    public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer) {
        return j$.util.function.a.c(this, doubleConsumer);
    }

    @Override // j$.util.stream.InterfaceC2177e2
    public final /* synthetic */ void p(java.lang.Double d9) {
        j$.util.stream.AbstractC2245s1.e(this, d9);
    }

    @Override // j$.util.stream.AbstractC2230p0, j$.util.stream.InterfaceC2192h2, j$.util.stream.InterfaceC2177e2, java.util.function.DoubleConsumer
    public final void accept(double d9) {
        if (this.f25804a) {
            return;
        }
        java.util.function.DoublePredicate doublePredicate = null;
        doublePredicate.test(d9);
        throw null;
    }
}
