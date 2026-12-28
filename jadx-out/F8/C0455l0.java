package F8;

/* renamed from: F8.l0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0455l0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0457m0 f831i;

    public C0455l0() {
        super(163, 3, 6, 7);
        this.f831i = new F8.C0457m0(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("07B6882CAAEFA84F9554FF8428BD88E246D2782AE2")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("0713612DCDDCB40AAB946BDA29CA91F73AF958AFD9")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("03FFFFFFFFFFFFFFFFFFFF48AAB689C29CA710279B"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0455l0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0457m0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0449i0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 163;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f831i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
