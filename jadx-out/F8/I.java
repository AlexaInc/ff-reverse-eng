package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class I extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f772i = new java.math.BigInteger(1, K8.d.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.L f773h;

    public I() {
        super(f772i);
        this.f773h = new F8.L(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.I();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.L(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.K(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f772i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f773h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
