package V4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s extends t {

    /* renamed from: a, reason: collision with root package name */
    private final int f3025a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3026b;

    s(int i5, long j5) {
        this.f3025a = i5;
        this.f3026b = j5;
    }

    @Override // V4.t
    public final int a() {
        return this.f3025a;
    }

    @Override // V4.t
    public final long b() {
        return this.f3026b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f3025a == tVar.a() && this.f3026b == tVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f3026b;
        return ((this.f3025a ^ 1000003) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f3025a + ", eventTimestamp=" + this.f3026b + "}";
    }
}
