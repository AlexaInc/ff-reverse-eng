package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class Y1 extends j$.util.stream.Z1 {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f25691l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y1(j$.util.stream.AbstractC2154a abstractC2154a, int i9, int i10) {
        super(abstractC2154a, i9);
        this.f25691l = i10;
    }

    @Override // j$.util.stream.AbstractC2154a
    public final boolean M() {
        switch (this.f25691l) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.InterfaceC2184g
    public final j$.util.stream.InterfaceC2184g unordered() {
        switch (this.f25691l) {
            case 0:
                if (!j$.util.stream.U2.ORDERED.r(this.f25702f)) {
                    break;
                } else {
                    break;
                }
            default:
                if (!j$.util.stream.U2.ORDERED.r(this.f25702f)) {
                    break;
                } else {
                    break;
                }
        }
        return new j$.util.stream.W1(this, j$.util.stream.U2.f25649r, 1);
    }
}
