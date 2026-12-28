package k4;

import j$.util.Set;

/* renamed from: k4.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1800k0 extends AbstractC1712c0 implements Set, java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient AbstractC1767h0 f20437b;

    AbstractC1800k0() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C0.b(this, obj);
    }

    public final AbstractC1767h0 f() {
        AbstractC1767h0 abstractC1767h0 = this.f20437b;
        if (abstractC1767h0 != null) {
            return abstractC1767h0;
        }
        AbstractC1767h0 g5 = g();
        this.f20437b = g5;
        return g5;
    }

    AbstractC1767h0 g() {
        Object[] array = toArray();
        int i5 = AbstractC1767h0.f20417c;
        return AbstractC1767h0.g(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return C0.a(this);
    }
}
