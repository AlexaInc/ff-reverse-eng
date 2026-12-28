package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class x0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.y0 f858i;

    public x0() {
        super(233, 74, 0, 0);
        this.f858i = new F8.y0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(0L));
        this.f488c = j(java.math.BigInteger.valueOf(1L));
        this.f489d = new java.math.BigInteger(1, K8.d.a("8000000000000000000000000000069D5BB915BCD46EFB1AD5F173ABDF"));
        this.f490e = java.math.BigInteger.valueOf(4L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.x0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.y0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0476w0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 233;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f858i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
