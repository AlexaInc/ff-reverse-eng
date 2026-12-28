package j$.util.stream;

/* renamed from: j$.util.stream.n0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2220n0 extends j$.util.stream.AbstractC2230p0 implements j$.util.stream.InterfaceC2187g2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(java.lang.Object obj) {
        j((java.lang.Long) obj);
    }

    public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer) {
        return j$.util.function.a.e(this, longConsumer);
    }

    @Override // j$.util.stream.InterfaceC2187g2
    public final /* synthetic */ void j(java.lang.Long l9) {
        j$.util.stream.AbstractC2245s1.i(this, l9);
    }

    @Override // j$.util.stream.AbstractC2230p0, j$.util.stream.InterfaceC2192h2
    public final void accept(long j9) {
        if (this.f25804a) {
            return;
        }
        java.util.function.LongPredicate longPredicate = null;
        longPredicate.test(j9);
        throw null;
    }
}
