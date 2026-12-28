package F8;

/* renamed from: F8.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0439d0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0441e0 f812i;

    public C0439d0() {
        super(com.gamesafe.ano.AnoSdk.ENTRY_ID_EMAIL, 2, 3, 8);
        this.f812i = new F8.C0441e0(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("07A11B09A76B562144418FF3FF8C2570B8")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("0217C05610884B63B9C6C7291678F9D341")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("0400000000000000023123953A9464B54D"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0439d0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0441e0(this, dVar, dVar2, z9);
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
        return this.f812i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
