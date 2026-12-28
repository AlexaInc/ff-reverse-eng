package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class L3 extends j$.util.stream.AbstractC2180f0 implements j$.util.stream.P3 {
    @Override // j$.util.stream.AbstractC2154a
    public final j$.util.Spliterator L(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        return j$.util.stream.U2.ORDERED.r(abstractC2154a.f25702f) ? K(abstractC2154a, spliterator, new j$.util.stream.Z(19)).spliterator() : new j$.util.stream.V3((j$.util.Z) abstractC2154a.T(spliterator), 0);
    }

    @Override // j$.util.stream.AbstractC2154a
    public final j$.util.stream.D0 K(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator, java.util.function.IntFunction intFunction) {
        return (j$.util.stream.D0) new j$.util.stream.R3(this, abstractC2154a, spliterator, intFunction).invoke();
    }

    @Override // j$.util.stream.AbstractC2154a
    public final j$.util.stream.InterfaceC2192h2 N(int i9, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        return new j$.util.stream.K3(this, interfaceC2192h2, false);
    }

    @Override // j$.util.stream.P3
    public final j$.util.stream.Q3 k(j$.util.stream.InterfaceC2259v0 interfaceC2259v0, boolean z9) {
        return new j$.util.stream.K3(this, interfaceC2259v0, z9);
    }
}
