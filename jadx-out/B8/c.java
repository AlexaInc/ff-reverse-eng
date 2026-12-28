package B8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c implements java.security.spec.AlgorithmParameterSpec {

    /* renamed from: a, reason: collision with root package name */
    private C8.c f188a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f189b;

    /* renamed from: c, reason: collision with root package name */
    private C8.f f190c;

    /* renamed from: d, reason: collision with root package name */
    private java.math.BigInteger f191d;

    /* renamed from: e, reason: collision with root package name */
    private java.math.BigInteger f192e;

    public c(C8.c cVar, C8.f fVar, java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, byte[] bArr) {
        this.f188a = cVar;
        this.f190c = fVar.s();
        this.f191d = bigInteger;
        this.f192e = bigInteger2;
        this.f189b = bArr;
    }

    public C8.c a() {
        return this.f188a;
    }

    public C8.f b() {
        return this.f190c;
    }

    public java.math.BigInteger c() {
        return this.f191d;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof B8.c)) {
            return false;
        }
        B8.c cVar = (B8.c) obj;
        return a().i(cVar.a()) && b().d(cVar.b());
    }

    public int hashCode() {
        return a().hashCode() ^ b().hashCode();
    }
}
