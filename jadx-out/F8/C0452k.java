package F8;

/* renamed from: F8.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0452k extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f826i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.C0458n f827h;

    public C0452k() {
        super(f826i);
        this.f827h = new F8.C0458n(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("0100000000000000000000351EE786A818F3A1A16B"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0452k();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0458n(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0456m(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f826i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f827h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
