package k4;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: k4.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1952y extends AbstractC1876r0 {

    /* renamed from: c, reason: collision with root package name */
    final transient Map f20616c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ G f20617d;

    C1952y(G g5, Map map) {
        this.f20617d = g5;
        this.f20616c = map;
    }

    @Override // k4.AbstractC1876r0
    protected final Set c() {
        return new C1930w(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Map map;
        G g5 = this.f20617d;
        Map map2 = this.f20616c;
        map = g5.f19814c;
        if (map2 == map) {
            g5.o();
        } else {
            AbstractC1811l0.a(new C1941x(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return AbstractC1887s0.b(this.f20616c, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Collection get(Object obj) {
        Collection collection = (Collection) AbstractC1887s0.a(this.f20616c, obj);
        if (collection == null) {
            return null;
        }
        return this.f20617d.f(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f20616c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f20616c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f20617d.i();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        int i5;
        Collection collection = (Collection) this.f20616c.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection e5 = this.f20617d.e();
        e5.addAll(collection);
        G g5 = this.f20617d;
        i5 = g5.f19815d;
        g5.f19815d = i5 - collection.size();
        collection.clear();
        return e5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f20616c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f20616c.toString();
    }
}
