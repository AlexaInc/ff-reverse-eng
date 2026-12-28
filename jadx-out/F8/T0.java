package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class T0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.U0 f796i;

    public T0() {
        super(571, 2, 5, 10);
        this.f796i = new F8.U0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(0L));
        this.f488c = j(java.math.BigInteger.valueOf(1L));
        this.f489d = new java.math.BigInteger(1, K8.d.a("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001"));
        this.f490e = java.math.BigInteger.valueOf(4L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.T0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.U0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.S0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 571;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f796i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
