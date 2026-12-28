package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class X extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.Y f801i;

    public X() {
        super(113, 9, 0, 0);
        this.f801i = new F8.Y(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("003088250CA6E7C7FE649CE85820F7")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("00E8BEE4D3E2260744188BE0E9C723")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("0100000000000000D9CCEC8A39E56F"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.X();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.Y(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.W(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 113;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f801i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
