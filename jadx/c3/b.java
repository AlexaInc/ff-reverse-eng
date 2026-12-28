package c3;

import c3.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b extends g {

    /* renamed from: a, reason: collision with root package name */
    private final g.a f9366a;

    /* renamed from: b, reason: collision with root package name */
    private final long f9367b;

    b(g.a aVar, long j5) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f9366a = aVar;
        this.f9367b = j5;
    }

    @Override // c3.g
    public long b() {
        return this.f9367b;
    }

    @Override // c3.g
    public g.a c() {
        return this.f9366a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f9366a.equals(gVar.c()) && this.f9367b == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f9366a.hashCode() ^ 1000003) * 1000003;
        long j5 = this.f9367b;
        return hashCode ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f9366a + ", nextRequestWaitMillis=" + this.f9367b + "}";
    }
}
