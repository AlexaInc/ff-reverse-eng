package y8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class d extends s8.e implements y8.j {

    /* renamed from: g, reason: collision with root package name */
    private static final java.math.BigInteger f32909g = java.math.BigInteger.valueOf(1);

    /* renamed from: a, reason: collision with root package name */
    private y8.h f32910a;

    /* renamed from: b, reason: collision with root package name */
    private C8.c f32911b;

    /* renamed from: c, reason: collision with root package name */
    private y8.f f32912c;

    /* renamed from: d, reason: collision with root package name */
    private java.math.BigInteger f32913d;

    /* renamed from: e, reason: collision with root package name */
    private java.math.BigInteger f32914e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f32915f;

    public d(C8.c cVar, y8.f fVar, java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
        this(cVar, fVar, bigInteger, bigInteger2, null);
    }

    @Override // s8.e, s8.b
    public s8.j b() {
        s8.c cVar = new s8.c();
        cVar.a(new s8.d(f32909g));
        cVar.a(this.f32910a);
        cVar.a(new y8.c(this.f32911b, this.f32915f));
        cVar.a(this.f32912c);
        cVar.a(new s8.d(this.f32913d));
        java.math.BigInteger bigInteger = this.f32914e;
        if (bigInteger != null) {
            cVar.a(new s8.d(bigInteger));
        }
        return new s8.o(cVar);
    }

    public C8.c c() {
        return this.f32911b;
    }

    public C8.f d() {
        return this.f32912c.c();
    }

    public java.math.BigInteger e() {
        return this.f32914e;
    }

    public java.math.BigInteger f() {
        return this.f32913d;
    }

    public byte[] g() {
        return this.f32915f;
    }

    public d(C8.c cVar, y8.f fVar, java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, byte[] bArr) {
        this.f32911b = cVar;
        this.f32912c = fVar;
        this.f32913d = bigInteger;
        this.f32914e = bigInteger2;
        this.f32915f = bArr;
        if (C8.a.c(cVar)) {
            this.f32910a = new y8.h(cVar.o().c());
            return;
        }
        if (!C8.a.a(cVar)) {
            throw new java.lang.IllegalArgumentException("'curve' is of an unsupported type");
        }
        int[] a9 = ((H8.f) cVar.o()).a().a();
        if (a9.length == 3) {
            this.f32910a = new y8.h(a9[2], a9[1]);
        } else {
            if (a9.length != 5) {
                throw new java.lang.IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
            this.f32910a = new y8.h(a9[4], a9[1], a9[2], a9[3]);
        }
    }
}
