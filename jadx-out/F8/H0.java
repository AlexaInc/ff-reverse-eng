package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class H0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.I0 f771i;

    public H0() {
        super(283, 5, 7, 12);
        this.f771i = new F8.I0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(0L));
        this.f488c = j(java.math.BigInteger.valueOf(1L));
        this.f489d = new java.math.BigInteger(1, K8.d.a("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE9AE2ED07577265DFF7F94451E061E163C61"));
        this.f490e = java.math.BigInteger.valueOf(4L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.H0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.I0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.G0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 283;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f771i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
