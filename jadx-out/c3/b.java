package c3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b extends c3.g {

    /* renamed from: a, reason: collision with root package name */
    private final c3.g.a f12358a;

    /* renamed from: b, reason: collision with root package name */
    private final long f12359b;

    b(c3.g.a aVar, long j9) {
        if (aVar == null) {
            throw new java.lang.NullPointerException("Null status");
        }
        this.f12358a = aVar;
        this.f12359b = j9;
    }

    @Override // c3.g
    public long b() {
        return this.f12359b;
    }

    @Override // c3.g
    public c3.g.a c() {
        return this.f12358a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c3.g) {
            c3.g gVar = (c3.g) obj;
            if (this.f12358a.equals(gVar.c()) && this.f12359b == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f12358a.hashCode() ^ 1000003) * 1000003;
        long j9 = this.f12359b;
        return hashCode ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public java.lang.String toString() {
        return "BackendResponse{status=" + this.f12358a + ", nextRequestWaitMillis=" + this.f12359b + "}";
    }
}
