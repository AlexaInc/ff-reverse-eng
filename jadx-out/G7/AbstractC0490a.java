package G7;

/* renamed from: G7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0490a implements G7.i, java.io.Serializable {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel;
    private final java.lang.String name;
    private final java.lang.Class owner;
    protected final java.lang.Object receiver;
    private final java.lang.String signature;

    public AbstractC0490a(int i9, java.lang.Object obj, java.lang.Class cls, java.lang.String str, java.lang.String str2, int i10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = (i10 & 1) == 1;
        this.arity = i9;
        this.flags = i10 >> 1;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G7.AbstractC0490a)) {
            return false;
        }
        G7.AbstractC0490a abstractC0490a = (G7.AbstractC0490a) obj;
        return this.isTopLevel == abstractC0490a.isTopLevel && this.arity == abstractC0490a.arity && this.flags == abstractC0490a.flags && kotlin.jvm.internal.Intrinsics.a(this.receiver, abstractC0490a.receiver) && kotlin.jvm.internal.Intrinsics.a(this.owner, abstractC0490a.owner) && this.name.equals(abstractC0490a.name) && this.signature.equals(abstractC0490a.signature);
    }

    @Override // G7.i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        java.lang.Object obj = this.receiver;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        java.lang.Class cls = this.owner;
        return ((((((((((hashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.name.hashCode()) * 31) + this.signature.hashCode()) * 31) + (this.isTopLevel ? 1231 : 1237)) * 31) + this.arity) * 31) + this.flags;
    }

    public java.lang.String toString() {
        return G7.D.h(this);
    }
}
