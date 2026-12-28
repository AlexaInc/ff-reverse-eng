package a3;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l extends v {

    /* renamed from: a, reason: collision with root package name */
    private final long f3913a;

    l(long j5) {
        this.f3913a = j5;
    }

    @Override // a3.v
    public long c() {
        return this.f3913a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v) && this.f3913a == ((v) obj).c();
    }

    public int hashCode() {
        long j5 = this.f3913a;
        return 1000003 ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f3913a + "}";
    }
}
