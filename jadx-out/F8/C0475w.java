package F8;

/* renamed from: F8.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0475w extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f852i = new java.math.BigInteger(1, K8.d.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.C0479z f853h;

    public C0475w() {
        super(f852i);
        this.f853h = new F8.C0479z(this, null, null);
        this.f487b = j(C8.b.f480a);
        this.f488c = j(java.math.BigInteger.valueOf(5L));
        this.f489d = new java.math.BigInteger(1, K8.d.a("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0475w();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0479z(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0478y(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f852i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f853h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
