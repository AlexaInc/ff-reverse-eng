package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class s extends V4.t {

    /* renamed from: a, reason: collision with root package name */
    private final int f5106a;

    /* renamed from: b, reason: collision with root package name */
    private final long f5107b;

    s(int i9, long j9) {
        this.f5106a = i9;
        this.f5107b = j9;
    }

    @Override // V4.t
    public final int a() {
        return this.f5106a;
    }

    @Override // V4.t
    public final long b() {
        return this.f5107b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof V4.t) {
            V4.t tVar = (V4.t) obj;
            if (this.f5106a == tVar.a() && this.f5107b == tVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f5107b;
        return ((this.f5106a ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public final java.lang.String toString() {
        return "EventRecord{eventType=" + this.f5106a + ", eventTimestamp=" + this.f5107b + "}";
    }
}
