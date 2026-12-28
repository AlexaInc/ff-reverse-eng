package D8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f567i = I8.g.H(D8.b.f569a);

    /* renamed from: h, reason: collision with root package name */
    protected D8.d f568h;

    public a() {
        super(f567i);
        this.f568h = new D8.d(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.f490e = java.math.BigInteger.valueOf(8L);
        this.f491f = 4;
    }

    @Override // C8.c
    protected C8.c b() {
        return new D8.a();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new D8.d(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new D8.c(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f567i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f568h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 4;
    }
}
