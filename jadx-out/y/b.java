package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements H7.a, java.util.Collection, java.util.Set {

    /* renamed from: a, reason: collision with root package name */
    private int[] f32830a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object[] f32831b;

    /* renamed from: c, reason: collision with root package name */
    private int f32832c;

    private final class a extends y.e {
        public a() {
            super(y.b.this.f());
        }

        @Override // y.e
        protected java.lang.Object a(int i9) {
            return y.b.this.l(i9);
        }

        @Override // y.e
        protected void b(int i9) {
            y.b.this.g(i9);
        }
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(java.lang.Object obj) {
        int i9;
        int c9;
        int f9 = f();
        if (obj == null) {
            c9 = y.d.d(this);
            i9 = 0;
        } else {
            int hashCode = obj.hashCode();
            i9 = hashCode;
            c9 = y.d.c(this, obj, hashCode);
        }
        if (c9 >= 0) {
            return false;
        }
        int i10 = ~c9;
        if (f9 >= d().length) {
            int i11 = 8;
            if (f9 >= 8) {
                i11 = (f9 >> 1) + f9;
            } else if (f9 < 4) {
                i11 = 4;
            }
            int[] d9 = d();
            java.lang.Object[] c10 = c();
            y.d.a(this, i11);
            if (f9 != f()) {
                throw new java.util.ConcurrentModificationException();
            }
            if (!(d().length == 0)) {
                kotlin.collections.AbstractC2701j.k(d9, d(), 0, 0, d9.length, 6, null);
                kotlin.collections.AbstractC2701j.l(c10, c(), 0, 0, c10.length, 6, null);
            }
        }
        if (i10 < f9) {
            int i12 = i10 + 1;
            kotlin.collections.AbstractC2701j.g(d(), d(), i12, i10, f9);
            kotlin.collections.AbstractC2701j.i(c(), c(), i12, i10, f9);
        }
        if (f9 != f() || i10 >= d().length) {
            throw new java.util.ConcurrentModificationException();
        }
        d()[i10] = i9;
        c()[i10] = obj;
        k(f() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        b(f() + elements.size());
        java.util.Iterator it = elements.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            z9 |= add(it.next());
        }
        return z9;
    }

    public final void b(int i9) {
        int f9 = f();
        if (d().length < i9) {
            int[] d9 = d();
            java.lang.Object[] c9 = c();
            y.d.a(this, i9);
            if (f() > 0) {
                kotlin.collections.AbstractC2701j.k(d9, d(), 0, 0, f(), 6, null);
                kotlin.collections.AbstractC2701j.l(c9, c(), 0, 0, f(), 6, null);
            }
        }
        if (f() != f9) {
            throw new java.util.ConcurrentModificationException();
        }
    }

    public final java.lang.Object[] c() {
        return this.f32831b;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (f() != 0) {
            j(z.AbstractC3490a.f32991a);
            h(z.AbstractC3490a.f32993c);
            k(0);
        }
        if (f() != 0) {
            throw new java.util.ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(java.lang.Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        java.util.Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int[] d() {
        return this.f32830a;
    }

    public int e() {
        return this.f32832c;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof java.util.Set) || size() != ((java.util.Set) obj).size()) {
            return false;
        }
        try {
            int f9 = f();
            for (int i9 = 0; i9 < f9; i9++) {
                if (!((java.util.Set) obj).contains(l(i9))) {
                    return false;
                }
            }
            return true;
        } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            return false;
        }
    }

    public final int f() {
        return this.f32832c;
    }

    public final java.lang.Object g(int i9) {
        int i10;
        java.lang.Object[] objArr;
        int f9 = f();
        java.lang.Object obj = c()[i9];
        if (f9 <= 1) {
            clear();
            return obj;
        }
        int i11 = f9 - 1;
        if (d().length <= 8 || f() >= d().length / 3) {
            if (i9 < i11) {
                int i12 = i9 + 1;
                kotlin.collections.AbstractC2701j.g(d(), d(), i9, i12, f9);
                kotlin.collections.AbstractC2701j.i(c(), c(), i9, i12, f9);
            }
            c()[i11] = null;
        } else {
            int f10 = f() > 8 ? f() + (f() >> 1) : 8;
            int[] d9 = d();
            java.lang.Object[] c9 = c();
            y.d.a(this, f10);
            if (i9 > 0) {
                kotlin.collections.AbstractC2701j.k(d9, d(), 0, 0, i9, 6, null);
                objArr = c9;
                kotlin.collections.AbstractC2701j.l(objArr, c(), 0, 0, i9, 6, null);
                i10 = i9;
            } else {
                i10 = i9;
                objArr = c9;
            }
            if (i10 < i11) {
                int i13 = i10 + 1;
                kotlin.collections.AbstractC2701j.g(d9, d(), i10, i13, f9);
                kotlin.collections.AbstractC2701j.i(objArr, c(), i10, i13, f9);
            }
        }
        if (f9 != f()) {
            throw new java.util.ConcurrentModificationException();
        }
        k(i11);
        return obj;
    }

    public final void h(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.f32831b = objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] d9 = d();
        int f9 = f();
        int i9 = 0;
        for (int i10 = 0; i10 < f9; i10++) {
            i9 += d9[i10];
        }
        return i9;
    }

    public final int indexOf(java.lang.Object obj) {
        return obj == null ? y.d.d(this) : y.d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return f() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator iterator() {
        return new y.b.a();
    }

    public final void j(int[] iArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.f32830a = iArr;
    }

    public final void k(int i9) {
        this.f32832c = i9;
    }

    public final java.lang.Object l(int i9) {
        return c()[i9];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(java.lang.Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        g(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        java.util.Iterator it = elements.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            z9 |= remove(it.next());
        }
        return z9;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z9 = false;
        for (int f9 = f() - 1; -1 < f9; f9--) {
            if (!kotlin.collections.CollectionsKt.F(elements, c()[f9])) {
                g(f9);
                z9 = true;
            }
        }
        return z9;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return e();
    }

    @Override // java.util.Collection, java.util.Set
    public final java.lang.Object[] toArray() {
        return kotlin.collections.AbstractC2701j.n(this.f32831b, 0, this.f32832c);
    }

    public java.lang.String toString() {
        if (isEmpty()) {
            return "{}";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(f() * 14);
        sb.append('{');
        int f9 = f();
        for (int i9 = 0; i9 < f9; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            java.lang.Object l9 = l(i9);
            if (l9 != this) {
                sb.append(l9);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public b(int i9) {
        this.f32830a = z.AbstractC3490a.f32991a;
        this.f32831b = z.AbstractC3490a.f32993c;
        if (i9 > 0) {
            y.d.a(this, i9);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final java.lang.Object[] toArray(java.lang.Object[] array) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        java.lang.Object[] result = y.c.a(array, this.f32832c);
        kotlin.collections.AbstractC2701j.i(this.f32831b, result, 0, 0, this.f32832c);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }

    public /* synthetic */ b(int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9);
    }
}
