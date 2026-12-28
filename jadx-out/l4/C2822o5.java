package l4;

/* renamed from: l4.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2822o5 extends l4.AbstractC2849s5 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f28342a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f28343b;

    /* renamed from: c, reason: collision with root package name */
    private final int f28344c;

    /* synthetic */ C2822o5(java.lang.String str, boolean z9, int i9, l4.AbstractC2808m5 abstractC2808m5) {
        this.f28342a = str;
        this.f28343b = z9;
        this.f28344c = i9;
    }

    @Override // l4.AbstractC2849s5
    public final int a() {
        return this.f28344c;
    }

    @Override // l4.AbstractC2849s5
    public final java.lang.String b() {
        return this.f28342a;
    }

    @Override // l4.AbstractC2849s5
    public final boolean c() {
        return this.f28343b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l4.AbstractC2849s5) {
            l4.AbstractC2849s5 abstractC2849s5 = (l4.AbstractC2849s5) obj;
            if (this.f28342a.equals(abstractC2849s5.b()) && this.f28343b == abstractC2849s5.c() && this.f28344c == abstractC2849s5.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f28342a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f28343b ? 1237 : 1231)) * 1000003) ^ this.f28344c;
    }

    public final java.lang.String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f28342a + ", enableFirelog=" + this.f28343b + ", firelogEventType=" + this.f28344c + "}";
    }
}
