package androidx.coordinatorlayout.widget;

import V.d;
import V.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import y.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final d f6080a = new e(10);

    /* renamed from: b, reason: collision with root package name */
    private final i f6081b = new i();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f6082c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet f6083d = new HashSet();

    private void e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f6081b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i5 = 0; i5 < size; i5++) {
                e(arrayList2.get(i5), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    private ArrayList f() {
        ArrayList arrayList = (ArrayList) this.f6080a.b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    private void k(ArrayList arrayList) {
        arrayList.clear();
        this.f6080a.a(arrayList);
    }

    public void a(Object obj, Object obj2) {
        if (!this.f6081b.containsKey(obj) || !this.f6081b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayList = (ArrayList) this.f6081b.get(obj);
        if (arrayList == null) {
            arrayList = f();
            this.f6081b.put(obj, arrayList);
        }
        arrayList.add(obj2);
    }

    public void b(Object obj) {
        if (this.f6081b.containsKey(obj)) {
            return;
        }
        this.f6081b.put(obj, null);
    }

    public void c() {
        int size = this.f6081b.size();
        for (int i5 = 0; i5 < size; i5++) {
            ArrayList arrayList = (ArrayList) this.f6081b.l(i5);
            if (arrayList != null) {
                k(arrayList);
            }
        }
        this.f6081b.clear();
    }

    public boolean d(Object obj) {
        return this.f6081b.containsKey(obj);
    }

    public List g(Object obj) {
        return (List) this.f6081b.get(obj);
    }

    public List h(Object obj) {
        int size = this.f6081b.size();
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < size; i5++) {
            ArrayList arrayList2 = (ArrayList) this.f6081b.l(i5);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f6081b.h(i5));
            }
        }
        return arrayList;
    }

    public ArrayList i() {
        this.f6082c.clear();
        this.f6083d.clear();
        int size = this.f6081b.size();
        for (int i5 = 0; i5 < size; i5++) {
            e(this.f6081b.h(i5), this.f6082c, this.f6083d);
        }
        return this.f6082c;
    }

    public boolean j(Object obj) {
        int size = this.f6081b.size();
        for (int i5 = 0; i5 < size; i5++) {
            ArrayList arrayList = (ArrayList) this.f6081b.l(i5);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
