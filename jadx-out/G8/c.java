package G8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected final java.math.BigInteger f1254a;

    /* renamed from: b, reason: collision with root package name */
    protected final java.math.BigInteger f1255b;

    /* renamed from: c, reason: collision with root package name */
    protected final java.math.BigInteger f1256c;

    /* renamed from: d, reason: collision with root package name */
    protected final java.math.BigInteger f1257d;

    /* renamed from: e, reason: collision with root package name */
    protected final java.math.BigInteger f1258e;

    /* renamed from: f, reason: collision with root package name */
    protected final java.math.BigInteger f1259f;

    /* renamed from: g, reason: collision with root package name */
    protected final java.math.BigInteger f1260g;

    /* renamed from: h, reason: collision with root package name */
    protected final java.math.BigInteger f1261h;

    /* renamed from: i, reason: collision with root package name */
    protected final int f1262i;

    public c(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, java.math.BigInteger[] bigIntegerArr, java.math.BigInteger[] bigIntegerArr2, java.math.BigInteger bigInteger3, java.math.BigInteger bigInteger4, int i9) {
        a(bigIntegerArr, "v1");
        a(bigIntegerArr2, "v2");
        this.f1254a = bigInteger;
        this.f1255b = bigInteger2;
        this.f1256c = bigIntegerArr[0];
        this.f1257d = bigIntegerArr[1];
        this.f1258e = bigIntegerArr2[0];
        this.f1259f = bigIntegerArr2[1];
        this.f1260g = bigInteger3;
        this.f1261h = bigInteger4;
        this.f1262i = i9;
    }

    private static void a(java.math.BigInteger[] bigIntegerArr, java.lang.String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new java.lang.IllegalArgumentException("'" + str + "' must consist of exactly 2 (non-null) values");
        }
    }

    public java.math.BigInteger b() {
        return this.f1254a;
    }
}
