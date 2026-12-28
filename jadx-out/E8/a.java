package E8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f618i = new java.math.BigInteger(1, K8.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* renamed from: h, reason: collision with root package name */
    protected E8.d f619h;

    public a() {
        super(f618i);
        this.f619h = new E8.d(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new E8.a();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new E8.d(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new E8.c(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f618i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f619h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
