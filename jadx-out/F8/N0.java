package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class N0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.O0 f785i;

    public N0() {
        super(409, 87, 0, 0);
        this.f785i = new F8.O0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(0L));
        this.f488c = j(java.math.BigInteger.valueOf(1L));
        this.f489d = new java.math.BigInteger(1, K8.d.a("7FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE5F83B2D4EA20400EC4557D5ED3E3E7CA5B4B5C83B8E01E5FCF"));
        this.f490e = java.math.BigInteger.valueOf(4L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.N0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.O0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.M0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 409;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f785i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
