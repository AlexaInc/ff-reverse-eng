package androidx.coordinatorlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final V.d f9046a = new V.e(10);

    /* renamed from: b, reason: collision with root package name */
    private final y.i f9047b = new y.i();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.ArrayList f9048c = new java.util.ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final java.util.HashSet f9049d = new java.util.HashSet();

    private void e(java.lang.Object obj, java.util.ArrayList arrayList, java.util.HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new java.lang.RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        java.util.ArrayList arrayList2 = (java.util.ArrayList) this.f9047b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i9 = 0; i9 < size; i9++) {
                e(arrayList2.get(i9), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    private java.util.ArrayList f() {
        java.util.ArrayList arrayList = (java.util.ArrayList) this.f9046a.b();
        return arrayList == null ? new java.util.ArrayList() : arrayList;
    }

    private void k(java.util.ArrayList arrayList) {
        arrayList.clear();
        this.f9046a.a(arrayList);
    }

    public void a(java.lang.Object obj, java.lang.Object obj2) {
        if (!this.f9047b.containsKey(obj) || !this.f9047b.containsKey(obj2)) {
            throw new java.lang.IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        java.util.ArrayList arrayList = (java.util.ArrayList) this.f9047b.get(obj);
        if (arrayList == null) {
            arrayList = f();
            this.f9047b.put(obj, arrayList);
        }
        arrayList.add(obj2);
    }

    public void b(java.lang.Object obj) {
        if (this.f9047b.containsKey(obj)) {
            return;
        }
        this.f9047b.put(obj, null);
    }

    public void c() {
        int size = this.f9047b.size();
        for (int i9 = 0; i9 < size; i9++) {
            java.util.ArrayList arrayList = (java.util.ArrayList) this.f9047b.l(i9);
            if (arrayList != null) {
                k(arrayList);
            }
        }
        this.f9047b.clear();
    }

    public boolean d(java.lang.Object obj) {
        return this.f9047b.containsKey(obj);
    }

    public java.util.List g(java.lang.Object obj) {
        return (java.util.List) this.f9047b.get(obj);
    }

    public java.util.List h(java.lang.Object obj) {
        int size = this.f9047b.size();
        java.util.ArrayList arrayList = null;
        for (int i9 = 0; i9 < size; i9++) {
            java.util.ArrayList arrayList2 = (java.util.ArrayList) this.f9047b.l(i9);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(this.f9047b.h(i9));
            }
        }
        return arrayList;
    }

    public java.util.ArrayList i() {
        this.f9048c.clear();
        this.f9049d.clear();
        int size = this.f9047b.size();
        for (int i9 = 0; i9 < size; i9++) {
            e(this.f9047b.h(i9), this.f9048c, this.f9049d);
        }
        return this.f9048c;
    }

    public boolean j(java.lang.Object obj) {
        int size = this.f9047b.size();
        for (int i9 = 0; i9 < size; i9++) {
            java.util.ArrayList arrayList = (java.util.ArrayList) this.f9047b.l(i9);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
