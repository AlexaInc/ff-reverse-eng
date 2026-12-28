package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Q5 extends l4.M4 implements java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient l4.N5 f27983b;

    Q5() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set = (java.util.Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            }
        }
        return false;
    }

    public final l4.N5 f() {
        l4.N5 n52 = this.f27983b;
        if (n52 != null) {
            return n52;
        }
        l4.N5 g9 = g();
        this.f27983b = g9;
        return g9;
    }

    l4.N5 g() {
        return l4.N5.g(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return l4.AbstractC2725b.a(this);
    }
}
