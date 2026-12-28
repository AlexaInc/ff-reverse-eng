package k4;

import java.util.Iterator;
import java.util.Map;

/* renamed from: k4.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1942x0 extends AbstractC1800k0 {

    /* renamed from: c, reason: collision with root package name */
    private final transient AbstractC1789j0 f20583c;

    /* renamed from: d, reason: collision with root package name */
    private final transient Object[] f20584d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f20585e = 1;

    C1942x0(AbstractC1789j0 abstractC1789j0, Object[] objArr, int i5, int i6) {
        this.f20583c = abstractC1789j0;
        this.f20584d = objArr;
    }

    @Override // k4.AbstractC1712c0
    final int b(Object[] objArr, int i5) {
        return f().b(objArr, i5);
    }

    @Override // k4.AbstractC1712c0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f20583c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // k4.AbstractC1800k0
    final AbstractC1767h0 g() {
        return new C1931w0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20585e;
    }
}
