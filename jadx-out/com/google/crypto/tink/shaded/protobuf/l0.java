package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l0 {

    /* renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.l0 f21633f = new com.google.crypto.tink.shaded.protobuf.l0(0, new int[0], new java.lang.Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f21634a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f21635b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object[] f21636c;

    /* renamed from: d, reason: collision with root package name */
    private int f21637d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f21638e;

    private l0() {
        this(0, new int[8], new java.lang.Object[8], true);
    }

    private void b(int i9) {
        int[] iArr = this.f21635b;
        if (i9 > iArr.length) {
            int i10 = this.f21634a;
            int i11 = i10 + (i10 / 2);
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f21635b = java.util.Arrays.copyOf(iArr, i9);
            this.f21636c = java.util.Arrays.copyOf(this.f21636c, i9);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.l0 c() {
        return f21633f;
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

    static com.google.crypto.tink.shaded.protobuf.l0 j(com.google.crypto.tink.shaded.protobuf.l0 l0Var, com.google.crypto.tink.shaded.protobuf.l0 l0Var2) {
        int i9 = l0Var.f21634a + l0Var2.f21634a;
        int[] copyOf = java.util.Arrays.copyOf(l0Var.f21635b, i9);
        java.lang.System.arraycopy(l0Var2.f21635b, 0, copyOf, l0Var.f21634a, l0Var2.f21634a);
        java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(l0Var.f21636c, i9);
        java.lang.System.arraycopy(l0Var2.f21636c, 0, copyOf2, l0Var.f21634a, l0Var2.f21634a);
        return new com.google.crypto.tink.shaded.protobuf.l0(i9, copyOf, copyOf2, true);
    }

    static com.google.crypto.tink.shaded.protobuf.l0 k() {
        return new com.google.crypto.tink.shaded.protobuf.l0();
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

    private static void q(int i9, java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.r0 r0Var) {
        int a9 = com.google.crypto.tink.shaded.protobuf.q0.a(i9);
        int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(i9);
        if (b9 == 0) {
            r0Var.writeInt64(a9, ((java.lang.Long) obj).longValue());
            return;
        }
        if (b9 == 1) {
            r0Var.writeFixed64(a9, ((java.lang.Long) obj).longValue());
            return;
        }
        if (b9 == 2) {
            r0Var.f(a9, (com.google.crypto.tink.shaded.protobuf.AbstractC1818h) obj);
            return;
        }
        if (b9 != 3) {
            if (b9 != 5) {
                throw new java.lang.RuntimeException(com.google.crypto.tink.shaded.protobuf.A.e());
            }
            r0Var.writeFixed32(a9, ((java.lang.Integer) obj).intValue());
        } else if (r0Var.fieldOrder() == com.google.crypto.tink.shaded.protobuf.r0.a.ASCENDING) {
            r0Var.writeStartGroup(a9);
            ((com.google.crypto.tink.shaded.protobuf.l0) obj).r(r0Var);
            r0Var.writeEndGroup(a9);
        } else {
            r0Var.writeEndGroup(a9);
            ((com.google.crypto.tink.shaded.protobuf.l0) obj).r(r0Var);
            r0Var.writeStartGroup(a9);
        }
    }

    void a() {
        if (!this.f21638e) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public int d() {
        int O9;
        int i9 = this.f21637d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f21634a; i11++) {
            int i12 = this.f21635b[i11];
            int a9 = com.google.crypto.tink.shaded.protobuf.q0.a(i12);
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(i12);
            if (b9 == 0) {
                O9 = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.O(a9, ((java.lang.Long) this.f21636c[i11]).longValue());
            } else if (b9 == 1) {
                O9 = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.n(a9, ((java.lang.Long) this.f21636c[i11]).longValue());
            } else if (b9 == 2) {
                O9 = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.f(a9, (com.google.crypto.tink.shaded.protobuf.AbstractC1818h) this.f21636c[i11]);
            } else if (b9 == 3) {
                O9 = (com.google.crypto.tink.shaded.protobuf.AbstractC1821k.L(a9) * 2) + ((com.google.crypto.tink.shaded.protobuf.l0) this.f21636c[i11]).d();
            } else {
                if (b9 != 5) {
                    throw new java.lang.IllegalStateException(com.google.crypto.tink.shaded.protobuf.A.e());
                }
                O9 = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.l(a9, ((java.lang.Integer) this.f21636c[i11]).intValue());
            }
            i10 += O9;
        }
        this.f21637d = i10;
        return i10;
    }

    public int e() {
        int i9 = this.f21637d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f21634a; i11++) {
            i10 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.A(com.google.crypto.tink.shaded.protobuf.q0.a(this.f21635b[i11]), (com.google.crypto.tink.shaded.protobuf.AbstractC1818h) this.f21636c[i11]);
        }
        this.f21637d = i10;
        return i10;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof com.google.crypto.tink.shaded.protobuf.l0)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.l0 l0Var = (com.google.crypto.tink.shaded.protobuf.l0) obj;
        int i9 = this.f21634a;
        return i9 == l0Var.f21634a && o(this.f21635b, l0Var.f21635b, i9) && l(this.f21636c, l0Var.f21636c, this.f21634a);
    }

    public void h() {
        this.f21638e = false;
    }

    public int hashCode() {
        int i9 = this.f21634a;
        return ((((527 + i9) * 31) + f(this.f21635b, i9)) * 31) + g(this.f21636c, this.f21634a);
    }

    com.google.crypto.tink.shaded.protobuf.l0 i(com.google.crypto.tink.shaded.protobuf.l0 l0Var) {
        if (l0Var.equals(c())) {
            return this;
        }
        a();
        int i9 = this.f21634a + l0Var.f21634a;
        b(i9);
        java.lang.System.arraycopy(l0Var.f21635b, 0, this.f21635b, this.f21634a, l0Var.f21634a);
        java.lang.System.arraycopy(l0Var.f21636c, 0, this.f21636c, this.f21634a, l0Var.f21634a);
        this.f21634a = i9;
        return this;
    }

    final void m(java.lang.StringBuilder sb, int i9) {
        for (int i10 = 0; i10 < this.f21634a; i10++) {
            com.google.crypto.tink.shaded.protobuf.Q.d(sb, i9, java.lang.String.valueOf(com.google.crypto.tink.shaded.protobuf.q0.a(this.f21635b[i10])), this.f21636c[i10]);
        }
    }

    void n(int i9, java.lang.Object obj) {
        a();
        b(this.f21634a + 1);
        int[] iArr = this.f21635b;
        int i10 = this.f21634a;
        iArr[i10] = i9;
        this.f21636c[i10] = obj;
        this.f21634a = i10 + 1;
    }

    void p(com.google.crypto.tink.shaded.protobuf.r0 r0Var) {
        if (r0Var.fieldOrder() == com.google.crypto.tink.shaded.protobuf.r0.a.DESCENDING) {
            for (int i9 = this.f21634a - 1; i9 >= 0; i9--) {
                r0Var.writeMessageSetItem(com.google.crypto.tink.shaded.protobuf.q0.a(this.f21635b[i9]), this.f21636c[i9]);
            }
            return;
        }
        for (int i10 = 0; i10 < this.f21634a; i10++) {
            r0Var.writeMessageSetItem(com.google.crypto.tink.shaded.protobuf.q0.a(this.f21635b[i10]), this.f21636c[i10]);
        }
    }

    public void r(com.google.crypto.tink.shaded.protobuf.r0 r0Var) {
        if (this.f21634a == 0) {
            return;
        }
        if (r0Var.fieldOrder() == com.google.crypto.tink.shaded.protobuf.r0.a.ASCENDING) {
            for (int i9 = 0; i9 < this.f21634a; i9++) {
                q(this.f21635b[i9], this.f21636c[i9], r0Var);
            }
            return;
        }
        for (int i10 = this.f21634a - 1; i10 >= 0; i10--) {
            q(this.f21635b[i10], this.f21636c[i10], r0Var);
        }
    }

    private l0(int i9, int[] iArr, java.lang.Object[] objArr, boolean z9) {
        this.f21637d = -1;
        this.f21634a = i9;
        this.f21635b = iArr;
        this.f21636c = objArr;
        this.f21638e = z9;
    }
}
