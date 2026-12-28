package s6;

/* renamed from: s6.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3224f {

    /* renamed from: a, reason: collision with root package name */
    private final s6.C3223e f30679a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f30680b;

    /* renamed from: c, reason: collision with root package name */
    private final com.linecorp.linesdk.LineIdToken f30681c;

    public C3224f(s6.C3223e c3223e, java.util.List list, com.linecorp.linesdk.LineIdToken lineIdToken) {
        this.f30679a = c3223e;
        this.f30680b = j$.util.DesugarCollections.unmodifiableList(list);
        this.f30681c = lineIdToken;
    }

    public s6.C3223e a() {
        return this.f30679a;
    }

    public com.linecorp.linesdk.LineIdToken b() {
        return this.f30681c;
    }

    public java.util.List c() {
        return this.f30680b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            s6.C3224f c3224f = (s6.C3224f) obj;
            if (!this.f30679a.equals(c3224f.f30679a) || !this.f30680b.equals(c3224f.f30680b)) {
                return false;
            }
            com.linecorp.linesdk.LineIdToken lineIdToken = this.f30681c;
            com.linecorp.linesdk.LineIdToken lineIdToken2 = c3224f.f30681c;
            if (lineIdToken != null) {
                return lineIdToken.equals(lineIdToken2);
            }
            if (lineIdToken2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.f30679a.hashCode() * 31) + this.f30680b.hashCode()) * 31;
        com.linecorp.linesdk.LineIdToken lineIdToken = this.f30681c;
        return hashCode + (lineIdToken != null ? lineIdToken.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "IssueAccessTokenResult{accessToken=" + y6.AbstractC3482a.a(this.f30679a) + ", scopes=" + this.f30680b + ", idToken=" + this.f30681c + '}';
    }
}
