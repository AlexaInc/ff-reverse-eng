package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class A2 extends j$.util.stream.X {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f25484m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A2(j$.util.stream.AbstractC2154a abstractC2154a, int i9, int i10) {
        super(abstractC2154a, i9, 0);
        this.f25484m = i10;
    }

    @Override // j$.util.stream.AbstractC2154a
    public j$.util.Spliterator L(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        switch (this.f25484m) {
            case 1:
                return j$.util.stream.U2.ORDERED.r(abstractC2154a.f25702f) ? K(abstractC2154a, spliterator, new j$.util.stream.Z(16)).spliterator() : new j$.util.stream.U3((j$.util.W) abstractC2154a.T(spliterator), 1);
            default:
                return super.L(abstractC2154a, spliterator);
        }
    }

    @Override // j$.util.stream.AbstractC2154a
    public final j$.util.stream.D0 K(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator, java.util.function.IntFunction intFunction) {
        switch (this.f25484m) {
            case 0:
                if (j$.util.stream.U2.SORTED.r(abstractC2154a.f25702f)) {
                    return abstractC2154a.C(spliterator, false, intFunction);
                }
                int[] iArr = (int[]) ((j$.util.stream.InterfaceC2279z0) abstractC2154a.C(spliterator, true, intFunction)).d();
                java.util.Arrays.sort(iArr);
                return new j$.util.stream.Y0(iArr);
            default:
                return (j$.util.stream.D0) new j$.util.stream.S3(this, abstractC2154a, spliterator, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.AbstractC2154a
    public final j$.util.stream.InterfaceC2192h2 N(int i9, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        switch (this.f25484m) {
            case 0:
                j$.util.Objects.requireNonNull(interfaceC2192h2);
                if (j$.util.stream.U2.SORTED.r(i9)) {
                    return interfaceC2192h2;
                }
                return j$.util.stream.U2.SIZED.r(i9) ? new j$.util.stream.F2(interfaceC2192h2) : new j$.util.stream.C2271x2(interfaceC2192h2);
            default:
                return new j$.util.stream.G3(this, interfaceC2192h2);
        }
    }
}
