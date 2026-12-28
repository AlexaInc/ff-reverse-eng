package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class l extends a3.v {

    /* renamed from: a, reason: collision with root package name */
    private final long f6712a;

    l(long j9) {
        this.f6712a = j9;
    }

    @Override // a3.v
    public long c() {
        return this.f6712a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a3.v) && this.f6712a == ((a3.v) obj).c();
    }

    public int hashCode() {
        long j9 = this.f6712a;
        return 1000003 ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public java.lang.String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f6712a + "}";
    }
}
