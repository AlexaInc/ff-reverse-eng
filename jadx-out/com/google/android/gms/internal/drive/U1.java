package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class U1 {

    /* renamed from: f, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.U1 f16999f = new com.google.android.gms.internal.drive.U1(0, new int[0], new java.lang.Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f17000a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f17001b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object[] f17002c;

    /* renamed from: d, reason: collision with root package name */
    private int f17003d = -1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f17004e;

    private U1(int i9, int[] iArr, java.lang.Object[] objArr, boolean z9) {
        this.f17000a = i9;
        this.f17001b = iArr;
        this.f17002c = objArr;
        this.f17004e = z9;
    }

    static com.google.android.gms.internal.drive.U1 a(com.google.android.gms.internal.drive.U1 u12, com.google.android.gms.internal.drive.U1 u13) {
        int i9 = u12.f17000a + u13.f17000a;
        int[] copyOf = java.util.Arrays.copyOf(u12.f17001b, i9);
        java.lang.System.arraycopy(u13.f17001b, 0, copyOf, u12.f17000a, u13.f17000a);
        java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(u12.f17002c, i9);
        java.lang.System.arraycopy(u13.f17002c, 0, copyOf2, u12.f17000a, u13.f17000a);
        return new com.google.android.gms.internal.drive.U1(i9, copyOf, copyOf2, true);
    }

    private static void d(int i9, java.lang.Object obj, com.google.android.gms.internal.drive.o2 o2Var) {
        int i10 = i9 >>> 3;
        int i11 = i9 & 7;
        if (i11 == 0) {
            o2Var.r(i10, ((java.lang.Long) obj).longValue());
            return;
        }
        if (i11 == 1) {
            o2Var.n(i10, ((java.lang.Long) obj).longValue());
            return;
        }
        if (i11 == 2) {
            o2Var.E(i10, (com.google.android.gms.internal.drive.AbstractC1234p0) obj);
            return;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                throw new java.lang.RuntimeException(com.google.android.gms.internal.drive.W0.c());
            }
            o2Var.C(i10, ((java.lang.Integer) obj).intValue());
        } else if (o2Var.t() == com.google.android.gms.internal.drive.T0.c.f16991l) {
            o2Var.w(i10);
            ((com.google.android.gms.internal.drive.U1) obj).e(o2Var);
            o2Var.k(i10);
        } else {
            o2Var.k(i10);
            ((com.google.android.gms.internal.drive.U1) obj).e(o2Var);
            o2Var.w(i10);
        }
    }

    public static com.google.android.gms.internal.drive.U1 h() {
        return f16999f;
    }

    final void b(com.google.android.gms.internal.drive.o2 o2Var) {
        if (o2Var.t() == com.google.android.gms.internal.drive.T0.c.f16992m) {
            for (int i9 = this.f17000a - 1; i9 >= 0; i9--) {
                o2Var.o(this.f17001b[i9] >>> 3, this.f17002c[i9]);
            }
            return;
        }
        for (int i10 = 0; i10 < this.f17000a; i10++) {
            o2Var.o(this.f17001b[i10] >>> 3, this.f17002c[i10]);
        }
    }

    final void c(java.lang.StringBuilder sb, int i9) {
        for (int i10 = 0; i10 < this.f17000a; i10++) {
            com.google.android.gms.internal.drive.AbstractC1246t1.c(sb, i9, java.lang.String.valueOf(this.f17001b[i10] >>> 3), this.f17002c[i10]);
        }
    }

    public final void e(com.google.android.gms.internal.drive.o2 o2Var) {
        if (this.f17000a == 0) {
            return;
        }
        if (o2Var.t() == com.google.android.gms.internal.drive.T0.c.f16991l) {
            for (int i9 = 0; i9 < this.f17000a; i9++) {
                d(this.f17001b[i9], this.f17002c[i9], o2Var);
            }
            return;
        }
        for (int i10 = this.f17000a - 1; i10 >= 0; i10--) {
            d(this.f17001b[i10], this.f17002c[i10], o2Var);
        }
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof com.google.android.gms.internal.drive.U1)) {
            return false;
        }
        com.google.android.gms.internal.drive.U1 u12 = (com.google.android.gms.internal.drive.U1) obj;
        int i9 = this.f17000a;
        if (i9 == u12.f17000a) {
            int[] iArr = this.f17001b;
            int[] iArr2 = u12.f17001b;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    java.lang.Object[] objArr = this.f17002c;
                    java.lang.Object[] objArr2 = u12.f17002c;
                    int i11 = this.f17000a;
                    for (int i12 = 0; i12 < i11; i12++) {
                        if (objArr[i12].equals(objArr2[i12])) {
                        }
                    }
                    return true;
                }
                if (iArr[i10] != iArr2[i10]) {
                    break;
                }
                i10++;
            }
        }
        return false;
    }

    public final void f() {
        this.f17004e = false;
    }

    public final int g() {
        int b02;
        int i9 = this.f17003d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f17000a; i11++) {
            int i12 = this.f17001b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                b02 = com.google.android.gms.internal.drive.D0.b0(i13, ((java.lang.Long) this.f17002c[i11]).longValue());
            } else if (i14 == 1) {
                b02 = com.google.android.gms.internal.drive.D0.g0(i13, ((java.lang.Long) this.f17002c[i11]).longValue());
            } else if (i14 == 2) {
                b02 = com.google.android.gms.internal.drive.D0.K(i13, (com.google.android.gms.internal.drive.AbstractC1234p0) this.f17002c[i11]);
            } else if (i14 == 3) {
                b02 = (com.google.android.gms.internal.drive.D0.o(i13) << 1) + ((com.google.android.gms.internal.drive.U1) this.f17002c[i11]).g();
            } else {
                if (i14 != 5) {
                    throw new java.lang.IllegalStateException(com.google.android.gms.internal.drive.W0.c());
                }
                b02 = com.google.android.gms.internal.drive.D0.k0(i13, ((java.lang.Integer) this.f17002c[i11]).intValue());
            }
            i10 += b02;
        }
        this.f17003d = i10;
        return i10;
    }

    public final int hashCode() {
        int i9 = this.f17000a;
        int i10 = (i9 + 527) * 31;
        int[] iArr = this.f17001b;
        int i11 = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i9; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i10 + i12) * 31;
        java.lang.Object[] objArr = this.f17002c;
        int i15 = this.f17000a;
        for (int i16 = 0; i16 < i15; i16++) {
            i11 = (i11 * 31) + objArr[i16].hashCode();
        }
        return i14 + i11;
    }

    public final int i() {
        int i9 = this.f17003d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f17000a; i11++) {
            i10 += com.google.android.gms.internal.drive.D0.X(this.f17001b[i11] >>> 3, (com.google.android.gms.internal.drive.AbstractC1234p0) this.f17002c[i11]);
        }
        this.f17003d = i10;
        return i10;
    }
}
