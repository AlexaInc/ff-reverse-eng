package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class z0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.A0 f862i;

    public z0() {
        super(233, 74, 0, 0);
        this.f862i = new F8.A0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(1L));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("0066647EDE6C332C7F8C0923BB58213B333B20E9CE4281FE115F7D8F90AD")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("01000000000000000000000000000013E974E72F8A6922031D2603CFE0D7"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.z0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.A0(this, dVar, dVar2, z9);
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
        return this.f862i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
