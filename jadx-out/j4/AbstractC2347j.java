package j4;

/* renamed from: j4.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2347j extends j4.AbstractC2340c implements j$.util.Set, java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient j4.AbstractC2343f f26049b;

    AbstractC2347j() {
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

    public final j4.AbstractC2343f f() {
        j4.AbstractC2343f abstractC2343f = this.f26049b;
        if (abstractC2343f != null) {
            return abstractC2343f;
        }
        j4.AbstractC2343f g9 = g();
        this.f26049b = g9;
        return g9;
    }

    j4.AbstractC2343f g() {
        java.lang.Object[] array = toArray();
        int i9 = j4.AbstractC2343f.f26039c;
        return j4.AbstractC2343f.g(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return j4.r.a(this);
    }
}
