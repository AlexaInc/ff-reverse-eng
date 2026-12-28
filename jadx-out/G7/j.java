package G7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class j extends G7.AbstractC0493d implements G7.i, L7.d {
    private final int arity;
    private final int flags;

    public j(int i9, java.lang.Object obj, java.lang.Class cls, java.lang.String str, java.lang.String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.arity = i9;
        this.flags = i10 >> 1;
    }

    @Override // G7.AbstractC0493d
    protected L7.a computeReflected() {
        return G7.D.a(this);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G7.j) {
            G7.j jVar = (G7.j) obj;
            return getName().equals(jVar.getName()) && getSignature().equals(jVar.getSignature()) && this.flags == jVar.flags && this.arity == jVar.arity && kotlin.jvm.internal.Intrinsics.a(getBoundReceiver(), jVar.getBoundReceiver()) && kotlin.jvm.internal.Intrinsics.a(getOwner(), jVar.getOwner());
        }
        if (obj instanceof L7.d) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // G7.i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public java.lang.String toString() {
        L7.a compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
