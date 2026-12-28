package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class M extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f779i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.P f780h;

    public M() {
        super(f779i);
        this.f780h = new F8.P(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.M();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.P(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.O(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f779i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f780h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
