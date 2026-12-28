package j4;

/* renamed from: j4.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2328A extends j4.AbstractC2332E {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f26008a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f26009b;

    /* renamed from: c, reason: collision with root package name */
    private final int f26010c;

    /* synthetic */ C2328A(java.lang.String str, boolean z9, int i9, j4.AbstractC2362z abstractC2362z) {
        this.f26008a = str;
        this.f26009b = z9;
        this.f26010c = i9;
    }

    @Override // j4.AbstractC2332E
    public final int a() {
        return this.f26010c;
    }

    @Override // j4.AbstractC2332E
    public final java.lang.String b() {
        return this.f26008a;
    }

    @Override // j4.AbstractC2332E
    public final boolean c() {
        return this.f26009b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j4.AbstractC2332E) {
            j4.AbstractC2332E abstractC2332E = (j4.AbstractC2332E) obj;
            if (this.f26008a.equals(abstractC2332E.b()) && this.f26009b == abstractC2332E.c() && this.f26010c == abstractC2332E.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f26008a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f26009b ? 1237 : 1231)) * 1000003) ^ this.f26010c;
    }

    public final java.lang.String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f26008a + ", enableFirelog=" + this.f26009b + ", firelogEventType=" + this.f26010c + "}";
    }
}
