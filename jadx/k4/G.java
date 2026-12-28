package k4;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class G extends I implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    private final transient Map f19814c;

    /* renamed from: d, reason: collision with root package name */
    private transient int f19815d;

    protected G(Map map) {
        r.c(map.isEmpty());
        this.f19814c = map;
    }

    static /* bridge */ /* synthetic */ void n(G g5, Object obj) {
        Object obj2;
        try {
            obj2 = g5.f19814c.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            g5.f19815d -= size;
        }
    }

    @Override // k4.InterfaceC1898t0
    public final boolean a(Object obj, Object obj2) {
        Collection collection = (Collection) this.f19814c.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f19815d++;
            return true;
        }
        Collection e5 = e();
        if (!e5.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f19815d++;
        this.f19814c.put(obj, e5);
        return true;
    }

    @Override // k4.I
    final Map c() {
        return new C1952y(this, this.f19814c);
    }

    @Override // k4.I
    final Set d() {
        return new C1687A(this, this.f19814c);
    }

    abstract Collection e();

    abstract Collection f(Object obj, Collection collection);

    public final Collection h(Object obj) {
        Collection collection = (Collection) this.f19814c.get(obj);
        if (collection == null) {
            collection = e();
        }
        return f(obj, collection);
    }

    final List j(Object obj, List list, D d5) {
        return list instanceof RandomAccess ? new C1688B(this, obj, list, d5) : new F(this, obj, list, d5);
    }

    public final void o() {
        Iterator it = this.f19814c.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f19814c.clear();
        this.f19815d = 0;
    }
}
