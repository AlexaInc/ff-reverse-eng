package s6;

/* renamed from: s6.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3220b {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30667a;

    /* renamed from: b, reason: collision with root package name */
    private final long f30668b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f30669c;

    public C3220b(java.lang.String str, long j9, java.util.List list) {
        this.f30667a = str;
        this.f30668b = j9;
        this.f30669c = j$.util.DesugarCollections.unmodifiableList(list);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s6.C3220b c3220b = (s6.C3220b) obj;
        if (this.f30668b == c3220b.f30668b && this.f30667a.equals(c3220b.f30667a)) {
            return this.f30669c.equals(c3220b.f30669c);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f30667a.hashCode() * 31;
        long j9 = this.f30668b;
        return ((hashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f30669c.hashCode();
    }

    public java.lang.String toString() {
        return "AccessTokenVerificationResult{channelId='" + this.f30667a + "', expiresInMillis=" + this.f30668b + ", scopes=" + this.f30669c + '}';
    }
}
