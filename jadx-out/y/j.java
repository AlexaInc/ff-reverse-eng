package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j implements java.lang.Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f32854a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f32855b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object[] f32856c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f32857d;

    public j() {
        this(0, 1, null);
    }

    public void a(int i9, java.lang.Object obj) {
        int i10 = this.f32857d;
        if (i10 != 0 && i9 <= this.f32855b[i10 - 1]) {
            j(i9, obj);
            return;
        }
        if (this.f32854a && i10 >= this.f32855b.length) {
            y.k.e(this);
        }
        int i11 = this.f32857d;
        if (i11 >= this.f32855b.length) {
            int e9 = z.AbstractC3490a.e(i11 + 1);
            int[] copyOf = java.util.Arrays.copyOf(this.f32855b, e9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f32855b = copyOf;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(this.f32856c, e9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f32856c = copyOf2;
        }
        this.f32855b[i11] = i9;
        this.f32856c[i11] = obj;
        this.f32857d = i11 + 1;
    }

    public void b() {
        int i9 = this.f32857d;
        java.lang.Object[] objArr = this.f32856c;
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = null;
        }
        this.f32857d = 0;
        this.f32854a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public y.j clone() {
        java.lang.Object clone = super.clone();
        kotlin.jvm.internal.Intrinsics.d(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        y.j jVar = (y.j) clone;
        jVar.f32855b = (int[]) this.f32855b.clone();
        jVar.f32856c = (java.lang.Object[]) this.f32856c.clone();
        return jVar;
    }

    public java.lang.Object d(int i9) {
        return y.k.c(this, i9);
    }

    public java.lang.Object f(int i9, java.lang.Object obj) {
        return y.k.d(this, i9, obj);
    }

    public int g(java.lang.Object obj) {
        if (this.f32854a) {
            y.k.e(this);
        }
        int i9 = this.f32857d;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f32856c[i10] == obj) {
                return i10;
            }
        }
        return -1;
    }

    public int h(int i9) {
        if (this.f32854a) {
            y.k.e(this);
        }
        return this.f32855b[i9];
    }

    public void j(int i9, java.lang.Object obj) {
        java.lang.Object obj2;
        int a9 = z.AbstractC3490a.a(this.f32855b, this.f32857d, i9);
        if (a9 >= 0) {
            this.f32856c[a9] = obj;
            return;
        }
        int i10 = ~a9;
        if (i10 < this.f32857d) {
            java.lang.Object obj3 = this.f32856c[i10];
            obj2 = y.k.f32858a;
            if (obj3 == obj2) {
                this.f32855b[i10] = i9;
                this.f32856c[i10] = obj;
                return;
            }
        }
        if (this.f32854a && this.f32857d >= this.f32855b.length) {
            y.k.e(this);
            i10 = ~z.AbstractC3490a.a(this.f32855b, this.f32857d, i9);
        }
        int i11 = this.f32857d;
        if (i11 >= this.f32855b.length) {
            int e9 = z.AbstractC3490a.e(i11 + 1);
            int[] copyOf = java.util.Arrays.copyOf(this.f32855b, e9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f32855b = copyOf;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(this.f32856c, e9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f32856c = copyOf2;
        }
        int i12 = this.f32857d;
        if (i12 - i10 != 0) {
            int[] iArr = this.f32855b;
            int i13 = i10 + 1;
            kotlin.collections.AbstractC2701j.g(iArr, iArr, i13, i10, i12);
            java.lang.Object[] objArr = this.f32856c;
            kotlin.collections.AbstractC2701j.i(objArr, objArr, i13, i10, this.f32857d);
        }
        this.f32855b[i10] = i9;
        this.f32856c[i10] = obj;
        this.f32857d++;
    }

    public int k() {
        if (this.f32854a) {
            y.k.e(this);
        }
        return this.f32857d;
    }

    public java.lang.Object p(int i9) {
        if (this.f32854a) {
            y.k.e(this);
        }
        return this.f32856c[i9];
    }

    public java.lang.String toString() {
        if (k() <= 0) {
            return "{}";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.f32857d * 28);
        sb.append('{');
        int i9 = this.f32857d;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(h(i10));
            sb.append('=');
            java.lang.Object p9 = p(i10);
            if (p9 != this) {
                sb.append(p9);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "buffer.toString()");
        return sb2;
    }

    public j(int i9) {
        if (i9 == 0) {
            this.f32855b = z.AbstractC3490a.f32991a;
            this.f32856c = z.AbstractC3490a.f32993c;
        } else {
            int e9 = z.AbstractC3490a.e(i9);
            this.f32855b = new int[e9];
            this.f32856c = new java.lang.Object[e9];
        }
    }

    public /* synthetic */ j(int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 10 : i9);
    }
}
