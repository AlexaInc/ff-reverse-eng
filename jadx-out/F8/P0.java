package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class P0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.Q0 f788i;

    public P0() {
        super(409, 87, 0, 0);
        this.f788i = new F8.Q0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(1L));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.P0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.Q0(this, dVar, dVar2, z9);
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
        return this.f788i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
