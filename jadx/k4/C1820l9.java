package k4;

/* renamed from: k4.l9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1820l9 extends AbstractC1864p9 {

    /* renamed from: a, reason: collision with root package name */
    private final String f20458a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f20459b;

    /* renamed from: c, reason: collision with root package name */
    private final int f20460c;

    /* synthetic */ C1820l9(String str, boolean z5, int i5, AbstractC1809k9 abstractC1809k9) {
        this.f20458a = str;
        this.f20459b = z5;
        this.f20460c = i5;
    }

    @Override // k4.AbstractC1864p9
    public final int a() {
        return this.f20460c;
    }

    @Override // k4.AbstractC1864p9
    public final String b() {
        return this.f20458a;
    }

    @Override // k4.AbstractC1864p9
    public final boolean c() {
        return this.f20459b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1864p9) {
            AbstractC1864p9 abstractC1864p9 = (AbstractC1864p9) obj;
            if (this.f20458a.equals(abstractC1864p9.b()) && this.f20459b == abstractC1864p9.c() && this.f20460c == abstractC1864p9.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f20458a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f20459b ? 1237 : 1231)) * 1000003) ^ this.f20460c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f20458a + ", enableFirelog=" + this.f20459b + ", firelogEventType=" + this.f20460c + "}";
    }
}
