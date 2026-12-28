package g4;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v extends r {

    /* renamed from: c, reason: collision with root package name */
    final transient Object f18981c;

    v(Object obj) {
        obj.getClass();
        this.f18981c = obj;
    }

    @Override // g4.n
    final int b(Object[] objArr, int i5) {
        objArr[0] = this.f18981c;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f18981c.equals(obj);
    }

    @Override // g4.r, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f18981c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new s(this.f18981c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f18981c.toString() + "]";
    }
}
