package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private int[] f32851a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object[] f32852b;

    /* renamed from: c, reason: collision with root package name */
    private int f32853c;

    public i() {
        this(0, 1, null);
    }

    private final int e(java.lang.Object obj, int i9) {
        int i10 = this.f32853c;
        if (i10 == 0) {
            return -1;
        }
        int a9 = z.AbstractC3490a.a(this.f32851a, i10, i9);
        if (a9 < 0 || kotlin.jvm.internal.Intrinsics.a(obj, this.f32852b[a9 << 1])) {
            return a9;
        }
        int i11 = a9 + 1;
        while (i11 < i10 && this.f32851a[i11] == i9) {
            if (kotlin.jvm.internal.Intrinsics.a(obj, this.f32852b[i11 << 1])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = a9 - 1; i12 >= 0 && this.f32851a[i12] == i9; i12--) {
            if (kotlin.jvm.internal.Intrinsics.a(obj, this.f32852b[i12 << 1])) {
                return i12;
            }
        }
        return ~i11;
    }

    private final int g() {
        int i9 = this.f32853c;
        if (i9 == 0) {
            return -1;
        }
        int a9 = z.AbstractC3490a.a(this.f32851a, i9, 0);
        if (a9 < 0 || this.f32852b[a9 << 1] == null) {
            return a9;
        }
        int i10 = a9 + 1;
        while (i10 < i9 && this.f32851a[i10] == 0) {
            if (this.f32852b[i10 << 1] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = a9 - 1; i11 >= 0 && this.f32851a[i11] == 0; i11--) {
            if (this.f32852b[i11 << 1] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final int c(java.lang.Object obj) {
        int i9 = this.f32853c * 2;
        java.lang.Object[] objArr = this.f32852b;
        if (obj == null) {
            for (int i10 = 1; i10 < i9; i10 += 2) {
                if (objArr[i10] == null) {
                    return i10 >> 1;
                }
            }
            return -1;
        }
        for (int i11 = 1; i11 < i9; i11 += 2) {
            if (kotlin.jvm.internal.Intrinsics.a(obj, objArr[i11])) {
                return i11 >> 1;
            }
        }
        return -1;
    }

    public void clear() {
        if (this.f32853c > 0) {
            this.f32851a = z.AbstractC3490a.f32991a;
            this.f32852b = z.AbstractC3490a.f32993c;
            this.f32853c = 0;
        }
        if (this.f32853c > 0) {
            throw new java.util.ConcurrentModificationException();
        }
    }

    public boolean containsKey(java.lang.Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(java.lang.Object obj) {
        return c(obj) >= 0;
    }

    public void d(int i9) {
        int i10 = this.f32853c;
        int[] iArr = this.f32851a;
        if (iArr.length < i9) {
            int[] copyOf = java.util.Arrays.copyOf(iArr, i9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f32851a = copyOf;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(this.f32852b, i9 * 2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f32852b = copyOf2;
        }
        if (this.f32853c != i10) {
            throw new java.util.ConcurrentModificationException();
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof y.i) {
                if (size() != ((y.i) obj).size()) {
                    return false;
                }
                y.i iVar = (y.i) obj;
                int i9 = this.f32853c;
                for (int i10 = 0; i10 < i9; i10++) {
                    java.lang.Object h9 = h(i10);
                    java.lang.Object l9 = l(i10);
                    java.lang.Object obj2 = iVar.get(h9);
                    if (l9 == null) {
                        if (obj2 != null || !iVar.containsKey(h9)) {
                            return false;
                        }
                    } else if (!kotlin.jvm.internal.Intrinsics.a(l9, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof java.util.Map) || size() != ((java.util.Map) obj).size()) {
                return false;
            }
            int i11 = this.f32853c;
            for (int i12 = 0; i12 < i11; i12++) {
                java.lang.Object h10 = h(i12);
                java.lang.Object l10 = l(i12);
                java.lang.Object obj3 = ((java.util.Map) obj).get(h10);
                if (l10 == null) {
                    if (obj3 != null || !((java.util.Map) obj).containsKey(h10)) {
                        return false;
                    }
                } else if (!kotlin.jvm.internal.Intrinsics.a(l10, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
        }
        return false;
    }

    public int f(java.lang.Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    public java.lang.Object get(java.lang.Object obj) {
        int f9 = f(obj);
        if (f9 >= 0) {
            return this.f32852b[(f9 << 1) + 1];
        }
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object obj, java.lang.Object obj2) {
        int f9 = f(obj);
        return f9 >= 0 ? this.f32852b[(f9 << 1) + 1] : obj2;
    }

    public java.lang.Object h(int i9) {
        boolean z9 = false;
        if (i9 >= 0 && i9 < this.f32853c) {
            z9 = true;
        }
        if (!z9) {
            z.AbstractC3493d.a("Expected index to be within 0..size()-1, but was " + i9);
        }
        return this.f32852b[i9 << 1];
    }

    public int hashCode() {
        int[] iArr = this.f32851a;
        java.lang.Object[] objArr = this.f32852b;
        int i9 = this.f32853c;
        int i10 = 1;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            java.lang.Object obj = objArr[i10];
            i12 += (obj != null ? obj.hashCode() : 0) ^ iArr[i11];
            i11++;
            i10 += 2;
        }
        return i12;
    }

    public void i(y.i map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        int i9 = map.f32853c;
        d(this.f32853c + i9);
        if (this.f32853c != 0) {
            for (int i10 = 0; i10 < i9; i10++) {
                put(map.h(i10), map.l(i10));
            }
        } else if (i9 > 0) {
            kotlin.collections.AbstractC2701j.g(map.f32851a, this.f32851a, 0, 0, i9);
            kotlin.collections.AbstractC2701j.i(map.f32852b, this.f32852b, 0, 0, i9 << 1);
            this.f32853c = i9;
        }
    }

    public boolean isEmpty() {
        return this.f32853c <= 0;
    }

    public java.lang.Object j(int i9) {
        if (!(i9 >= 0 && i9 < this.f32853c)) {
            z.AbstractC3493d.a("Expected index to be within 0..size()-1, but was " + i9);
        }
        java.lang.Object[] objArr = this.f32852b;
        int i10 = i9 << 1;
        java.lang.Object obj = objArr[i10 + 1];
        int i11 = this.f32853c;
        if (i11 <= 1) {
            clear();
            return obj;
        }
        int i12 = i11 - 1;
        int[] iArr = this.f32851a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (i9 < i12) {
                int i13 = i9 + 1;
                kotlin.collections.AbstractC2701j.g(iArr, iArr, i9, i13, i11);
                java.lang.Object[] objArr2 = this.f32852b;
                kotlin.collections.AbstractC2701j.i(objArr2, objArr2, i10, i13 << 1, i11 << 1);
            }
            java.lang.Object[] objArr3 = this.f32852b;
            int i14 = i12 << 1;
            objArr3[i14] = null;
            objArr3[i14 + 1] = null;
        } else {
            int i15 = i11 > 8 ? i11 + (i11 >> 1) : 8;
            int[] copyOf = java.util.Arrays.copyOf(iArr, i15);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f32851a = copyOf;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(this.f32852b, i15 << 1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f32852b = copyOf2;
            if (i11 != this.f32853c) {
                throw new java.util.ConcurrentModificationException();
            }
            if (i9 > 0) {
                kotlin.collections.AbstractC2701j.g(iArr, this.f32851a, 0, 0, i9);
                kotlin.collections.AbstractC2701j.i(objArr, this.f32852b, 0, 0, i10);
            }
            if (i9 < i12) {
                int i16 = i9 + 1;
                kotlin.collections.AbstractC2701j.g(iArr, this.f32851a, i9, i16, i11);
                kotlin.collections.AbstractC2701j.i(objArr, this.f32852b, i10, i16 << 1, i11 << 1);
            }
        }
        if (i11 != this.f32853c) {
            throw new java.util.ConcurrentModificationException();
        }
        this.f32853c = i12;
        return obj;
    }

    public java.lang.Object k(int i9, java.lang.Object obj) {
        boolean z9 = false;
        if (i9 >= 0 && i9 < this.f32853c) {
            z9 = true;
        }
        if (!z9) {
            z.AbstractC3493d.a("Expected index to be within 0..size()-1, but was " + i9);
        }
        int i10 = (i9 << 1) + 1;
        java.lang.Object[] objArr = this.f32852b;
        java.lang.Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public java.lang.Object l(int i9) {
        boolean z9 = false;
        if (i9 >= 0 && i9 < this.f32853c) {
            z9 = true;
        }
        if (!z9) {
            z.AbstractC3493d.a("Expected index to be within 0..size()-1, but was " + i9);
        }
        return this.f32852b[(i9 << 1) + 1];
    }

    public java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        int i9 = this.f32853c;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int e9 = obj != null ? e(obj, hashCode) : g();
        if (e9 >= 0) {
            int i10 = (e9 << 1) + 1;
            java.lang.Object[] objArr = this.f32852b;
            java.lang.Object obj3 = objArr[i10];
            objArr[i10] = obj2;
            return obj3;
        }
        int i11 = ~e9;
        int[] iArr = this.f32851a;
        if (i9 >= iArr.length) {
            int i12 = 8;
            if (i9 >= 8) {
                i12 = (i9 >> 1) + i9;
            } else if (i9 < 4) {
                i12 = 4;
            }
            int[] copyOf = java.util.Arrays.copyOf(iArr, i12);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f32851a = copyOf;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(this.f32852b, i12 << 1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f32852b = copyOf2;
            if (i9 != this.f32853c) {
                throw new java.util.ConcurrentModificationException();
            }
        }
        if (i11 < i9) {
            int[] iArr2 = this.f32851a;
            int i13 = i11 + 1;
            kotlin.collections.AbstractC2701j.g(iArr2, iArr2, i13, i11, i9);
            java.lang.Object[] objArr2 = this.f32852b;
            kotlin.collections.AbstractC2701j.i(objArr2, objArr2, i13 << 1, i11 << 1, this.f32853c << 1);
        }
        int i14 = this.f32853c;
        if (i9 == i14) {
            int[] iArr3 = this.f32851a;
            if (i11 < iArr3.length) {
                iArr3[i11] = hashCode;
                java.lang.Object[] objArr3 = this.f32852b;
                int i15 = i11 << 1;
                objArr3[i15] = obj;
                objArr3[i15 + 1] = obj2;
                this.f32853c = i14 + 1;
                return null;
            }
        }
        throw new java.util.ConcurrentModificationException();
    }

    public java.lang.Object putIfAbsent(java.lang.Object obj, java.lang.Object obj2) {
        java.lang.Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public java.lang.Object remove(java.lang.Object obj) {
        int f9 = f(obj);
        if (f9 >= 0) {
            return j(f9);
        }
        return null;
    }

    public java.lang.Object replace(java.lang.Object obj, java.lang.Object obj2) {
        int f9 = f(obj);
        if (f9 >= 0) {
            return k(f9, obj2);
        }
        return null;
    }

    public int size() {
        return this.f32853c;
    }

    public java.lang.String toString() {
        if (isEmpty()) {
            return "{}";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.f32853c * 28);
        sb.append('{');
        int i9 = this.f32853c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            java.lang.Object h9 = h(i10);
            if (h9 != sb) {
                sb.append(h9);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            java.lang.Object l9 = l(i10);
            if (l9 != sb) {
                sb.append(l9);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public i(int i9) {
        this.f32851a = i9 == 0 ? z.AbstractC3490a.f32991a : new int[i9];
        this.f32852b = i9 == 0 ? z.AbstractC3490a.f32993c : new java.lang.Object[i9 << 1];
    }

    public boolean remove(java.lang.Object obj, java.lang.Object obj2) {
        int f9 = f(obj);
        if (f9 < 0 || !kotlin.jvm.internal.Intrinsics.a(obj2, l(f9))) {
            return false;
        }
        j(f9);
        return true;
    }

    public boolean replace(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        int f9 = f(obj);
        if (f9 < 0 || !kotlin.jvm.internal.Intrinsics.a(obj2, l(f9))) {
            return false;
        }
        k(f9, obj3);
        return true;
    }

    public /* synthetic */ i(int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9);
    }

    public i(y.i iVar) {
        this(0, 1, null);
        if (iVar != null) {
            i(iVar);
        }
    }
}
