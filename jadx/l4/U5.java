package l4;

import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U5 extends Q5 {

    /* renamed from: c, reason: collision with root package name */
    private final transient P5 f21205c;

    /* renamed from: d, reason: collision with root package name */
    private final transient Object[] f21206d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f21207e;

    U5(P5 p5, Object[] objArr, int i5, int i6) {
        this.f21205c = p5;
        this.f21206d = objArr;
        this.f21207e = i6;
    }

    @Override // l4.M4
    final int b(Object[] objArr, int i5) {
        return f().b(objArr, 0);
    }

    @Override // l4.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f21205c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // l4.Q5
    final N5 g() {
        return new T5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f21207e;
    }
}
