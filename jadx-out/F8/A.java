package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class A extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f753i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.D f754h;

    public A() {
        super(f753i);
        this.f754h = new F8.D(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.A();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.D(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f753i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f754h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
