package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class G extends k4.I implements java.io.Serializable {

    /* renamed from: c, reason: collision with root package name */
    private final transient java.util.Map f26390c;

    /* renamed from: d, reason: collision with root package name */
    private transient int f26391d;

    protected G(java.util.Map map) {
        k4.r.c(map.isEmpty());
        this.f26390c = map;
    }

    static /* bridge */ /* synthetic */ void n(k4.G g9, java.lang.Object obj) {
        java.lang.Object obj2;
        try {
            obj2 = g9.f26390c.remove(obj);
        } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            obj2 = null;
        }
        java.util.Collection collection = (java.util.Collection) obj2;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            g9.f26391d -= size;
        }
    }

    @Override // k4.InterfaceC2598t0
    public final boolean a(java.lang.Object obj, java.lang.Object obj2) {
        java.util.Collection collection = (java.util.Collection) this.f26390c.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f26391d++;
            return true;
        }
        java.util.Collection e9 = e();
        if (!e9.add(obj2)) {
            throw new java.lang.AssertionError("New Collection violated the Collection spec");
        }
        this.f26391d++;
        this.f26390c.put(obj, e9);
        return true;
    }

    @Override // k4.I
    final java.util.Map c() {
        return new k4.C2652y(this, this.f26390c);
    }

    @Override // k4.I
    final java.util.Set d() {
        return new k4.C2387A(this, this.f26390c);
    }

    abstract java.util.Collection e();

    abstract java.util.Collection f(java.lang.Object obj, java.util.Collection collection);

    public final java.util.Collection h(java.lang.Object obj) {
        java.util.Collection collection = (java.util.Collection) this.f26390c.get(obj);
        if (collection == null) {
            collection = e();
        }
        return f(obj, collection);
    }

    final java.util.List j(java.lang.Object obj, java.util.List list, k4.D d9) {
        return list instanceof java.util.RandomAccess ? new k4.C2388B(this, obj, list, d9) : new k4.F(this, obj, list, d9);
    }

    public final void o() {
        java.util.Iterator it = this.f26390c.values().iterator();
        while (it.hasNext()) {
            ((java.util.Collection) it.next()).clear();
        }
        this.f26390c.clear();
        this.f26391d = 0;
    }
}
