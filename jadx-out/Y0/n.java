package Y0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f5695a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5696b;

    public n(java.lang.String workSpecId, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f5695a = workSpecId;
        this.f5696b = i9;
    }

    public final int a() {
        return this.f5696b;
    }

    public final java.lang.String b() {
        return this.f5695a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y0.n)) {
            return false;
        }
        Y0.n nVar = (Y0.n) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f5695a, nVar.f5695a) && this.f5696b == nVar.f5696b;
    }

    public int hashCode() {
        return (this.f5695a.hashCode() * 31) + this.f5696b;
    }

    public java.lang.String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f5695a + ", generation=" + this.f5696b + ')';
    }
}
