package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f implements java.lang.Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f32837a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f32838b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object[] f32839c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f32840d;

    public f() {
        this(0, 1, null);
    }

    public void a(long j9, java.lang.Object obj) {
        java.lang.Object obj2;
        int i9 = this.f32840d;
        if (i9 != 0 && j9 <= this.f32838b[i9 - 1]) {
            j(j9, obj);
            return;
        }
        if (this.f32837a) {
            long[] jArr = this.f32838b;
            if (i9 >= jArr.length) {
                java.lang.Object[] objArr = this.f32839c;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    java.lang.Object obj3 = objArr[i11];
                    obj2 = y.g.f32841a;
                    if (obj3 != obj2) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr[i10] = obj3;
                            objArr[i11] = null;
                        }
                        i10++;
                    }
                }
                this.f32837a = false;
                this.f32840d = i10;
            }
        }
        int i12 = this.f32840d;
        if (i12 >= this.f32838b.length) {
            int f9 = z.AbstractC3490a.f(i12 + 1);
            long[] copyOf = java.util.Arrays.copyOf(this.f32838b, f9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f32838b = copyOf;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(this.f32839c, f9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f32839c = copyOf2;
        }
        this.f32838b[i12] = j9;
        this.f32839c[i12] = obj;
        this.f32840d = i12 + 1;
    }

    public void b() {
        int i9 = this.f32840d;
        java.lang.Object[] objArr = this.f32839c;
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = null;
        }
        this.f32840d = 0;
        this.f32837a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public y.f clone() {
        java.lang.Object clone = super.clone();
        kotlin.jvm.internal.Intrinsics.d(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        y.f fVar = (y.f) clone;
        fVar.f32838b = (long[]) this.f32838b.clone();
        fVar.f32839c = (java.lang.Object[]) this.f32839c.clone();
        return fVar;
    }

    public java.lang.Object d(long j9) {
        java.lang.Object obj;
        int b9 = z.AbstractC3490a.b(this.f32838b, this.f32840d, j9);
        if (b9 < 0) {
            return null;
        }
        java.lang.Object obj2 = this.f32839c[b9];
        obj = y.g.f32841a;
        if (obj2 == obj) {
            return null;
        }
        return this.f32839c[b9];
    }

    public java.lang.Object f(long j9, java.lang.Object obj) {
        java.lang.Object obj2;
        int b9 = z.AbstractC3490a.b(this.f32838b, this.f32840d, j9);
        if (b9 >= 0) {
            java.lang.Object obj3 = this.f32839c[b9];
            obj2 = y.g.f32841a;
            if (obj3 != obj2) {
                return this.f32839c[b9];
            }
        }
        return obj;
    }

    public int g(long j9) {
        java.lang.Object obj;
        if (this.f32837a) {
            int i9 = this.f32840d;
            long[] jArr = this.f32838b;
            java.lang.Object[] objArr = this.f32839c;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                java.lang.Object obj2 = objArr[i11];
                obj = y.g.f32841a;
                if (obj2 != obj) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj2;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f32837a = false;
            this.f32840d = i10;
        }
        return z.AbstractC3490a.b(this.f32838b, this.f32840d, j9);
    }

    public long h(int i9) {
        java.lang.Object obj;
        if (!(i9 >= 0 && i9 < this.f32840d)) {
            z.AbstractC3493d.a("Expected index to be within 0..size()-1, but was " + i9);
        }
        if (this.f32837a) {
            int i10 = this.f32840d;
            long[] jArr = this.f32838b;
            java.lang.Object[] objArr = this.f32839c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                java.lang.Object obj2 = objArr[i12];
                obj = y.g.f32841a;
                if (obj2 != obj) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj2;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f32837a = false;
            this.f32840d = i11;
        }
        return this.f32838b[i9];
    }

    public void j(long j9, java.lang.Object obj) {
        java.lang.Object obj2;
        java.lang.Object obj3;
        int b9 = z.AbstractC3490a.b(this.f32838b, this.f32840d, j9);
        if (b9 >= 0) {
            this.f32839c[b9] = obj;
            return;
        }
        int i9 = ~b9;
        if (i9 < this.f32840d) {
            java.lang.Object obj4 = this.f32839c[i9];
            obj3 = y.g.f32841a;
            if (obj4 == obj3) {
                this.f32838b[i9] = j9;
                this.f32839c[i9] = obj;
                return;
            }
        }
        if (this.f32837a) {
            int i10 = this.f32840d;
            long[] jArr = this.f32838b;
            if (i10 >= jArr.length) {
                java.lang.Object[] objArr = this.f32839c;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    java.lang.Object obj5 = objArr[i12];
                    obj2 = y.g.f32841a;
                    if (obj5 != obj2) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr[i11] = obj5;
                            objArr[i12] = null;
                        }
                        i11++;
                    }
                }
                this.f32837a = false;
                this.f32840d = i11;
                i9 = ~z.AbstractC3490a.b(this.f32838b, i11, j9);
            }
        }
        int i13 = this.f32840d;
        if (i13 >= this.f32838b.length) {
            int f9 = z.AbstractC3490a.f(i13 + 1);
            long[] copyOf = java.util.Arrays.copyOf(this.f32838b, f9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f32838b = copyOf;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(this.f32839c, f9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f32839c = copyOf2;
        }
        int i14 = this.f32840d;
        if (i14 - i9 != 0) {
            long[] jArr2 = this.f32838b;
            int i15 = i9 + 1;
            kotlin.collections.AbstractC2701j.h(jArr2, jArr2, i15, i9, i14);
            java.lang.Object[] objArr2 = this.f32839c;
            kotlin.collections.AbstractC2701j.i(objArr2, objArr2, i15, i9, this.f32840d);
        }
        this.f32838b[i9] = j9;
        this.f32839c[i9] = obj;
        this.f32840d++;
    }

    public void k(long j9) {
        java.lang.Object obj;
        java.lang.Object obj2;
        int b9 = z.AbstractC3490a.b(this.f32838b, this.f32840d, j9);
        if (b9 >= 0) {
            java.lang.Object obj3 = this.f32839c[b9];
            obj = y.g.f32841a;
            if (obj3 != obj) {
                java.lang.Object[] objArr = this.f32839c;
                obj2 = y.g.f32841a;
                objArr[b9] = obj2;
                this.f32837a = true;
            }
        }
    }

    public void p(int i9) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3 = this.f32839c[i9];
        obj = y.g.f32841a;
        if (obj3 != obj) {
            java.lang.Object[] objArr = this.f32839c;
            obj2 = y.g.f32841a;
            objArr[i9] = obj2;
            this.f32837a = true;
        }
    }

    public int q() {
        java.lang.Object obj;
        if (this.f32837a) {
            int i9 = this.f32840d;
            long[] jArr = this.f32838b;
            java.lang.Object[] objArr = this.f32839c;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                java.lang.Object obj2 = objArr[i11];
                obj = y.g.f32841a;
                if (obj2 != obj) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj2;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f32837a = false;
            this.f32840d = i10;
        }
        return this.f32840d;
    }

    public java.lang.Object s(int i9) {
        java.lang.Object obj;
        if (!(i9 >= 0 && i9 < this.f32840d)) {
            z.AbstractC3493d.a("Expected index to be within 0..size()-1, but was " + i9);
        }
        if (this.f32837a) {
            int i10 = this.f32840d;
            long[] jArr = this.f32838b;
            java.lang.Object[] objArr = this.f32839c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                java.lang.Object obj2 = objArr[i12];
                obj = y.g.f32841a;
                if (obj2 != obj) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj2;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f32837a = false;
            this.f32840d = i11;
        }
        return this.f32839c[i9];
    }

    public java.lang.String toString() {
        if (q() <= 0) {
            return "{}";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.f32840d * 28);
        sb.append('{');
        int i9 = this.f32840d;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(h(i10));
            sb.append('=');
            java.lang.Object s9 = s(i10);
            if (s9 != sb) {
                sb.append(s9);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public f(int i9) {
        if (i9 == 0) {
            this.f32838b = z.AbstractC3490a.f32992b;
            this.f32839c = z.AbstractC3490a.f32993c;
        } else {
            int f9 = z.AbstractC3490a.f(i9);
            this.f32838b = new long[f9];
            this.f32839c = new java.lang.Object[f9];
        }
    }

    public /* synthetic */ f(int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 10 : i9);
    }
}
