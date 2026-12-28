package k;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f extends k.AbstractC2374a.e {

    /* renamed from: a, reason: collision with root package name */
    private final l.C2707a f26138a;

    /* renamed from: b, reason: collision with root package name */
    private final long f26139b;

    f(l.C2707a c2707a, long j9) {
        if (c2707a == null) {
            throw new java.lang.NullPointerException("Null connectionClient");
        }
        this.f26138a = c2707a;
        this.f26139b = j9;
    }

    @Override // k.AbstractC2374a.e
    l.C2707a a() {
        return this.f26138a;
    }

    @Override // k.AbstractC2374a.e
    long b() {
        return this.f26139b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k.AbstractC2374a.e) {
            k.AbstractC2374a.e eVar = (k.AbstractC2374a.e) obj;
            if (this.f26138a.equals(eVar.a()) && this.f26139b == eVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f26138a.hashCode() ^ 1000003) * 1000003;
        long j9 = this.f26139b;
        return hashCode ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public java.lang.String toString() {
        return "ConnectionPair{connectionClient=" + this.f26138a + ", connectionId=" + this.f26139b + "}";
    }
}
