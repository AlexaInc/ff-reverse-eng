package j$.util.stream;

/* renamed from: j$.util.stream.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2215m0 extends j$.util.stream.AbstractC2230p0 implements j$.util.stream.InterfaceC2182f2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(java.lang.Object obj) {
        m((java.lang.Integer) obj);
    }

    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        return j$.util.function.a.d(this, intConsumer);
    }

    @Override // j$.util.stream.InterfaceC2182f2
    public final /* synthetic */ void m(java.lang.Integer num) {
        j$.util.stream.AbstractC2245s1.g(this, num);
    }

    @Override // j$.util.stream.AbstractC2230p0, j$.util.stream.InterfaceC2192h2
    public final void accept(int i9) {
        if (this.f25804a) {
            return;
        }
        java.util.function.IntPredicate intPredicate = null;
        intPredicate.test(i9);
        throw null;
    }
}
