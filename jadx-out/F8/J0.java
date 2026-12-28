package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class J0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.K0 f776i;

    public J0() {
        super(283, 5, 7, 12);
        this.f776i = new F8.K0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(1L));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.J0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.K0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.G0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 283;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f776i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
