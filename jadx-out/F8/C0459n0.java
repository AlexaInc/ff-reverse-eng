package F8;

/* renamed from: F8.n0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0459n0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0461o0 f834i;

    public C0459n0() {
        super(163, 3, 6, 7);
        this.f834i = new F8.C0461o0(this, null, null);
        this.f487b = j(java.math.BigInteger.valueOf(1L));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("020A601907B8C953CA1481EB10512F78744A3205FD")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("040000000000000000000292FE77E70C12A4234C33"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0459n0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0461o0(this, dVar, dVar2, z9);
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
        return this.f834i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
