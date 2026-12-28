package o2;

/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3037a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f29734a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f29735b;

    public C3037a(java.lang.String name, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        this.f29734a = name;
        this.f29735b = z9;
    }

    public final java.lang.String a() {
        return this.f29734a;
    }

    public final boolean b() {
        return this.f29735b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2.C3037a)) {
            return false;
        }
        o2.C3037a c3037a = (o2.C3037a) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f29734a, c3037a.f29734a) && this.f29735b == c3037a.f29735b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f29734a.hashCode() * 31;
        boolean z9 = this.f29735b;
        int i9 = z9;
        if (z9 != 0) {
            i9 = 1;
        }
        return hashCode + i9;
    }

    public java.lang.String toString() {
        return "GateKeeper(name=" + this.f29734a + ", value=" + this.f29735b + ")";
    }
}
