package F8;

/* renamed from: F8.f0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0443f0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0445g0 f815i;

    public C0443f0() {
        super(com.gamesafe.ano.AnoSdk.ENTRY_ID_EMAIL, 2, 3, 8);
        this.f815i = new F8.C0445g0(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("03E5A88919D7CAFCBF415F07C2176573B2")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("04B8266A46C55657AC734CE38F018F2192")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("0400000000000000016954A233049BA98F"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0443f0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0445g0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0437c0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return com.gamesafe.ano.AnoSdk.ENTRY_ID_EMAIL;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f815i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
