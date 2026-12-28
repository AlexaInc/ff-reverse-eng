package B8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b extends java.security.spec.ECParameterSpec {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f187a;

    public b(java.lang.String str, C8.c cVar, C8.f fVar, java.math.BigInteger bigInteger) {
        super(a(cVar, null), c(fVar), bigInteger, 1);
        this.f187a = str;
    }

    private static java.security.spec.EllipticCurve a(C8.c cVar, byte[] bArr) {
        return new java.security.spec.EllipticCurve(b(cVar.o()), cVar.k().r(), cVar.l().r(), bArr);
    }

    private static java.security.spec.ECField b(H8.a aVar) {
        if (C8.a.d(aVar)) {
            return new java.security.spec.ECFieldFp(aVar.c());
        }
        H8.e a9 = ((H8.f) aVar).a();
        int[] a10 = a9.a();
        return new java.security.spec.ECFieldF2m(a9.b(), J8.a.l(J8.a.f(a10, 1, a10.length - 1)));
    }

    private static java.security.spec.ECPoint c(C8.f fVar) {
        C8.f s9 = fVar.s();
        return new java.security.spec.ECPoint(s9.e().r(), s9.f().r());
    }
}
