package G7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class r implements G7.InterfaceC0494e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f1247a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f1248b;

    public r(java.lang.Class jClass, java.lang.String moduleName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jClass, "jClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.f1247a = jClass;
        this.f1248b = moduleName;
    }

    @Override // G7.InterfaceC0494e
    public java.lang.Class d() {
        return this.f1247a;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof G7.r) && kotlin.jvm.internal.Intrinsics.a(d(), ((G7.r) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    public java.lang.String toString() {
        return d() + " (Kotlin reflection is not available)";
    }
}
