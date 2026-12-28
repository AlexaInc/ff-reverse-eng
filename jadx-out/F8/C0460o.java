package F8;

/* renamed from: F8.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0460o extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f835i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.r f836h;

    public C0460o() {
        super(f835i);
        this.f836h = new F8.r(this, null, null);
        this.f487b = j(C8.b.f480a);
        this.f488c = j(java.math.BigInteger.valueOf(3L));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0460o();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.r(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0464q(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f835i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f836h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
