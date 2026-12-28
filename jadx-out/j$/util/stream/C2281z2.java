package j$.util.stream;

/* renamed from: j$.util.stream.z2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2281z2 extends j$.util.stream.AbstractC2263w {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f25886m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2281z2(j$.util.stream.AbstractC2154a abstractC2154a, int i9, int i10) {
        super(abstractC2154a, i9, 0);
        this.f25886m = i10;
    }

    @Override // j$.util.stream.AbstractC2154a
    public j$.util.Spliterator L(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        switch (this.f25886m) {
            case 1:
                return j$.util.stream.U2.ORDERED.r(abstractC2154a.f25702f) ? K(abstractC2154a, spliterator, new j$.util.stream.Z(20)).spliterator() : new j$.util.stream.T3((j$.util.T) abstractC2154a.T(spliterator), 1);
            default:
                return super.L(abstractC2154a, spliterator);
        }
    }

    @Override // j$.util.stream.AbstractC2154a
    public final j$.util.stream.D0 K(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator, java.util.function.IntFunction intFunction) {
        switch (this.f25886m) {
            case 0:
                if (j$.util.stream.U2.SORTED.r(abstractC2154a.f25702f)) {
                    return abstractC2154a.C(spliterator, false, intFunction);
                }
                double[] dArr = (double[]) ((j$.util.stream.InterfaceC2269x0) abstractC2154a.C(spliterator, true, intFunction)).d();
                java.util.Arrays.sort(dArr);
                return new j$.util.stream.P0(dArr);
            default:
                return (j$.util.stream.D0) new j$.util.stream.S3(this, abstractC2154a, spliterator, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.AbstractC2154a
    public final j$.util.stream.InterfaceC2192h2 N(int i9, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        switch (this.f25886m) {
            case 0:
                j$.util.Objects.requireNonNull(interfaceC2192h2);
                if (j$.util.stream.U2.SORTED.r(i9)) {
                    return interfaceC2192h2;
                }
                return j$.util.stream.U2.SIZED.r(i9) ? new j$.util.stream.E2(interfaceC2192h2) : new j$.util.stream.C2266w2(interfaceC2192h2);
            default:
                return new j$.util.stream.M3(this, interfaceC2192h2);
        }
    }
}
