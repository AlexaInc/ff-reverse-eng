package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class X extends java.util.AbstractMap implements java.io.Serializable {

    /* renamed from: j, reason: collision with root package name */
    private static final java.lang.Object f26911j = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private transient java.lang.Object f26912a;

    /* renamed from: b, reason: collision with root package name */
    transient int[] f26913b;

    /* renamed from: c, reason: collision with root package name */
    transient java.lang.Object[] f26914c;

    /* renamed from: d, reason: collision with root package name */
    transient java.lang.Object[] f26915d;

    /* renamed from: e, reason: collision with root package name */
    private transient int f26916e;

    /* renamed from: f, reason: collision with root package name */
    private transient int f26917f;

    /* renamed from: g, reason: collision with root package name */
    private transient java.util.Set f26918g;

    /* renamed from: h, reason: collision with root package name */
    private transient java.util.Set f26919h;

    /* renamed from: i, reason: collision with root package name */
    private transient java.util.Collection f26920i;

    X(int i9) {
        u(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A() {
        return (1 << (this.f26916e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B(java.lang.Object obj) {
        if (w()) {
            return -1;
        }
        int a9 = k4.Z.a(obj);
        int A9 = A();
        java.lang.Object obj2 = this.f26912a;
        j$.util.Objects.requireNonNull(obj2);
        int c9 = k4.Y.c(obj2, a9 & A9);
        if (c9 != 0) {
            int i9 = ~A9;
            int i10 = a9 & i9;
            do {
                int i11 = c9 - 1;
                int i12 = c()[i11];
                if ((i12 & i9) == i10 && k4.AbstractC2554p.a(obj, d()[i11])) {
                    return i11;
                }
                c9 = i12 & A9;
            } while (c9 != 0);
        }
        return -1;
    }

    private final int C(int i9, int i10, int i11, int i12) {
        int i13 = i10 - 1;
        java.lang.Object d9 = k4.Y.d(i10);
        if (i12 != 0) {
            k4.Y.e(d9, i11 & i13, i12 + 1);
        }
        java.lang.Object obj = this.f26912a;
        j$.util.Objects.requireNonNull(obj);
        int[] c9 = c();
        for (int i14 = 0; i14 <= i9; i14++) {
            int c10 = k4.Y.c(obj, i14);
            while (c10 != 0) {
                int i15 = c10 - 1;
                int i16 = c9[i15];
                int i17 = ((~i9) & i16) | i14;
                int i18 = i17 & i13;
                int c11 = k4.Y.c(d9, i18);
                k4.Y.e(d9, i18, c10);
                c9[i15] = ((~i13) & i17) | (c11 & i13);
                c10 = i16 & i9;
            }
        }
        this.f26912a = d9;
        E(i13);
        return i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object D(java.lang.Object obj) {
        if (!w()) {
            int A9 = A();
            java.lang.Object obj2 = this.f26912a;
            j$.util.Objects.requireNonNull(obj2);
            int b9 = k4.Y.b(obj, null, A9, obj2, c(), d(), null);
            if (b9 != -1) {
                java.lang.Object obj3 = e()[b9];
                v(b9, A9);
                this.f26917f--;
                t();
                return obj3;
            }
        }
        return f26911j;
    }

    private final void E(int i9) {
        this.f26916e = ((32 - java.lang.Integer.numberOfLeadingZeros(i9)) & 31) | (this.f26916e & (-32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] c() {
        int[] iArr = this.f26913b;
        j$.util.Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object[] d() {
        java.lang.Object[] objArr = this.f26914c;
        j$.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object[] e() {
        java.lang.Object[] objArr = this.f26915d;
        j$.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    static /* synthetic */ java.lang.Object l(k4.X x9, int i9) {
        return x9.d()[i9];
    }

    static /* synthetic */ java.lang.Object n(k4.X x9) {
        java.lang.Object obj = x9.f26912a;
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    static /* synthetic */ java.lang.Object o(k4.X x9, int i9) {
        return x9.e()[i9];
    }

    static /* synthetic */ void s(k4.X x9, int i9, java.lang.Object obj) {
        x9.e()[i9] = obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (w()) {
            return;
        }
        t();
        java.util.Map q9 = q();
        if (q9 != null) {
            this.f26916e = k4.G0.a(size(), 3, 1073741823);
            q9.clear();
            this.f26912a = null;
            this.f26917f = 0;
            return;
        }
        java.util.Arrays.fill(d(), 0, this.f26917f, (java.lang.Object) null);
        java.util.Arrays.fill(e(), 0, this.f26917f, (java.lang.Object) null);
        java.lang.Object obj = this.f26912a;
        j$.util.Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            java.util.Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            java.util.Arrays.fill((short[]) obj, (short) 0);
        } else {
            java.util.Arrays.fill((int[]) obj, 0);
        }
        java.util.Arrays.fill(c(), 0, this.f26917f, 0);
        this.f26917f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object obj) {
        java.util.Map q9 = q();
        return q9 != null ? q9.containsKey(obj) : B(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(java.lang.Object obj) {
        java.util.Map q9 = q();
        if (q9 != null) {
            return q9.containsValue(obj);
        }
        for (int i9 = 0; i9 < this.f26917f; i9++) {
            if (k4.AbstractC2554p.a(obj, e()[i9])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
        java.util.Set set = this.f26919h;
        if (set != null) {
            return set;
        }
        k4.Q q9 = new k4.Q(this);
        this.f26919h = q9;
        return q9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object get(java.lang.Object obj) {
        java.util.Map q9 = q();
        if (q9 != null) {
            return q9.get(obj);
        }
        int B9 = B(obj);
        if (B9 == -1) {
            return null;
        }
        return e()[B9];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    final int j() {
        return isEmpty() ? -1 : 0;
    }

    final int k(int i9) {
        int i10 = i9 + 1;
        if (i10 < this.f26917f) {
            return i10;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set keySet() {
        java.util.Set set = this.f26918g;
        if (set != null) {
            return set;
        }
        k4.U u9 = new k4.U(this);
        this.f26918g = u9;
        return u9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        int min;
        if (w()) {
            k4.r.e(w(), "Arrays already allocated");
            int i9 = this.f26916e;
            int max = java.lang.Math.max(i9 + 1, 2);
            int highestOneBit = java.lang.Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = java.lang.Math.max(4, highestOneBit);
            this.f26912a = k4.Y.d(max2);
            E(max2 - 1);
            this.f26913b = new int[i9];
            this.f26914c = new java.lang.Object[i9];
            this.f26915d = new java.lang.Object[i9];
        }
        java.util.Map q9 = q();
        if (q9 != null) {
            return q9.put(obj, obj2);
        }
        int[] c9 = c();
        java.lang.Object[] d9 = d();
        java.lang.Object[] e9 = e();
        int i10 = this.f26917f;
        int i11 = i10 + 1;
        int a9 = k4.Z.a(obj);
        int A9 = A();
        int i12 = a9 & A9;
        java.lang.Object obj3 = this.f26912a;
        j$.util.Objects.requireNonNull(obj3);
        int c10 = k4.Y.c(obj3, i12);
        if (c10 != 0) {
            int i13 = ~A9;
            int i14 = a9 & i13;
            int i15 = 0;
            while (true) {
                int i16 = c10 - 1;
                int i17 = c9[i16];
                int i18 = i17 & i13;
                if (i18 == i14 && k4.AbstractC2554p.a(obj, d9[i16])) {
                    java.lang.Object obj4 = e9[i16];
                    e9[i16] = obj2;
                    return obj4;
                }
                int i19 = i17 & A9;
                i15++;
                if (i19 != 0) {
                    c10 = i19;
                } else {
                    if (i15 >= 9) {
                        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(A() + 1, 1.0f);
                        int j9 = j();
                        while (j9 >= 0) {
                            linkedHashMap.put(d()[j9], e()[j9]);
                            j9 = k(j9);
                        }
                        this.f26912a = linkedHashMap;
                        this.f26913b = null;
                        this.f26914c = null;
                        this.f26915d = null;
                        t();
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i11 > A9) {
                        A9 = C(A9, k4.Y.a(A9), a9, i10);
                    } else {
                        c9[i16] = (i11 & A9) | i18;
                    }
                }
            }
        } else if (i11 > A9) {
            A9 = C(A9, k4.Y.a(A9), a9, i10);
        } else {
            java.lang.Object obj5 = this.f26912a;
            j$.util.Objects.requireNonNull(obj5);
            k4.Y.e(obj5, i12, i11);
        }
        int length = c().length;
        if (i11 > length && (min = java.lang.Math.min(1073741823, (java.lang.Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f26913b = java.util.Arrays.copyOf(c(), min);
            this.f26914c = java.util.Arrays.copyOf(d(), min);
            this.f26915d = java.util.Arrays.copyOf(e(), min);
        }
        c()[i10] = (~A9) & a9;
        d()[i10] = obj;
        e()[i10] = obj2;
        this.f26917f = i11;
        t();
        return null;
    }

    final java.util.Map q() {
        java.lang.Object obj = this.f26912a;
        if (obj instanceof java.util.Map) {
            return (java.util.Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object remove(java.lang.Object obj) {
        java.util.Map q9 = q();
        if (q9 != null) {
            return q9.remove(obj);
        }
        java.lang.Object D9 = D(obj);
        if (D9 == f26911j) {
            return null;
        }
        return D9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        java.util.Map q9 = q();
        return q9 != null ? q9.size() : this.f26917f;
    }

    final void t() {
        this.f26916e += 32;
    }

    final void u(int i9) {
        this.f26916e = k4.G0.a(i9, 1, 1073741823);
    }

    final void v(int i9, int i10) {
        java.lang.Object obj = this.f26912a;
        j$.util.Objects.requireNonNull(obj);
        int[] c9 = c();
        java.lang.Object[] d9 = d();
        java.lang.Object[] e9 = e();
        int size = size();
        int i11 = size - 1;
        if (i9 >= i11) {
            d9[i9] = null;
            e9[i9] = null;
            c9[i9] = 0;
            return;
        }
        int i12 = i9 + 1;
        java.lang.Object obj2 = d9[i11];
        d9[i9] = obj2;
        e9[i9] = e9[i11];
        d9[i11] = null;
        e9[i11] = null;
        c9[i9] = c9[i11];
        c9[i11] = 0;
        int a9 = k4.Z.a(obj2) & i10;
        int c10 = k4.Y.c(obj, a9);
        if (c10 == size) {
            k4.Y.e(obj, a9, i12);
            return;
        }
        while (true) {
            int i13 = c10 - 1;
            int i14 = c9[i13];
            int i15 = i14 & i10;
            if (i15 == size) {
                c9[i13] = (i14 & (~i10)) | (i10 & i12);
                return;
            }
            c10 = i15;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Collection values() {
        java.util.Collection collection = this.f26920i;
        if (collection != null) {
            return collection;
        }
        k4.W w9 = new k4.W(this);
        this.f26920i = w9;
        return w9;
    }

    final boolean w() {
        return this.f26912a == null;
    }
}
