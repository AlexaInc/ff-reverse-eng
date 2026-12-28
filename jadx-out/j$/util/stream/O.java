package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class O implements j$.util.stream.A3, j$.util.stream.B3 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25589a;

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
    public final /* synthetic */ void l(long j9) {
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ boolean n() {
        return false;
    }

    public O(boolean z9) {
        this.f25589a = z9;
    }

    @Override // j$.util.stream.A3
    public final int d() {
        if (this.f25589a) {
            return 0;
        }
        return j$.util.stream.U2.f25649r;
    }

    public final void e(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        if (this.f25589a) {
            new j$.util.stream.P(abstractC2154a, spliterator, this).invoke();
        } else {
            new j$.util.stream.Q(abstractC2154a, spliterator, abstractC2154a.S(this)).invoke();
        }
    }
}
