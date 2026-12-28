package F8;

/* renamed from: F8.t0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0470t0 extends C8.c.a {

    /* renamed from: i, reason: collision with root package name */
    protected F8.C0472u0 f849i;

    public C0470t0() {
        super(193, 15, 0, 0);
        this.f849i = new F8.C0472u0(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("0163F35A5137C2CE3EA6ED8667190B0BC43ECD69977702709B")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("00C9BB9E8927D4D64C377E2AB2856A5B16E3EFB7F61D4316AE")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("010000000000000000000000015AAB561B005413CCD4EE99D5"));
        this.f490e = java.math.BigInteger.valueOf(2L);
        this.f491f = 6;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0470t0();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0472u0(this, dVar, dVar2, z9);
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
        return this.f849i;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 6;
    }
}
