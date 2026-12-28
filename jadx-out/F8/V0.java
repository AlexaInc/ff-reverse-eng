package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class V0 extends C8.c.a {

    /* renamed from: j, reason: collision with root package name */
    static final F8.S0 f797j;

    /* renamed from: k, reason: collision with root package name */
    static final F8.S0 f798k;

    /* renamed from: i, reason: collision with root package name */
    protected F8.W0 f799i;

    static {
        F8.S0 s02 = new F8.S0(new java.math.BigInteger(1, K8.d.a("02F40E7E2221F295DE297117B7F3D62F5C6A97FFCB8CEFF1CD6BA8CE4A9A18AD84FFABBD8EFA59332BE7AD6756A66E294AFD185A78FF12AA520E4DE739BACA0C7FFEFF7F2955727A")));
        f797j = s02;
        f798k = (F8.S0) s02.m();
    }

    public V0() {
        super(571, 2, 5, 10);
        this.f799i = new F8.W0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(1L));
        this.f488c = f797j;
        this.f489d = new java.math.BigInteger(1, K8.d.a("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE661CE18FF55987308059B186823851EC7DD9CA1161DE93D5174D66E8382E9BB2FE84E47"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.V0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.W0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.S0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 571;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f799i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
