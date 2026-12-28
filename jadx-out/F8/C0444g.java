package F8;

/* renamed from: F8.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0444g extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f816i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.C0450j f817h;

    public C0444g() {
        super(f816i);
        this.f817h = new F8.C0450j(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("0100000000000000000001F4C8F927AED3CA752257"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0444g();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0450j(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0448i(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f816i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f817h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
