package l4;

import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Q5 extends M4 implements Set {

    /* renamed from: b, reason: collision with root package name */
    private transient N5 f21168b;

    Q5() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final N5 f() {
        N5 n5 = this.f21168b;
        if (n5 != null) {
            return n5;
        }
        N5 g5 = g();
        this.f21168b = g5;
        return g5;
    }

    N5 g() {
        return N5.g(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC1992b.a(this);
    }
}
