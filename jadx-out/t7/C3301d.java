package t7;

/* renamed from: t7.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3301d implements java.util.Map, java.io.Serializable, H7.c {

    /* renamed from: w, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final t7.C3301d.a f30880w = new t7.C3301d.a(null);

    /* renamed from: x, reason: collision with root package name */
    private static final t7.C3301d f30881x;

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Object[] f30882a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object[] f30883b;

    /* renamed from: c, reason: collision with root package name */
    private int[] f30884c;

    /* renamed from: d, reason: collision with root package name */
    private int[] f30885d;

    /* renamed from: e, reason: collision with root package name */
    private int f30886e;

    /* renamed from: f, reason: collision with root package name */
    private int f30887f;

    /* renamed from: g, reason: collision with root package name */
    private int f30888g;

    /* renamed from: h, reason: collision with root package name */
    private int f30889h;

    /* renamed from: i, reason: collision with root package name */
    private int f30890i;

    /* renamed from: j, reason: collision with root package name */
    private t7.C3303f f30891j;

    /* renamed from: k, reason: collision with root package name */
    private t7.C3304g f30892k;

    /* renamed from: l, reason: collision with root package name */
    private t7.C3302e f30893l;

    /* renamed from: v, reason: collision with root package name */
    private boolean f30894v;

    /* renamed from: t7.d$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i9) {
            return java.lang.Integer.highestOneBit(kotlin.ranges.d.b(i9, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i9) {
            return java.lang.Integer.numberOfLeadingZeros(i9) + 1;
        }

        public final t7.C3301d e() {
            return t7.C3301d.f30881x;
        }

        private a() {
        }
    }

    /* renamed from: t7.d$b */
    public static final class b extends t7.C3301d.C0388d implements java.util.Iterator, H7.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t7.C3301d map) {
            super(map);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public t7.C3301d.c next() {
            a();
            if (b() >= d().f30887f) {
                throw new java.util.NoSuchElementException();
            }
            int b9 = b();
            f(b9 + 1);
            g(b9);
            t7.C3301d.c cVar = new t7.C3301d.c(d(), c());
            e();
            return cVar;
        }

        public final void i(java.lang.StringBuilder sb) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sb, "sb");
            if (b() >= d().f30887f) {
                throw new java.util.NoSuchElementException();
            }
            int b9 = b();
            f(b9 + 1);
            g(b9);
            java.lang.Object obj = d().f30882a[c()];
            if (obj == d()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            java.lang.Object[] objArr = d().f30883b;
            kotlin.jvm.internal.Intrinsics.c(objArr);
            java.lang.Object obj2 = objArr[c()];
            if (obj2 == d()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            e();
        }

        public final int j() {
            if (b() >= d().f30887f) {
                throw new java.util.NoSuchElementException();
            }
            int b9 = b();
            f(b9 + 1);
            g(b9);
            java.lang.Object obj = d().f30882a[c()];
            int hashCode = obj != null ? obj.hashCode() : 0;
            java.lang.Object[] objArr = d().f30883b;
            kotlin.jvm.internal.Intrinsics.c(objArr);
            java.lang.Object obj2 = objArr[c()];
            int hashCode2 = hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            e();
            return hashCode2;
        }
    }

    /* renamed from: t7.d$c */
    public static final class c implements java.util.Map.Entry, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private final t7.C3301d f30895a;

        /* renamed from: b, reason: collision with root package name */
        private final int f30896b;

        /* renamed from: c, reason: collision with root package name */
        private final int f30897c;

        public c(t7.C3301d map, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
            this.f30895a = map;
            this.f30896b = i9;
            this.f30897c = map.f30889h;
        }

        private final void a() {
            if (this.f30895a.f30889h != this.f30897c) {
                throw new java.util.ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            return kotlin.jvm.internal.Intrinsics.a(entry.getKey(), getKey()) && kotlin.jvm.internal.Intrinsics.a(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getKey() {
            a();
            return this.f30895a.f30882a[this.f30896b];
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getValue() {
            a();
            java.lang.Object[] objArr = this.f30895a.f30883b;
            kotlin.jvm.internal.Intrinsics.c(objArr);
            return objArr[this.f30896b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            java.lang.Object key = getKey();
            int hashCode = key != null ? key.hashCode() : 0;
            java.lang.Object value = getValue();
            return hashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public java.lang.Object setValue(java.lang.Object obj) {
            a();
            this.f30895a.n();
            java.lang.Object[] l9 = this.f30895a.l();
            int i9 = this.f30896b;
            java.lang.Object obj2 = l9[i9];
            l9[i9] = obj;
            return obj2;
        }

        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* renamed from: t7.d$d, reason: collision with other inner class name */
    public static class C0388d {

        /* renamed from: a, reason: collision with root package name */
        private final t7.C3301d f30898a;

        /* renamed from: b, reason: collision with root package name */
        private int f30899b;

        /* renamed from: c, reason: collision with root package name */
        private int f30900c;

        /* renamed from: d, reason: collision with root package name */
        private int f30901d;

        public C0388d(t7.C3301d map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
            this.f30898a = map;
            this.f30900c = -1;
            this.f30901d = map.f30889h;
            e();
        }

        public final void a() {
            if (this.f30898a.f30889h != this.f30901d) {
                throw new java.util.ConcurrentModificationException();
            }
        }

        public final int b() {
            return this.f30899b;
        }

        public final int c() {
            return this.f30900c;
        }

        public final t7.C3301d d() {
            return this.f30898a;
        }

        public final void e() {
            while (this.f30899b < this.f30898a.f30887f) {
                int[] iArr = this.f30898a.f30884c;
                int i9 = this.f30899b;
                if (iArr[i9] >= 0) {
                    return;
                } else {
                    this.f30899b = i9 + 1;
                }
            }
        }

        public final void f(int i9) {
            this.f30899b = i9;
        }

        public final void g(int i9) {
            this.f30900c = i9;
        }

        public final boolean hasNext() {
            return this.f30899b < this.f30898a.f30887f;
        }

        public final void remove() {
            a();
            if (this.f30900c == -1) {
                throw new java.lang.IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f30898a.n();
            this.f30898a.M(this.f30900c);
            this.f30900c = -1;
            this.f30901d = this.f30898a.f30889h;
        }
    }

    /* renamed from: t7.d$e */
    public static final class e extends t7.C3301d.C0388d implements java.util.Iterator, H7.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(t7.C3301d map) {
            super(map);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            a();
            if (b() >= d().f30887f) {
                throw new java.util.NoSuchElementException();
            }
            int b9 = b();
            f(b9 + 1);
            g(b9);
            java.lang.Object obj = d().f30882a[c()];
            e();
            return obj;
        }
    }

    /* renamed from: t7.d$f */
    public static final class f extends t7.C3301d.C0388d implements java.util.Iterator, H7.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(t7.C3301d map) {
            super(map);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            a();
            if (b() >= d().f30887f) {
                throw new java.util.NoSuchElementException();
            }
            int b9 = b();
            f(b9 + 1);
            g(b9);
            java.lang.Object[] objArr = d().f30883b;
            kotlin.jvm.internal.Intrinsics.c(objArr);
            java.lang.Object obj = objArr[c()];
            e();
            return obj;
        }
    }

    static {
        t7.C3301d c3301d = new t7.C3301d(0);
        c3301d.f30894v = true;
        f30881x = c3301d;
    }

    private C3301d(java.lang.Object[] objArr, java.lang.Object[] objArr2, int[] iArr, int[] iArr2, int i9, int i10) {
        this.f30882a = objArr;
        this.f30883b = objArr2;
        this.f30884c = iArr;
        this.f30885d = iArr2;
        this.f30886e = i9;
        this.f30887f = i10;
        this.f30888g = f30880w.d(z());
    }

    private final int D(java.lang.Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f30888g;
    }

    private final boolean G(java.util.Collection collection) {
        boolean z9 = false;
        if (collection.isEmpty()) {
            return false;
        }
        t(collection.size());
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (H((java.util.Map.Entry) it.next())) {
                z9 = true;
            }
        }
        return z9;
    }

    private final boolean H(java.util.Map.Entry entry) {
        int k9 = k(entry.getKey());
        java.lang.Object[] l9 = l();
        if (k9 >= 0) {
            l9[k9] = entry.getValue();
            return true;
        }
        int i9 = (-k9) - 1;
        if (kotlin.jvm.internal.Intrinsics.a(entry.getValue(), l9[i9])) {
            return false;
        }
        l9[i9] = entry.getValue();
        return true;
    }

    private final boolean I(int i9) {
        int D9 = D(this.f30882a[i9]);
        int i10 = this.f30886e;
        while (true) {
            int[] iArr = this.f30885d;
            if (iArr[D9] == 0) {
                iArr[D9] = i9 + 1;
                this.f30884c[i9] = D9;
                return true;
            }
            i10--;
            if (i10 < 0) {
                return false;
            }
            D9 = D9 == 0 ? z() - 1 : D9 - 1;
        }
    }

    private final void J() {
        this.f30889h++;
    }

    private final void K(int i9) {
        J();
        int i10 = 0;
        if (this.f30887f > size()) {
            o(false);
        }
        this.f30885d = new int[i9];
        this.f30888g = f30880w.d(i9);
        while (i10 < this.f30887f) {
            int i11 = i10 + 1;
            if (!I(i10)) {
                throw new java.lang.IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i10 = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(int i9) {
        t7.AbstractC3300c.f(this.f30882a, i9);
        java.lang.Object[] objArr = this.f30883b;
        if (objArr != null) {
            t7.AbstractC3300c.f(objArr, i9);
        }
        N(this.f30884c[i9]);
        this.f30884c[i9] = -1;
        this.f30890i = size() - 1;
        J();
    }

    private final void N(int i9) {
        int d9 = kotlin.ranges.d.d(this.f30886e * 2, z() / 2);
        int i10 = 0;
        int i11 = i9;
        do {
            i9 = i9 == 0 ? z() - 1 : i9 - 1;
            i10++;
            if (i10 > this.f30886e) {
                this.f30885d[i11] = 0;
                return;
            }
            int[] iArr = this.f30885d;
            int i12 = iArr[i9];
            if (i12 == 0) {
                iArr[i11] = 0;
                return;
            }
            if (i12 < 0) {
                iArr[i11] = -1;
            } else {
                int i13 = i12 - 1;
                if (((D(this.f30882a[i13]) - i9) & (z() - 1)) >= i10) {
                    this.f30885d[i11] = i12;
                    this.f30884c[i13] = i11;
                }
                d9--;
            }
            i11 = i9;
            i10 = 0;
            d9--;
        } while (d9 >= 0);
        this.f30885d[i11] = -1;
    }

    private final boolean Q(int i9) {
        int x9 = x();
        int i10 = this.f30887f;
        int i11 = x9 - i10;
        int size = i10 - size();
        return i11 < i9 && i11 + size >= i9 && size >= x() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object[] l() {
        java.lang.Object[] objArr = this.f30883b;
        if (objArr != null) {
            return objArr;
        }
        java.lang.Object[] d9 = t7.AbstractC3300c.d(x());
        this.f30883b = d9;
        return d9;
    }

    private final void o(boolean z9) {
        int i9;
        java.lang.Object[] objArr = this.f30883b;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i9 = this.f30887f;
            if (i10 >= i9) {
                break;
            }
            int[] iArr = this.f30884c;
            int i12 = iArr[i10];
            if (i12 >= 0) {
                java.lang.Object[] objArr2 = this.f30882a;
                objArr2[i11] = objArr2[i10];
                if (objArr != null) {
                    objArr[i11] = objArr[i10];
                }
                if (z9) {
                    iArr[i11] = i12;
                    this.f30885d[i12] = i11 + 1;
                }
                i11++;
            }
            i10++;
        }
        t7.AbstractC3300c.g(this.f30882a, i11, i9);
        if (objArr != null) {
            t7.AbstractC3300c.g(objArr, i11, this.f30887f);
        }
        this.f30887f = i11;
    }

    private final boolean r(java.util.Map map) {
        return size() == map.size() && p(map.entrySet());
    }

    private final void s(int i9) {
        if (i9 < 0) {
            throw new java.lang.OutOfMemoryError();
        }
        if (i9 > x()) {
            int e9 = kotlin.collections.AbstractC2695d.f27342a.e(x(), i9);
            this.f30882a = t7.AbstractC3300c.e(this.f30882a, e9);
            java.lang.Object[] objArr = this.f30883b;
            this.f30883b = objArr != null ? t7.AbstractC3300c.e(objArr, e9) : null;
            int[] copyOf = java.util.Arrays.copyOf(this.f30884c, e9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            this.f30884c = copyOf;
            int c9 = f30880w.c(e9);
            if (c9 > z()) {
                K(c9);
            }
        }
    }

    private final void t(int i9) {
        if (Q(i9)) {
            o(true);
        } else {
            s(this.f30887f + i9);
        }
    }

    private final int v(java.lang.Object obj) {
        int D9 = D(obj);
        int i9 = this.f30886e;
        while (true) {
            int i10 = this.f30885d[D9];
            if (i10 == 0) {
                return -1;
            }
            if (i10 > 0) {
                int i11 = i10 - 1;
                if (kotlin.jvm.internal.Intrinsics.a(this.f30882a[i11], obj)) {
                    return i11;
                }
            }
            i9--;
            if (i9 < 0) {
                return -1;
            }
            D9 = D9 == 0 ? z() - 1 : D9 - 1;
        }
    }

    private final int w(java.lang.Object obj) {
        int i9 = this.f30887f;
        while (true) {
            i9--;
            if (i9 < 0) {
                return -1;
            }
            if (this.f30884c[i9] >= 0) {
                java.lang.Object[] objArr = this.f30883b;
                kotlin.jvm.internal.Intrinsics.c(objArr);
                if (kotlin.jvm.internal.Intrinsics.a(objArr[i9], obj)) {
                    return i9;
                }
            }
        }
    }

    private final java.lang.Object writeReplace() {
        if (this.f30894v) {
            return new t7.C3306i(this);
        }
        throw new java.io.NotSerializableException("The map cannot be serialized while it is being built.");
    }

    private final int z() {
        return this.f30885d.length;
    }

    public java.util.Set A() {
        t7.C3303f c3303f = this.f30891j;
        if (c3303f != null) {
            return c3303f;
        }
        t7.C3303f c3303f2 = new t7.C3303f(this);
        this.f30891j = c3303f2;
        return c3303f2;
    }

    public int B() {
        return this.f30890i;
    }

    public java.util.Collection C() {
        t7.C3304g c3304g = this.f30892k;
        if (c3304g != null) {
            return c3304g;
        }
        t7.C3304g c3304g2 = new t7.C3304g(this);
        this.f30892k = c3304g2;
        return c3304g2;
    }

    public final boolean E() {
        return this.f30894v;
    }

    public final t7.C3301d.e F() {
        return new t7.C3301d.e(this);
    }

    public final boolean L(java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "entry");
        n();
        int v9 = v(entry.getKey());
        if (v9 < 0) {
            return false;
        }
        java.lang.Object[] objArr = this.f30883b;
        kotlin.jvm.internal.Intrinsics.c(objArr);
        if (!kotlin.jvm.internal.Intrinsics.a(objArr[v9], entry.getValue())) {
            return false;
        }
        M(v9);
        return true;
    }

    public final boolean O(java.lang.Object obj) {
        n();
        int v9 = v(obj);
        if (v9 < 0) {
            return false;
        }
        M(v9);
        return true;
    }

    public final boolean P(java.lang.Object obj) {
        n();
        int w9 = w(obj);
        if (w9 < 0) {
            return false;
        }
        M(w9);
        return true;
    }

    public final t7.C3301d.f R() {
        return new t7.C3301d.f(this);
    }

    @Override // java.util.Map
    public void clear() {
        n();
        int i9 = this.f30887f - 1;
        if (i9 >= 0) {
            int i10 = 0;
            while (true) {
                int[] iArr = this.f30884c;
                int i11 = iArr[i10];
                if (i11 >= 0) {
                    this.f30885d[i11] = 0;
                    iArr[i10] = -1;
                }
                if (i10 == i9) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        t7.AbstractC3300c.g(this.f30882a, 0, this.f30887f);
        java.lang.Object[] objArr = this.f30883b;
        if (objArr != null) {
            t7.AbstractC3300c.g(objArr, 0, this.f30887f);
        }
        this.f30890i = 0;
        this.f30887f = 0;
        J();
    }

    @Override // java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return v(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(java.lang.Object obj) {
        return w(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Set entrySet() {
        return y();
    }

    @Override // java.util.Map
    public boolean equals(java.lang.Object obj) {
        if (obj != this) {
            return (obj instanceof java.util.Map) && r((java.util.Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public java.lang.Object get(java.lang.Object obj) {
        int v9 = v(obj);
        if (v9 < 0) {
            return null;
        }
        java.lang.Object[] objArr = this.f30883b;
        kotlin.jvm.internal.Intrinsics.c(objArr);
        return objArr[v9];
    }

    @Override // java.util.Map
    public int hashCode() {
        t7.C3301d.b u9 = u();
        int i9 = 0;
        while (u9.hasNext()) {
            i9 += u9.j();
        }
        return i9;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public final int k(java.lang.Object obj) {
        n();
        while (true) {
            int D9 = D(obj);
            int d9 = kotlin.ranges.d.d(this.f30886e * 2, z() / 2);
            int i9 = 0;
            while (true) {
                int i10 = this.f30885d[D9];
                if (i10 <= 0) {
                    if (this.f30887f < x()) {
                        int i11 = this.f30887f;
                        int i12 = i11 + 1;
                        this.f30887f = i12;
                        this.f30882a[i11] = obj;
                        this.f30884c[i11] = D9;
                        this.f30885d[D9] = i12;
                        this.f30890i = size() + 1;
                        J();
                        if (i9 > this.f30886e) {
                            this.f30886e = i9;
                        }
                        return i11;
                    }
                    t(1);
                } else {
                    if (kotlin.jvm.internal.Intrinsics.a(this.f30882a[i10 - 1], obj)) {
                        return -i10;
                    }
                    i9++;
                    if (i9 > d9) {
                        K(z() * 2);
                        break;
                    }
                    D9 = D9 == 0 ? z() - 1 : D9 - 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Set keySet() {
        return A();
    }

    public final java.util.Map m() {
        n();
        this.f30894v = true;
        if (size() > 0) {
            return this;
        }
        t7.C3301d c3301d = f30881x;
        kotlin.jvm.internal.Intrinsics.d(c3301d, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c3301d;
    }

    public final void n() {
        if (this.f30894v) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public final boolean p(java.util.Collection m9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(m9, "m");
        for (java.lang.Object obj : m9) {
            if (obj != null) {
                try {
                    if (!q((java.util.Map.Entry) obj)) {
                    }
                } catch (java.lang.ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        n();
        int k9 = k(obj);
        java.lang.Object[] l9 = l();
        if (k9 >= 0) {
            l9[k9] = obj2;
            return null;
        }
        int i9 = (-k9) - 1;
        java.lang.Object obj3 = l9[i9];
        l9[i9] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(java.util.Map from) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(from, "from");
        n();
        G(from.entrySet());
    }

    public final boolean q(java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "entry");
        int v9 = v(entry.getKey());
        if (v9 < 0) {
            return false;
        }
        java.lang.Object[] objArr = this.f30883b;
        kotlin.jvm.internal.Intrinsics.c(objArr);
        return kotlin.jvm.internal.Intrinsics.a(objArr[v9], entry.getValue());
    }

    @Override // java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        n();
        int v9 = v(obj);
        if (v9 < 0) {
            return null;
        }
        java.lang.Object[] objArr = this.f30883b;
        kotlin.jvm.internal.Intrinsics.c(objArr);
        java.lang.Object obj2 = objArr[v9];
        M(v9);
        return obj2;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return B();
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder((size() * 3) + 2);
        sb.append("{");
        t7.C3301d.b u9 = u();
        int i9 = 0;
        while (u9.hasNext()) {
            if (i9 > 0) {
                sb.append(", ");
            }
            u9.i(sb);
            i9++;
        }
        sb.append("}");
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final t7.C3301d.b u() {
        return new t7.C3301d.b(this);
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Collection values() {
        return C();
    }

    public final int x() {
        return this.f30882a.length;
    }

    public java.util.Set y() {
        t7.C3302e c3302e = this.f30893l;
        if (c3302e != null) {
            return c3302e;
        }
        t7.C3302e c3302e2 = new t7.C3302e(this);
        this.f30893l = c3302e2;
        return c3302e2;
    }

    public C3301d() {
        this(8);
    }

    public C3301d(int i9) {
        this(t7.AbstractC3300c.d(i9), null, new int[i9], new int[f30880w.c(i9)], 2, 0);
    }
}
