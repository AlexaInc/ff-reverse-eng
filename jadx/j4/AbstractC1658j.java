package j4;

import j$.util.Set;

/* renamed from: j4.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1658j extends AbstractC1651c implements Set, java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient AbstractC1654f f19530b;

    AbstractC1658j() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set = (java.util.Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final AbstractC1654f f() {
        AbstractC1654f abstractC1654f = this.f19530b;
        if (abstractC1654f != null) {
            return abstractC1654f;
        }
        AbstractC1654f g5 = g();
        this.f19530b = g5;
        return g5;
    }

    AbstractC1654f g() {
        Object[] array = toArray();
        int i5 = AbstractC1654f.f19520c;
        return AbstractC1654f.g(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return r.a(this);
    }
}
