package com.google.common.collect;

import com.google.common.collect.h;
import j$.util.Map;
import j$.util.Objects;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j implements Map, Serializable, java.util.Map {

    /* renamed from: d, reason: collision with root package name */
    static final Map.Entry[] f18305d = new Map.Entry[0];

    /* renamed from: a, reason: collision with root package name */
    private transient k f18306a;

    /* renamed from: b, reason: collision with root package name */
    private transient k f18307b;

    /* renamed from: c, reason: collision with root package name */
    private transient h f18308c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        Comparator f18309a;

        /* renamed from: b, reason: collision with root package name */
        Object[] f18310b;

        /* renamed from: c, reason: collision with root package name */
        int f18311c;

        /* renamed from: d, reason: collision with root package name */
        boolean f18312d;

        /* renamed from: e, reason: collision with root package name */
        C0194a f18313e;

        /* renamed from: com.google.common.collect.j$a$a, reason: collision with other inner class name */
        static final class C0194a {

            /* renamed from: a, reason: collision with root package name */
            private final Object f18314a;

            /* renamed from: b, reason: collision with root package name */
            private final Object f18315b;

            /* renamed from: c, reason: collision with root package name */
            private final Object f18316c;

            C0194a(Object obj, Object obj2, Object obj3) {
                this.f18314a = obj;
                this.f18315b = obj2;
                this.f18316c = obj3;
            }

            IllegalArgumentException a() {
                String valueOf = String.valueOf(this.f18314a);
                String valueOf2 = String.valueOf(this.f18315b);
                String valueOf3 = String.valueOf(this.f18314a);
                String valueOf4 = String.valueOf(this.f18316c);
                StringBuilder sb = new StringBuilder(valueOf.length() + 39 + valueOf2.length() + valueOf3.length() + valueOf4.length());
                sb.append("Multiple entries with same key: ");
                sb.append(valueOf);
                sb.append("=");
                sb.append(valueOf2);
                sb.append(" and ");
                sb.append(valueOf3);
                sb.append("=");
                sb.append(valueOf4);
                return new IllegalArgumentException(sb.toString());
            }
        }

        public a() {
            this(4);
        }

        private j b(boolean z5) {
            Object[] objArr;
            C0194a c0194a;
            C0194a c0194a2;
            if (z5 && (c0194a2 = this.f18313e) != null) {
                throw c0194a2.a();
            }
            int i5 = this.f18311c;
            if (this.f18309a == null) {
                objArr = this.f18310b;
            } else {
                if (this.f18312d) {
                    this.f18310b = Arrays.copyOf(this.f18310b, i5 * 2);
                }
                objArr = this.f18310b;
                if (!z5) {
                    objArr = e(objArr, this.f18311c);
                    if (objArr.length < this.f18310b.length) {
                        i5 = objArr.length >>> 1;
                    }
                }
                j(objArr, i5, this.f18309a);
            }
            this.f18312d = true;
            u o5 = u.o(i5, objArr, this);
            if (!z5 || (c0194a = this.f18313e) == null) {
                return o5;
            }
            throw c0194a.a();
        }

        private void d(int i5) {
            int i6 = i5 * 2;
            Object[] objArr = this.f18310b;
            if (i6 > objArr.length) {
                this.f18310b = Arrays.copyOf(objArr, h.b.a(objArr.length, i6));
                this.f18312d = false;
            }
        }

        private Object[] e(Object[] objArr, int i5) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i6 = i5 - 1; i6 >= 0; i6--) {
                Object obj = objArr[i6 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i6);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i5 - bitSet.cardinality()) * 2];
            int i7 = 0;
            int i8 = 0;
            while (i7 < i5 * 2) {
                if (bitSet.get(i7 >>> 1)) {
                    i7 += 2;
                } else {
                    int i9 = i8 + 1;
                    int i10 = i7 + 1;
                    Object obj2 = objArr[i7];
                    Objects.requireNonNull(obj2);
                    objArr2[i8] = obj2;
                    i8 += 2;
                    i7 += 2;
                    Object obj3 = objArr[i10];
                    Objects.requireNonNull(obj3);
                    objArr2[i9] = obj3;
                }
            }
            return objArr2;
        }

        static void j(Object[] objArr, int i5, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = i6 * 2;
                Object obj = objArr[i7];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i7 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i6] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i5, r.a(comparator).b(o.c()));
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = i8 * 2;
                objArr[i9] = entryArr[i8].getKey();
                objArr[i9 + 1] = entryArr[i8].getValue();
            }
        }

        public j a() {
            return c();
        }

        public j c() {
            return b(true);
        }

        public a f(Object obj, Object obj2) {
            d(this.f18311c + 1);
            d.a(obj, obj2);
            Object[] objArr = this.f18310b;
            int i5 = this.f18311c;
            objArr[i5 * 2] = obj;
            objArr[(i5 * 2) + 1] = obj2;
            this.f18311c = i5 + 1;
            return this;
        }

        public a g(Map.Entry entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a h(Iterable iterable) {
            if (iterable instanceof Collection) {
                d(this.f18311c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                g((Map.Entry) it.next());
            }
            return this;
        }

        public a i(java.util.Map map) {
            return h(map.entrySet());
        }

        a(int i5) {
            this.f18310b = new Object[i5 * 2];
            this.f18311c = 0;
            this.f18312d = false;
        }
    }

    static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        private final Object f18317a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f18318b;

        b(j jVar) {
            Object[] objArr = new Object[jVar.size()];
            Object[] objArr2 = new Object[jVar.size()];
            z it = jVar.entrySet().iterator();
            int i5 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i5] = entry.getKey();
                objArr2[i5] = entry.getValue();
                i5++;
            }
            this.f18317a = objArr;
            this.f18318b = objArr2;
        }

        final Object a() {
            Object[] objArr = (Object[]) this.f18317a;
            Object[] objArr2 = (Object[]) this.f18318b;
            a b5 = b(objArr.length);
            for (int i5 = 0; i5 < objArr.length; i5++) {
                b5.f(objArr[i5], objArr2[i5]);
            }
            return b5.c();
        }

        a b(int i5) {
            return new a(i5);
        }

        final Object readResolve() {
            Object obj = this.f18317a;
            if (!(obj instanceof k)) {
                return a();
            }
            k kVar = (k) obj;
            h hVar = (h) this.f18318b;
            a b5 = b(kVar.size());
            z it = kVar.iterator();
            z it2 = hVar.iterator();
            while (it.hasNext()) {
                b5.f(it.next(), it2.next());
            }
            return b5.c();
        }
    }

    j() {
    }

    public static a c() {
        return new a();
    }

    public static j d(Iterable iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static j j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        d.a(obj, obj2);
        d.a(obj3, obj4);
        d.a(obj5, obj6);
        d.a(obj7, obj8);
        return u.n(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    public static j k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        d.a(obj, obj2);
        d.a(obj3, obj4);
        d.a(obj5, obj6);
        d.a(obj7, obj8);
        d.a(obj9, obj10);
        return u.n(5, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10});
    }

    public static j l(Map.Entry... entryArr) {
        return d(Arrays.asList(entryArr));
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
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

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract k e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return o.a(this, obj);
    }

    abstract k f();

    @Override // java.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.-CC.$default$forEach(this, biConsumer);
    }

    abstract h g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public k entrySet() {
        k kVar = this.f18306a;
        if (kVar != null) {
            return kVar;
        }
        k e5 = e();
        this.f18306a = e5;
        return e5;
    }

    @Override // java.util.Map
    public int hashCode() {
        return w.b(entrySet());
    }

    @Override // java.util.Map
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public k keySet() {
        k kVar = this.f18307b;
        if (kVar != null) {
            return kVar;
        }
        k f5 = f();
        this.f18307b = f5;
        return f5;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public h values() {
        h hVar = this.f18308c;
        if (hVar != null) {
            return hVar;
        }
        h g5 = g();
        this.f18308c = g5;
        return g5;
    }

    @Override // java.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.-CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.-CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map
    public /* synthetic */ boolean remove(Object obj, Object obj2) {
        return Map.-CC.$default$remove(this, obj, obj2);
    }

    @Override // java.util.Map
    public /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.-CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.-CC.$default$replaceAll(this, biFunction);
    }

    public String toString() {
        return o.b(this);
    }

    Object writeReplace() {
        return new b(this);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.-CC.$default$replace(this, obj, obj2, obj3);
    }
}
