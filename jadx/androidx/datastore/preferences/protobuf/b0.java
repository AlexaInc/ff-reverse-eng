package androidx.datastore.preferences.protobuf;

import j$.util.DesugarCollections;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class b0 extends AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    private List f6476a;

    /* renamed from: b, reason: collision with root package name */
    private Map f6477b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6478c;

    /* renamed from: d, reason: collision with root package name */
    private volatile f f6479d;

    /* renamed from: e, reason: collision with root package name */
    private Map f6480e;

    /* renamed from: f, reason: collision with root package name */
    private volatile c f6481f;

    class a extends b0 {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.t((Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public void r() {
            if (!q()) {
                if (m() > 0) {
                    android.support.v4.media.session.b.a(l(0).getKey());
                    throw null;
                }
                Iterator it = o().iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.r();
        }
    }

    private class c extends f {
        private c() {
            super(b0.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.b0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(b0.this, null);
        }

        /* synthetic */ c(b0 b0Var, a aVar) {
            this();
        }
    }

    private class d implements Comparable, Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        private final Comparable f6486a;

        /* renamed from: b, reason: collision with root package name */
        private Object f6487b;

        d(b0 b0Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f6486a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f6486a, entry.getKey()) && b(this.f6487b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f6487b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f6486a;
            int hashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f6487b;
            return hashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            b0.this.i();
            Object obj2 = this.f6487b;
            this.f6487b = obj;
            return obj2;
        }

        public String toString() {
            return this.f6486a + "=" + this.f6487b;
        }

        d(Comparable comparable, Object obj) {
            this.f6486a = comparable;
            this.f6487b = obj;
        }
    }

    private class f extends AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            b0.this.t((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            b0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = b0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(b0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            b0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b0.this.size();
        }

        /* synthetic */ f(b0 b0Var, a aVar) {
            this();
        }
    }

    /* synthetic */ b0(a aVar) {
        this();
    }

    private int h(Comparable comparable) {
        int i5;
        int size = this.f6476a.size();
        int i6 = size - 1;
        if (i6 >= 0) {
            int compareTo = comparable.compareTo(((d) this.f6476a.get(i6)).getKey());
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
            int compareTo2 = comparable.compareTo(((d) this.f6476a.get(i8)).getKey());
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

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f6478c) {
            throw new UnsupportedOperationException();
        }
    }

    private void k() {
        i();
        if (!this.f6476a.isEmpty() || (this.f6476a instanceof ArrayList)) {
            return;
        }
        this.f6476a = new ArrayList(16);
    }

    private SortedMap p() {
        i();
        if (this.f6477b.isEmpty() && !(this.f6477b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6477b = treeMap;
            this.f6480e = treeMap.descendingMap();
        }
        return (SortedMap) this.f6477b;
    }

    static b0 s() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object u(int i5) {
        i();
        Object value = ((d) this.f6476a.remove(i5)).getValue();
        if (!this.f6477b.isEmpty()) {
            Iterator it = p().entrySet().iterator();
            this.f6476a.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        i();
        if (!this.f6476a.isEmpty()) {
            this.f6476a.clear();
        }
        if (this.f6477b.isEmpty()) {
            return;
        }
        this.f6477b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return h(comparable) >= 0 || this.f6477b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f6479d == null) {
            this.f6479d = new f(this, null);
        }
        return this.f6479d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return super.equals(obj);
        }
        b0 b0Var = (b0) obj;
        int size = size();
        if (size != b0Var.size()) {
            return false;
        }
        int m5 = m();
        if (m5 != b0Var.m()) {
            return entrySet().equals(b0Var.entrySet());
        }
        for (int i5 = 0; i5 < m5; i5++) {
            if (!l(i5).equals(b0Var.l(i5))) {
                return false;
            }
        }
        if (m5 != size) {
            return this.f6477b.equals(b0Var.f6477b);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int h5 = h(comparable);
        return h5 >= 0 ? ((d) this.f6476a.get(h5)).getValue() : this.f6477b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int m5 = m();
        int i5 = 0;
        for (int i6 = 0; i6 < m5; i6++) {
            i5 += ((d) this.f6476a.get(i6)).hashCode();
        }
        return n() > 0 ? i5 + this.f6477b.hashCode() : i5;
    }

    Set j() {
        if (this.f6481f == null) {
            this.f6481f = new c(this, null);
        }
        return this.f6481f;
    }

    public Map.Entry l(int i5) {
        return (Map.Entry) this.f6476a.get(i5);
    }

    public int m() {
        return this.f6476a.size();
    }

    public int n() {
        return this.f6477b.size();
    }

    public Iterable o() {
        return this.f6477b.isEmpty() ? Collections.EMPTY_SET : this.f6477b.entrySet();
    }

    public boolean q() {
        return this.f6478c;
    }

    public void r() {
        if (this.f6478c) {
            return;
        }
        this.f6477b = this.f6477b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(this.f6477b);
        this.f6480e = this.f6480e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(this.f6480e);
        this.f6478c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        i();
        Comparable comparable = (Comparable) obj;
        int h5 = h(comparable);
        if (h5 >= 0) {
            return u(h5);
        }
        if (this.f6477b.isEmpty()) {
            return null;
        }
        return this.f6477b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f6476a.size() + this.f6477b.size();
    }

    public Object t(Comparable comparable, Object obj) {
        i();
        int h5 = h(comparable);
        if (h5 >= 0) {
            return ((d) this.f6476a.get(h5)).setValue(obj);
        }
        k();
        int i5 = -(h5 + 1);
        if (i5 >= 16) {
            return p().put(comparable, obj);
        }
        if (this.f6476a.size() == 16) {
            d dVar = (d) this.f6476a.remove(15);
            p().put(dVar.getKey(), dVar.getValue());
        }
        this.f6476a.add(i5, new d(comparable, obj));
        return null;
    }

    private class b implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        private int f6482a;

        /* renamed from: b, reason: collision with root package name */
        private Iterator f6483b;

        private b() {
            this.f6482a = b0.this.f6476a.size();
        }

        private Iterator a() {
            if (this.f6483b == null) {
                this.f6483b = b0.this.f6480e.entrySet().iterator();
            }
            return this.f6483b;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (a().hasNext()) {
                return (Map.Entry) a().next();
            }
            List list = b0.this.f6476a;
            int i5 = this.f6482a - 1;
            this.f6482a = i5;
            return (Map.Entry) list.get(i5);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i5 = this.f6482a;
            return (i5 > 0 && i5 <= b0.this.f6476a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(b0 b0Var, a aVar) {
            this();
        }
    }

    private class e implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        private int f6489a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f6490b;

        /* renamed from: c, reason: collision with root package name */
        private Iterator f6491c;

        private e() {
            this.f6489a = -1;
        }

        private Iterator a() {
            if (this.f6491c == null) {
                this.f6491c = b0.this.f6477b.entrySet().iterator();
            }
            return this.f6491c;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f6490b = true;
            int i5 = this.f6489a + 1;
            this.f6489a = i5;
            return i5 < b0.this.f6476a.size() ? (Map.Entry) b0.this.f6476a.get(this.f6489a) : (Map.Entry) a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6489a + 1 < b0.this.f6476a.size() || (!b0.this.f6477b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f6490b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f6490b = false;
            b0.this.i();
            if (this.f6489a >= b0.this.f6476a.size()) {
                a().remove();
                return;
            }
            b0 b0Var = b0.this;
            int i5 = this.f6489a;
            this.f6489a = i5 - 1;
            b0Var.u(i5);
        }

        /* synthetic */ e(b0 b0Var, a aVar) {
            this();
        }
    }

    private b0() {
        this.f6476a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f6477b = map;
        this.f6480e = map;
    }
}
