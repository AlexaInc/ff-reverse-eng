package F8;

/* renamed from: F8.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0466r0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0468s0 f843i;

    public C0466r0() {
        super(193, 15, 0, 0);
        this.f843i = new F8.C0468s0(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0466r0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0468s0(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0465q0(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return 193;
    }

    @Override // C8.c
    public C8.f q() {
        return this.f843i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
