package l4;

/* renamed from: l4.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2089o5 extends AbstractC2116s5 {

    /* renamed from: a, reason: collision with root package name */
    private final String f21527a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f21528b;

    /* renamed from: c, reason: collision with root package name */
    private final int f21529c;

    /* synthetic */ C2089o5(String str, boolean z5, int i5, AbstractC2075m5 abstractC2075m5) {
        this.f21527a = str;
        this.f21528b = z5;
        this.f21529c = i5;
    }

    @Override // l4.AbstractC2116s5
    public final int a() {
        return this.f21529c;
    }

    @Override // l4.AbstractC2116s5
    public final String b() {
        return this.f21527a;
    }

    @Override // l4.AbstractC2116s5
    public final boolean c() {
        return this.f21528b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2116s5) {
            AbstractC2116s5 abstractC2116s5 = (AbstractC2116s5) obj;
            if (this.f21527a.equals(abstractC2116s5.b()) && this.f21528b == abstractC2116s5.c() && this.f21529c == abstractC2116s5.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f21527a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f21528b ? 1237 : 1231)) * 1000003) ^ this.f21529c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f21527a + ", enableFirelog=" + this.f21528b + ", firelogEventType=" + this.f21529c + "}";
    }
}
