package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class T1 extends j$.util.stream.O1 implements j$.util.stream.N1 {

    /* renamed from: b, reason: collision with root package name */
    public long f25631b;

    public /* synthetic */ void accept(double d9) {
        j$.util.stream.AbstractC2245s1.a();
        throw null;
    }

    public /* synthetic */ void accept(int i9) {
        j$.util.stream.AbstractC2245s1.k();
        throw null;
    }

    public /* synthetic */ void accept(long j9) {
        j$.util.stream.AbstractC2245s1.l();
        throw null;
    }

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ boolean n() {
        return false;
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        this.f25631b = 0L;
    }
}
