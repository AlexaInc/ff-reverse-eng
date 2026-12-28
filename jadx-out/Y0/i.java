package Y0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f5685a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5686b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5687c;

    public i(java.lang.String workSpecId, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f5685a = workSpecId;
        this.f5686b = i9;
        this.f5687c = i10;
    }

    public final int a() {
        return this.f5686b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y0.i)) {
            return false;
        }
        Y0.i iVar = (Y0.i) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f5685a, iVar.f5685a) && this.f5686b == iVar.f5686b && this.f5687c == iVar.f5687c;
    }

    public int hashCode() {
        return (((this.f5685a.hashCode() * 31) + this.f5686b) * 31) + this.f5687c;
    }

    public java.lang.String toString() {
        return "SystemIdInfo(workSpecId=" + this.f5685a + ", generation=" + this.f5686b + ", systemId=" + this.f5687c + ')';
    }
}
