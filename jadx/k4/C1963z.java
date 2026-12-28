package k4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: k4.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1963z implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    Map.Entry f20631a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f20632b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1687A f20633c;

    C1963z(C1687A c1687a, Iterator it) {
        this.f20632b = it;
        this.f20633c = c1687a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20632b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f20632b.next();
        this.f20631a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i5;
        r.e(this.f20631a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f20631a.getValue();
        this.f20632b.remove();
        G g5 = this.f20633c.f19636b;
        i5 = g5.f19815d;
        g5.f19815d = i5 - collection.size();
        collection.clear();
        this.f20631a = null;
    }
}
