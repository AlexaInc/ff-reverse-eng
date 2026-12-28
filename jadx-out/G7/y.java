package G7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class y extends G7.AbstractC0493d implements L7.i {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f1249a;

    public y() {
        this.f1249a = false;
    }

    protected L7.i c() {
        if (this.f1249a) {
            throw new java.lang.UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (L7.i) super.a();
    }

    @Override // G7.AbstractC0493d
    public L7.a compute() {
        return this.f1249a ? this : super.compute();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G7.y) {
            G7.y yVar = (G7.y) obj;
            return getOwner().equals(yVar.getOwner()) && getName().equals(yVar.getName()) && getSignature().equals(yVar.getSignature()) && kotlin.jvm.internal.Intrinsics.a(getBoundReceiver(), yVar.getBoundReceiver());
        }
        if (obj instanceof L7.i) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public java.lang.String toString() {
        L7.a compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public y(java.lang.Object obj, java.lang.Class cls, java.lang.String str, java.lang.String str2, int i9) {
        super(obj, cls, str, str2, (i9 & 1) == 1);
        this.f1249a = (i9 & 2) == 2;
    }
}
