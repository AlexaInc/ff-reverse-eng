package k4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: k4.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1941x implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    final Iterator f20580a;

    /* renamed from: b, reason: collision with root package name */
    Collection f20581b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1952y f20582c;

    C1941x(C1952y c1952y) {
        this.f20582c = c1952y;
        this.f20580a = c1952y.f20616c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20580a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f20580a.next();
        this.f20581b = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new C1723d0(key, this.f20582c.f20617d.f(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i5;
        r.e(this.f20581b != null, "no calls to next() since the last call to remove()");
        this.f20580a.remove();
        G g5 = this.f20582c.f20617d;
        i5 = g5.f19815d;
        g5.f19815d = i5 - this.f20581b.size();
        this.f20581b.clear();
        this.f20581b = null;
    }
}
