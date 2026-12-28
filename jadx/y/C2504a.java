package y;

import j$.util.Map;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import z.AbstractC2517a;

/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2504a extends i implements Map, java.util.Map {

    /* renamed from: d, reason: collision with root package name */
    C0263a f24021d;

    /* renamed from: e, reason: collision with root package name */
    c f24022e;

    /* renamed from: f, reason: collision with root package name */
    e f24023f;

    /* renamed from: y.a$a, reason: collision with other inner class name */
    final class C0263a extends AbstractSet {
        C0263a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C2504a.this.new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2504a.this.size();
        }
    }

    /* renamed from: y.a$b */
    final class b extends y.e {
        b() {
            super(C2504a.this.size());
        }

        @Override // y.e
        protected Object a(int i5) {
            return C2504a.this.h(i5);
        }

        @Override // y.e
        protected void b(int i5) {
            C2504a.this.j(i5);
        }
    }

    /* renamed from: y.a$d */
    final class d implements Iterator, Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        int f24027a;

        /* renamed from: b, reason: collision with root package name */
        int f24028b = -1;

        /* renamed from: c, reason: collision with root package name */
        boolean f24029c;

        d() {
            this.f24027a = C2504a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f24028b++;
            this.f24029c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f24029c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return AbstractC2517a.c(entry.getKey(), C2504a.this.h(this.f24028b)) && AbstractC2517a.c(entry.getValue(), C2504a.this.l(this.f24028b));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f24029c) {
                return C2504a.this.h(this.f24028b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f24029c) {
                return C2504a.this.l(this.f24028b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f24028b < this.f24027a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f24029c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object h5 = C2504a.this.h(this.f24028b);
            Object l5 = C2504a.this.l(this.f24028b);
            return (h5 == null ? 0 : h5.hashCode()) ^ (l5 != null ? l5.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f24029c) {
                throw new IllegalStateException();
            }
            C2504a.this.j(this.f24028b);
            this.f24028b--;
            this.f24027a--;
            this.f24029c = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f24029c) {
                return C2504a.this.k(this.f24028b, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: y.a$f */
    final class f extends y.e {
        f() {
            super(C2504a.this.size());
        }

        @Override // y.e
        protected Object a(int i5) {
            return C2504a.this.l(i5);
        }

        @Override // y.e
        protected void b(int i5) {
            C2504a.this.j(i5);
        }
    }

    public C2504a() {
    }

    static boolean n(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Map
    public /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.-CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map
    public /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.-CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map
    public /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.-CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // y.i, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // y.i, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        C0263a c0263a = this.f24021d;
        if (c0263a != null) {
            return c0263a;
        }
        C0263a c0263a2 = new C0263a();
        this.f24021d = c0263a2;
        return c0263a2;
    }

    @Override // java.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.-CC.$default$forEach(this, biConsumer);
    }

    @Override // y.i, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    @Override // java.util.Map
    public Set keySet() {
        c cVar = this.f24022e;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f24022e = cVar2;
        return cVar2;
    }

    public boolean m(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.-CC.$default$merge(this, obj, obj2, biFunction);
    }

    public boolean o(Collection collection) {
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean p(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(h(size2))) {
                j(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(java.util.Map map) {
        d(size() + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // y.i, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.-CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.Map
    public Collection values() {
        e eVar = this.f24023f;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f24023f = eVar2;
        return eVar2;
    }

    public C2504a(int i5) {
        super(i5);
    }

    /* renamed from: y.a$c */
    final class c implements Set {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C2504a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C2504a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return C2504a.this.m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C2504a.n(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i5 = 0;
            for (int size = C2504a.this.size() - 1; size >= 0; size--) {
                Object h5 = C2504a.this.h(size);
                i5 += h5 == null ? 0 : h5.hashCode();
            }
            return i5;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C2504a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C2504a.this.new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int f5 = C2504a.this.f(obj);
            if (f5 < 0) {
                return false;
            }
            C2504a.this.j(f5);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return C2504a.this.o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return C2504a.this.p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C2504a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = C2504a.this.size();
            Object[] objArr = new Object[size];
            for (int i5 = 0; i5 < size; i5++) {
                objArr[i5] = C2504a.this.h(i5);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i5 = 0; i5 < size; i5++) {
                objArr[i5] = C2504a.this.h(i5);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* renamed from: y.a$e */
    final class e implements Collection {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C2504a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C2504a.this.c(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C2504a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C2504a.this.new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int c5 = C2504a.this.c(obj);
            if (c5 < 0) {
                return false;
            }
            C2504a.this.j(c5);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = C2504a.this.size();
            int i5 = 0;
            boolean z5 = false;
            while (i5 < size) {
                if (collection.contains(C2504a.this.l(i5))) {
                    C2504a.this.j(i5);
                    i5--;
                    size--;
                    z5 = true;
                }
                i5++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = C2504a.this.size();
            int i5 = 0;
            boolean z5 = false;
            while (i5 < size) {
                if (!collection.contains(C2504a.this.l(i5))) {
                    C2504a.this.j(i5);
                    i5--;
                    size--;
                    z5 = true;
                }
                i5++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public int size() {
            return C2504a.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = C2504a.this.size();
            Object[] objArr = new Object[size];
            for (int i5 = 0; i5 < size; i5++) {
                objArr[i5] = C2504a.this.l(i5);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i5 = 0; i5 < size; i5++) {
                objArr[i5] = C2504a.this.l(i5);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    public C2504a(i iVar) {
        super(iVar);
    }
}
