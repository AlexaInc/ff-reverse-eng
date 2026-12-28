package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class d extends a3.n {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f6663a;

    d(java.util.List list) {
        if (list == null) {
            throw new java.lang.NullPointerException("Null logRequests");
        }
        this.f6663a = list;
    }

    @Override // a3.n
    public java.util.List c() {
        return this.f6663a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3.n) {
            return this.f6663a.equals(((a3.n) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f6663a.hashCode() ^ 1000003;
    }

    public java.lang.String toString() {
        return "BatchedLogRequest{logRequests=" + this.f6663a + "}";
    }
}
