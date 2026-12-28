package J5;

/* loaded from: /home/user/ff_apk/classes3.dex */
class i implements G5.g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1866a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1867b = false;

    /* renamed from: c, reason: collision with root package name */
    private G5.c f1868c;

    /* renamed from: d, reason: collision with root package name */
    private final J5.f f1869d;

    i(J5.f fVar) {
        this.f1869d = fVar;
    }

    private void a() {
        if (this.f1866a) {
            throw new G5.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f1866a = true;
    }

    void b(G5.c cVar, boolean z9) {
        this.f1866a = false;
        this.f1868c = cVar;
        this.f1867b = z9;
    }

    @Override // G5.g
    public G5.g f(java.lang.String str) {
        a();
        this.f1869d.i(this.f1868c, str, this.f1867b);
        return this;
    }

    @Override // G5.g
    public G5.g g(boolean z9) {
        a();
        this.f1869d.o(this.f1868c, z9, this.f1867b);
        return this;
    }
}
