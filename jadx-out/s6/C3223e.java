package s6;

/* renamed from: s6.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3223e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30675a;

    /* renamed from: b, reason: collision with root package name */
    private final long f30676b;

    /* renamed from: c, reason: collision with root package name */
    private final long f30677c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f30678d;

    public C3223e(java.lang.String str, long j9, long j10, java.lang.String str2) {
        this.f30675a = str;
        this.f30676b = j9;
        this.f30677c = j10;
        this.f30678d = str2;
    }

    public java.lang.String a() {
        return this.f30675a;
    }

    public long b() {
        return this.f30676b;
    }

    public long c() {
        return this.f30677c;
    }

    public java.lang.String d() {
        return this.f30678d;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s6.C3223e c3223e = (s6.C3223e) obj;
        if (this.f30676b == c3223e.f30676b && this.f30677c == c3223e.f30677c && this.f30675a.equals(c3223e.f30675a)) {
            return this.f30678d.equals(c3223e.f30678d);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f30675a.hashCode() * 31;
        long j9 = this.f30676b;
        int i9 = (hashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f30677c;
        return ((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f30678d.hashCode();
    }

    public java.lang.String toString() {
        return "InternalAccessToken{accessToken='" + y6.AbstractC3482a.a(this.f30675a) + "', expiresInMillis=" + this.f30676b + ", issuedClientTimeMillis=" + this.f30677c + ", refreshToken='" + y6.AbstractC3482a.a(this.f30678d) + "'}";
    }
}
