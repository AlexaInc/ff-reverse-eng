package com.google.android.gms.internal.drive;

import j$.util.DesugarCollections;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class F1 extends AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    private final int f13747a;

    /* renamed from: b, reason: collision with root package name */
    private List f13748b;

    /* renamed from: c, reason: collision with root package name */
    private Map f13749c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13750d;

    /* renamed from: e, reason: collision with root package name */
    private volatile O1 f13751e;

    /* renamed from: f, reason: collision with root package name */
    private Map f13752f;

    /* renamed from: g, reason: collision with root package name */
    private volatile I1 f13753g;

    private F1(int i5) {
        this.f13747a = i5;
        this.f13748b = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f13749c = map;
        this.f13752f = map;
    }

    private final int d(Comparable comparable) {
        int i5;
        int size = this.f13748b.size();
        int i6 = size - 1;
        if (i6 >= 0) {
            int compareTo = comparable.compareTo((Comparable) ((M1) this.f13748b.get(i6)).getKey());
            if (compareTo > 0) {
                i5 = size + 1;
                return -i5;
            }
            if (compareTo == 0) {
                return i6;
            }
        }
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) / 2;
            int compareTo2 = comparable.compareTo((Comparable) ((M1) this.f13748b.get(i8)).getKey());
            if (compareTo2 < 0) {
                i6 = i8 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i8;
                }
                i7 = i8 + 1;
            }
        }
        i5 = i7 + 1;
        return -i5;
    }

    static F1 h(int i5) {
        return new G1(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j(int i5) {
        r();
        Object value = ((M1) this.f13748b.remove(i5)).getValue();
        if (!this.f13749c.isEmpty()) {
            Iterator it = s().entrySet().iterator();
            this.f13748b.add(new M1(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        if (this.f13750d) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap s() {
        r();
        if (this.f13749c.isEmpty() && !(this.f13749c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f13749c = treeMap;
            this.f13752f = treeMap.descendingMap();
        }
        return (SortedMap) this.f13749c;
    }

    public final boolean c() {
        return this.f13750d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        r();
        if (!this.f13748b.isEmpty()) {
            this.f13748b.clear();
        }
        if (this.f13749c.isEmpty()) {
            return;
        }
        this.f13749c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return d(comparable) >= 0 || this.f13749c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f13751e == null) {
            this.f13751e = new O1(this, null);
        }
        return this.f13751e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F1)) {
            return super.equals(obj);
        }
        F1 f12 = (F1) obj;
        int size = size();
        if (size != f12.size()) {
            return false;
        }
        int o5 = o();
        if (o5 != f12.o()) {
            return entrySet().equals(f12.entrySet());
        }
        for (int i5 = 0; i5 < o5; i5++) {
            if (!i(i5).equals(f12.i(i5))) {
                return false;
            }
        }
        if (o5 != size) {
            return this.f13749c.equals(f12.f13749c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        r();
        int d5 = d(comparable);
        if (d5 >= 0) {
            return ((M1) this.f13748b.get(d5)).setValue(obj);
        }
        r();
        if (this.f13748b.isEmpty() && !(this.f13748b instanceof ArrayList)) {
            this.f13748b = new ArrayList(this.f13747a);
        }
        int i5 = -(d5 + 1);
        if (i5 >= this.f13747a) {
            return s().put(comparable, obj);
        }
        int size = this.f13748b.size();
        int i6 = this.f13747a;
        if (size == i6) {
            M1 m12 = (M1) this.f13748b.remove(i6 - 1);
            s().put((Comparable) m12.getKey(), m12.getValue());
        }
        this.f13748b.add(i5, new M1(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int d5 = d(comparable);
        return d5 >= 0 ? ((M1) this.f13748b.get(d5)).getValue() : this.f13749c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int o5 = o();
        int i5 = 0;
        for (int i6 = 0; i6 < o5; i6++) {
            i5 += ((M1) this.f13748b.get(i6)).hashCode();
        }
        return this.f13749c.size() > 0 ? i5 + this.f13749c.hashCode() : i5;
    }

    public final Map.Entry i(int i5) {
        return (Map.Entry) this.f13748b.get(i5);
    }

    public void l() {
        if (this.f13750d) {
            return;
        }
        this.f13749c = this.f13749c.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(this.f13749c);
        this.f13752f = this.f13752f.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(this.f13752f);
        this.f13750d = true;
    }

    public final int o() {
        return this.f13748b.size();
    }

    public final Iterable p() {
        return this.f13749c.isEmpty() ? J1.a() : this.f13749c.entrySet();
    }

    final Set q() {
        if (this.f13753g == null) {
            this.f13753g = new I1(this, null);
        }
        return this.f13753g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        r();
        Comparable comparable = (Comparable) obj;
        int d5 = d(comparable);
        if (d5 >= 0) {
            return j(d5);
        }
        if (this.f13749c.isEmpty()) {
            return null;
        }
        return this.f13749c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f13748b.size() + this.f13749c.size();
    }

    /* synthetic */ F1(int i5, G1 g12) {
        this(i5);
    }
}
