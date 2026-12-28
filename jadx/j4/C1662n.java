package j4;

import java.util.Iterator;
import java.util.Map;

/* renamed from: j4.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1662n extends AbstractC1658j {

    /* renamed from: c, reason: collision with root package name */
    private final transient AbstractC1657i f19535c;

    /* renamed from: d, reason: collision with root package name */
    private final transient Object[] f19536d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f19537e;

    C1662n(AbstractC1657i abstractC1657i, Object[] objArr, int i5, int i6) {
        this.f19535c = abstractC1657i;
        this.f19536d = objArr;
        this.f19537e = i6;
    }

    @Override // j4.AbstractC1651c
    final int b(Object[] objArr, int i5) {
        return f().b(objArr, 0);
    }

    @Override // j4.AbstractC1651c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f19535c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // j4.AbstractC1658j
    final AbstractC1654f g() {
        return new C1661m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19537e;
    }
}
