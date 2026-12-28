package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Z extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0433a0 f802i;

    public Z() {
        super(113, 9, 0, 0);
        this.f802i = new F8.C0433a0(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("00689918DBEC7E5A0DD6DFC0AA55C7")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("0095E9A9EC9B297BD4BF36E059184F")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("010000000000000108789B2496AF93"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.Z();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0433a0(this, dVar, dVar2, z9);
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
        return this.f802i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
