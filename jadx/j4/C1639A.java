package j4;

/* renamed from: j4.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1639A extends AbstractC1643E {

    /* renamed from: a, reason: collision with root package name */
    private final String f19489a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f19490b;

    /* renamed from: c, reason: collision with root package name */
    private final int f19491c;

    /* synthetic */ C1639A(String str, boolean z5, int i5, AbstractC1673z abstractC1673z) {
        this.f19489a = str;
        this.f19490b = z5;
        this.f19491c = i5;
    }

    @Override // j4.AbstractC1643E
    public final int a() {
        return this.f19491c;
    }

    @Override // j4.AbstractC1643E
    public final String b() {
        return this.f19489a;
    }

    @Override // j4.AbstractC1643E
    public final boolean c() {
        return this.f19490b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1643E) {
            AbstractC1643E abstractC1643E = (AbstractC1643E) obj;
            if (this.f19489a.equals(abstractC1643E.b()) && this.f19490b == abstractC1643E.c() && this.f19491c == abstractC1643E.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f19489a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f19490b ? 1237 : 1231)) * 1000003) ^ this.f19491c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f19489a + ", enableFirelog=" + this.f19490b + ", firelogEventType=" + this.f19491c + "}";
    }
}
