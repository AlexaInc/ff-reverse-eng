package k4;

/* renamed from: k4.l9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2520l9 extends k4.AbstractC2564p9 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f27096a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f27097b;

    /* renamed from: c, reason: collision with root package name */
    private final int f27098c;

    /* synthetic */ C2520l9(java.lang.String str, boolean z9, int i9, k4.AbstractC2509k9 abstractC2509k9) {
        this.f27096a = str;
        this.f27097b = z9;
        this.f27098c = i9;
    }

    @Override // k4.AbstractC2564p9
    public final int a() {
        return this.f27098c;
    }

    @Override // k4.AbstractC2564p9
    public final java.lang.String b() {
        return this.f27096a;
    }

    @Override // k4.AbstractC2564p9
    public final boolean c() {
        return this.f27097b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k4.AbstractC2564p9) {
            k4.AbstractC2564p9 abstractC2564p9 = (k4.AbstractC2564p9) obj;
            if (this.f27096a.equals(abstractC2564p9.b()) && this.f27097b == abstractC2564p9.c() && this.f27098c == abstractC2564p9.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f27096a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f27097b ? 1237 : 1231)) * 1000003) ^ this.f27098c;
    }

    public final java.lang.String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f27096a + ", enableFirelog=" + this.f27097b + ", firelogEventType=" + this.f27098c + "}";
    }
}
