package s6;

/* renamed from: s6.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3227i {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30712a;

    /* renamed from: b, reason: collision with root package name */
    private final long f30713b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f30714c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f30715d;

    public C3227i(java.lang.String str, long j9, java.lang.String str2, java.util.List list) {
        this.f30712a = str;
        this.f30713b = j9;
        this.f30714c = str2;
        this.f30715d = list;
    }

    public java.lang.String a() {
        return this.f30712a;
    }

    public long b() {
        return this.f30713b;
    }

    public java.lang.String c() {
        return this.f30714c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s6.C3227i c3227i = (s6.C3227i) obj;
        if (this.f30713b == c3227i.f30713b && this.f30712a.equals(c3227i.f30712a) && this.f30714c.equals(c3227i.f30714c)) {
            return this.f30715d.equals(c3227i.f30715d);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f30712a.hashCode() * 31;
        long j9 = this.f30713b;
        return ((((hashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f30714c.hashCode()) * 31) + this.f30715d.hashCode();
    }

    public java.lang.String toString() {
        return "RefreshTokenResult{accessToken='" + y6.AbstractC3482a.a(this.f30712a) + "', expiresInMillis=" + this.f30713b + ", refreshToken='" + y6.AbstractC3482a.a(this.f30714c) + "', scopes=" + this.f30715d + '}';
    }
}
