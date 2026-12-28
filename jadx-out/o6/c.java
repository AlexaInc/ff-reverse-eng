package o6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    private static final o6.c f29760d = new o6.c(o6.d.SUCCESS, null, com.linecorp.linesdk.LineApiError.f22542d);

    /* renamed from: a, reason: collision with root package name */
    private final o6.d f29761a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f29762b;

    /* renamed from: c, reason: collision with root package name */
    private final com.linecorp.linesdk.LineApiError f29763c;

    private c(o6.d dVar, java.lang.Object obj, com.linecorp.linesdk.LineApiError lineApiError) {
        this.f29761a = dVar;
        this.f29762b = obj;
        this.f29763c = lineApiError;
    }

    public static o6.c a(o6.d dVar, com.linecorp.linesdk.LineApiError lineApiError) {
        return new o6.c(dVar, null, lineApiError);
    }

    public static o6.c b(java.lang.Object obj) {
        return obj == null ? f29760d : new o6.c(o6.d.SUCCESS, obj, com.linecorp.linesdk.LineApiError.f22542d);
    }

    public com.linecorp.linesdk.LineApiError c() {
        return this.f29763c;
    }

    public o6.d d() {
        return this.f29761a;
    }

    public java.lang.Object e() {
        java.lang.Object obj = this.f29762b;
        if (obj != null) {
            return obj;
        }
        throw new java.util.NoSuchElementException("response data is null. Please check result by isSuccess before.");
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o6.c cVar = (o6.c) obj;
        if (this.f29761a != cVar.f29761a) {
            return false;
        }
        java.lang.Object obj2 = this.f29762b;
        if (obj2 == null ? cVar.f29762b == null : obj2.equals(cVar.f29762b)) {
            return this.f29763c.equals(cVar.f29763c);
        }
        return false;
    }

    public boolean f() {
        return this.f29761a == o6.d.NETWORK_ERROR;
    }

    public boolean g() {
        return this.f29761a == o6.d.SUCCESS;
    }

    public int hashCode() {
        int hashCode = this.f29761a.hashCode() * 31;
        java.lang.Object obj = this.f29762b;
        return ((hashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.f29763c.hashCode();
    }

    public java.lang.String toString() {
        return "LineApiResponse{errorData=" + this.f29763c + ", responseCode=" + this.f29761a + ", responseData=" + this.f29762b + '}';
    }
}
