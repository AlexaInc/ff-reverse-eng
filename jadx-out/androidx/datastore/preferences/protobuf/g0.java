package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g0 {

    /* renamed from: f, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.g0 f9500f = new androidx.datastore.preferences.protobuf.g0(0, new int[0], new java.lang.Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f9501a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f9502b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object[] f9503c;

    /* renamed from: d, reason: collision with root package name */
    private int f9504d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9505e;

    private g0() {
        this(0, new int[8], new java.lang.Object[8], true);
    }

    private void b(int i9) {
        int[] iArr = this.f9502b;
        if (i9 > iArr.length) {
            int i10 = this.f9501a;
            int i11 = i10 + (i10 / 2);
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f9502b = java.util.Arrays.copyOf(iArr, i9);
            this.f9503c = java.util.Arrays.copyOf(this.f9503c, i9);
        }
    }

    public static androidx.datastore.preferences.protobuf.g0 c() {
        return f9500f;
    }

    private static int f(int[] iArr, int i9) {
        int i10 = 17;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 = (i10 * 31) + iArr[i11];
        }
        return i10;
    }

    private static int g(java.lang.Object[] objArr, int i9) {
        int i10 = 17;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 = (i10 * 31) + objArr[i11].hashCode();
        }
        return i10;
    }

    static androidx.datastore.preferences.protobuf.g0 j(androidx.datastore.preferences.protobuf.g0 g0Var, androidx.datastore.preferences.protobuf.g0 g0Var2) {
        int i9 = g0Var.f9501a + g0Var2.f9501a;
        int[] copyOf = java.util.Arrays.copyOf(g0Var.f9502b, i9);
        java.lang.System.arraycopy(g0Var2.f9502b, 0, copyOf, g0Var.f9501a, g0Var2.f9501a);
        java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(g0Var.f9503c, i9);
        java.lang.System.arraycopy(g0Var2.f9503c, 0, copyOf2, g0Var.f9501a, g0Var2.f9501a);
        return new androidx.datastore.preferences.protobuf.g0(i9, copyOf, copyOf2, true);
    }

    static androidx.datastore.preferences.protobuf.g0 k() {
        return new androidx.datastore.preferences.protobuf.g0();
    }

    private static boolean l(java.lang.Object[] objArr, java.lang.Object[] objArr2, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (!objArr[i10].equals(objArr2[i10])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i9, java.lang.Object obj, androidx.datastore.preferences.protobuf.l0 l0Var) {
        int a9 = androidx.datastore.preferences.protobuf.k0.a(i9);
        int b9 = androidx.datastore.preferences.protobuf.k0.b(i9);
        if (b9 == 0) {
            l0Var.writeInt64(a9, ((java.lang.Long) obj).longValue());
            return;
        }
        if (b9 == 1) {
            l0Var.writeFixed64(a9, ((java.lang.Long) obj).longValue());
            return;
        }
        if (b9 == 2) {
            l0Var.c(a9, (androidx.datastore.preferences.protobuf.AbstractC0815f) obj);
            return;
        }
        if (b9 != 3) {
            if (b9 != 5) {
                throw new java.lang.RuntimeException(androidx.datastore.preferences.protobuf.C0830v.e());
            }
            l0Var.writeFixed32(a9, ((java.lang.Integer) obj).intValue());
        } else if (l0Var.fieldOrder() == androidx.datastore.preferences.protobuf.l0.a.ASCENDING) {
            l0Var.writeStartGroup(a9);
            ((androidx.datastore.preferences.protobuf.g0) obj).r(l0Var);
            l0Var.writeEndGroup(a9);
        } else {
            l0Var.writeEndGroup(a9);
            ((androidx.datastore.preferences.protobuf.g0) obj).r(l0Var);
            l0Var.writeStartGroup(a9);
        }
    }

    void a() {
        if (!this.f9505e) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public int d() {
        int R8;
        int i9 = this.f9504d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f9501a; i11++) {
            int i12 = this.f9502b[i11];
            int a9 = androidx.datastore.preferences.protobuf.k0.a(i12);
            int b9 = androidx.datastore.preferences.protobuf.k0.b(i12);
            if (b9 == 0) {
                R8 = androidx.datastore.preferences.protobuf.AbstractC0818i.R(a9, ((java.lang.Long) this.f9503c[i11]).longValue());
            } else if (b9 == 1) {
                R8 = androidx.datastore.preferences.protobuf.AbstractC0818i.n(a9, ((java.lang.Long) this.f9503c[i11]).longValue());
            } else if (b9 == 2) {
                R8 = androidx.datastore.preferences.protobuf.AbstractC0818i.f(a9, (androidx.datastore.preferences.protobuf.AbstractC0815f) this.f9503c[i11]);
            } else if (b9 == 3) {
                R8 = (androidx.datastore.preferences.protobuf.AbstractC0818i.O(a9) * 2) + ((androidx.datastore.preferences.protobuf.g0) this.f9503c[i11]).d();
            } else {
                if (b9 != 5) {
                    throw new java.lang.IllegalStateException(androidx.datastore.preferences.protobuf.C0830v.e());
                }
                R8 = androidx.datastore.preferences.protobuf.AbstractC0818i.l(a9, ((java.lang.Integer) this.f9503c[i11]).intValue());
            }
            i10 += R8;
        }
        this.f9504d = i10;
        return i10;
    }

    public int e() {
        int i9 = this.f9504d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f9501a; i11++) {
            i10 += androidx.datastore.preferences.protobuf.AbstractC0818i.D(androidx.datastore.preferences.protobuf.k0.a(this.f9502b[i11]), (androidx.datastore.preferences.protobuf.AbstractC0815f) this.f9503c[i11]);
        }
        this.f9504d = i10;
        return i10;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof androidx.datastore.preferences.protobuf.g0)) {
            return false;
        }
        androidx.datastore.preferences.protobuf.g0 g0Var = (androidx.datastore.preferences.protobuf.g0) obj;
        int i9 = this.f9501a;
        return i9 == g0Var.f9501a && o(this.f9502b, g0Var.f9502b, i9) && l(this.f9503c, g0Var.f9503c, this.f9501a);
    }

    public void h() {
        if (this.f9505e) {
            this.f9505e = false;
        }
    }

    public int hashCode() {
        int i9 = this.f9501a;
        return ((((527 + i9) * 31) + f(this.f9502b, i9)) * 31) + g(this.f9503c, this.f9501a);
    }

    androidx.datastore.preferences.protobuf.g0 i(androidx.datastore.preferences.protobuf.g0 g0Var) {
        if (g0Var.equals(c())) {
            return this;
        }
        a();
        int i9 = this.f9501a + g0Var.f9501a;
        b(i9);
        java.lang.System.arraycopy(g0Var.f9502b, 0, this.f9502b, this.f9501a, g0Var.f9501a);
        java.lang.System.arraycopy(g0Var.f9503c, 0, this.f9503c, this.f9501a, g0Var.f9501a);
        this.f9501a = i9;
        return this;
    }

    final void m(java.lang.StringBuilder sb, int i9) {
        for (int i10 = 0; i10 < this.f9501a; i10++) {
            androidx.datastore.preferences.protobuf.L.d(sb, i9, java.lang.String.valueOf(androidx.datastore.preferences.protobuf.k0.a(this.f9502b[i10])), this.f9503c[i10]);
        }
    }

    void n(int i9, java.lang.Object obj) {
        a();
        b(this.f9501a + 1);
        int[] iArr = this.f9502b;
        int i10 = this.f9501a;
        iArr[i10] = i9;
        this.f9503c[i10] = obj;
        this.f9501a = i10 + 1;
    }

    void p(androidx.datastore.preferences.protobuf.l0 l0Var) {
        if (l0Var.fieldOrder() == androidx.datastore.preferences.protobuf.l0.a.DESCENDING) {
            for (int i9 = this.f9501a - 1; i9 >= 0; i9--) {
                l0Var.writeMessageSetItem(androidx.datastore.preferences.protobuf.k0.a(this.f9502b[i9]), this.f9503c[i9]);
            }
            return;
        }
        for (int i10 = 0; i10 < this.f9501a; i10++) {
            l0Var.writeMessageSetItem(androidx.datastore.preferences.protobuf.k0.a(this.f9502b[i10]), this.f9503c[i10]);
        }
    }

    public void r(androidx.datastore.preferences.protobuf.l0 l0Var) {
        if (this.f9501a == 0) {
            return;
        }
        if (l0Var.fieldOrder() == androidx.datastore.preferences.protobuf.l0.a.ASCENDING) {
            for (int i9 = 0; i9 < this.f9501a; i9++) {
                q(this.f9502b[i9], this.f9503c[i9], l0Var);
            }
            return;
        }
        for (int i10 = this.f9501a - 1; i10 >= 0; i10--) {
            q(this.f9502b[i10], this.f9503c[i10], l0Var);
        }
    }

    private g0(int i9, int[] iArr, java.lang.Object[] objArr, boolean z9) {
        this.f9504d = -1;
        this.f9501a = i9;
        this.f9502b = iArr;
        this.f9503c = objArr;
        this.f9505e = z9;
    }
}
