package F8;

/* renamed from: F8.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0432a extends C8.c.b {

    /* renamed from: i, reason: collision with root package name */
    public static final java.math.BigInteger f803i = new java.math.BigInteger(1, K8.d.a("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: h, reason: collision with root package name */
    protected F8.C0438d f804h;

    public C0432a() {
        super(f803i);
        this.f804h = new F8.C0438d(this, null, null);
        this.f487b = j(new java.math.BigInteger(1, K8.d.a("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.f488c = j(new java.math.BigInteger(1, K8.d.a("E87579C11079F43DD824993C2CEE5ED3")));
        this.f489d = new java.math.BigInteger(1, K8.d.a("FFFFFFFE0000000075A30D1B9038A115"));
        this.f490e = java.math.BigInteger.valueOf(1L);
        this.f491f = 2;
    }

    @Override // C8.c
    protected C8.c b() {
        return new F8.C0432a();
    }

    @Override // C8.c
    protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
        return new F8.C0438d(this, dVar, dVar2, z9);
    }

    @Override // C8.c
    public C8.d j(java.math.BigInteger bigInteger) {
        return new F8.C0436c(bigInteger);
    }

    @Override // C8.c
    public int p() {
        return f803i.bitLength();
    }

    @Override // C8.c
    public C8.f q() {
        return this.f804h;
    }

    @Override // C8.c
    public boolean v(int i9) {
        return i9 == 2;
    }
}
