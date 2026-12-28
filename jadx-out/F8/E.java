package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class E extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f762i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.H f763h;

    public E() {
        super(f762i);
        this.f763h = new F8.H(this, null, null);
        this.f487b = j(C8.b.f480a);
        this.f488c = j(java.math.BigInteger.valueOf(7L));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEBAAEDCE6AF48A03BBFD25E8CD0364141"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.E();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.H(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.G(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f762i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f763h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
