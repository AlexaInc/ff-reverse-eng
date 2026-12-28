package F8;

/* renamed from: F8.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0451j0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0453k0 f825i;

    public C0451j0() {
        super(163, 3, 6, 7);
        this.f825i = new F8.C0453k0(this, null, null);
        C8.d j9 = j(java.math.BigInteger.valueOf(1L));
        this.f487b = j9;
        this.f488c = j9;
        this.f489d = new java.math.BigInteger(1, K8.d.a("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0451j0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0453k0(this, dVar, dVar2, z9);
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
        return this.f825i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
