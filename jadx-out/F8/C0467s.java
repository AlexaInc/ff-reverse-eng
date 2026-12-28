package F8;

/* renamed from: F8.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0467s extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f844i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.C0473v f845h;

    public C0467s() {
        super(f844i);
        this.f845h = new F8.C0473v(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0467s();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0473v(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0471u(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f844i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f845h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
