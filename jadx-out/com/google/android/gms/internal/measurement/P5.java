package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P5 {

    /* renamed from: f, reason: collision with root package name */
    private static final com.google.android.gms.internal.measurement.P5 f17510f = new com.google.android.gms.internal.measurement.P5(0, new int[0], new java.lang.Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f17511a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f17512b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object[] f17513c;

    /* renamed from: d, reason: collision with root package name */
    private int f17514d = -1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f17515e;

    private P5(int i9, int[] iArr, java.lang.Object[] objArr, boolean z9) {
        this.f17511a = i9;
        this.f17512b = iArr;
        this.f17513c = objArr;
        this.f17515e = z9;
    }

    public static com.google.android.gms.internal.measurement.P5 c() {
        return f17510f;
    }

    static com.google.android.gms.internal.measurement.P5 e(com.google.android.gms.internal.measurement.P5 p52, com.google.android.gms.internal.measurement.P5 p53) {
        int i9 = p52.f17511a + p53.f17511a;
        int[] copyOf = java.util.Arrays.copyOf(p52.f17512b, i9);
        java.lang.System.arraycopy(p53.f17512b, 0, copyOf, p52.f17511a, p53.f17511a);
        java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(p52.f17513c, i9);
        java.lang.System.arraycopy(p53.f17513c, 0, copyOf2, p52.f17511a, p53.f17511a);
        return new com.google.android.gms.internal.measurement.P5(i9, copyOf, copyOf2, true);
    }

    static com.google.android.gms.internal.measurement.P5 f() {
        return new com.google.android.gms.internal.measurement.P5(0, new int[8], new java.lang.Object[8], true);
    }

    private final void l(int i9) {
        int[] iArr = this.f17512b;
        if (i9 > iArr.length) {
            int i10 = this.f17511a;
            int i11 = i10 + (i10 / 2);
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f17512b = java.util.Arrays.copyOf(iArr, i9);
            this.f17513c = java.util.Arrays.copyOf(this.f17513c, i9);
        }
    }

    public final int a() {
        int z9;
        int a9;
        int i9;
        int i10 = this.f17514d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f17511a; i12++) {
            int i13 = this.f17512b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((java.lang.Long) this.f17513c[i12]).getClass();
                    i9 = com.google.android.gms.internal.measurement.L4.z(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    com.google.android.gms.internal.measurement.E4 e42 = (com.google.android.gms.internal.measurement.E4) this.f17513c[i12];
                    int z10 = com.google.android.gms.internal.measurement.L4.z(i16);
                    int d9 = e42.d();
                    i9 = z10 + com.google.android.gms.internal.measurement.L4.z(d9) + d9;
                } else if (i15 == 3) {
                    int z11 = com.google.android.gms.internal.measurement.L4.z(i14 << 3);
                    z9 = z11 + z11;
                    a9 = ((com.google.android.gms.internal.measurement.P5) this.f17513c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new java.lang.IllegalStateException(new com.google.android.gms.internal.measurement.C1334h5("Protocol message tag had invalid wire type."));
                    }
                    ((java.lang.Integer) this.f17513c[i12]).getClass();
                    i9 = com.google.android.gms.internal.measurement.L4.z(i14 << 3) + 4;
                }
                i11 += i9;
            } else {
                int i17 = i14 << 3;
                long longValue = ((java.lang.Long) this.f17513c[i12]).longValue();
                z9 = com.google.android.gms.internal.measurement.L4.z(i17);
                a9 = com.google.android.gms.internal.measurement.L4.a(longValue);
            }
            i9 = z9 + a9;
            i11 += i9;
        }
        this.f17514d = i11;
        return i11;
    }

    public final int b() {
        int i9 = this.f17514d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f17511a; i11++) {
            int i12 = this.f17512b[i11] >>> 3;
            com.google.android.gms.internal.measurement.E4 e42 = (com.google.android.gms.internal.measurement.E4) this.f17513c[i11];
            int z9 = com.google.android.gms.internal.measurement.L4.z(8);
            int z10 = com.google.android.gms.internal.measurement.L4.z(16) + com.google.android.gms.internal.measurement.L4.z(i12);
            int z11 = com.google.android.gms.internal.measurement.L4.z(24);
            int d9 = e42.d();
            i10 += z9 + z9 + z10 + z11 + com.google.android.gms.internal.measurement.L4.z(d9) + d9;
        }
        this.f17514d = i10;
        return i10;
    }

    final com.google.android.gms.internal.measurement.P5 d(com.google.android.gms.internal.measurement.P5 p52) {
        if (p52.equals(f17510f)) {
            return this;
        }
        g();
        int i9 = this.f17511a + p52.f17511a;
        l(i9);
        java.lang.System.arraycopy(p52.f17512b, 0, this.f17512b, this.f17511a, p52.f17511a);
        java.lang.System.arraycopy(p52.f17513c, 0, this.f17513c, this.f17511a, p52.f17511a);
        this.f17511a = i9;
        return this;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof com.google.android.gms.internal.measurement.P5)) {
            return false;
        }
        com.google.android.gms.internal.measurement.P5 p52 = (com.google.android.gms.internal.measurement.P5) obj;
        int i9 = this.f17511a;
        if (i9 == p52.f17511a) {
            int[] iArr = this.f17512b;
            int[] iArr2 = p52.f17512b;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    java.lang.Object[] objArr = this.f17513c;
                    java.lang.Object[] objArr2 = p52.f17513c;
                    int i11 = this.f17511a;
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

    final void g() {
        if (!this.f17515e) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f17515e) {
            this.f17515e = false;
        }
    }

    public final int hashCode() {
        int i9 = this.f17511a;
        int i10 = i9 + 527;
        int[] iArr = this.f17512b;
        int i11 = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i9; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i10 * 31) + i12) * 31;
        java.lang.Object[] objArr = this.f17513c;
        int i15 = this.f17511a;
        for (int i16 = 0; i16 < i15; i16++) {
            i11 = (i11 * 31) + objArr[i16].hashCode();
        }
        return i14 + i11;
    }

    final void i(java.lang.StringBuilder sb, int i9) {
        for (int i10 = 0; i10 < this.f17511a; i10++) {
            com.google.android.gms.internal.measurement.AbstractC1484z5.b(sb, i9, java.lang.String.valueOf(this.f17512b[i10] >>> 3), this.f17513c[i10]);
        }
    }

    final void j(int i9, java.lang.Object obj) {
        g();
        l(this.f17511a + 1);
        int[] iArr = this.f17512b;
        int i10 = this.f17511a;
        iArr[i10] = i9;
        this.f17513c[i10] = obj;
        this.f17511a = i10 + 1;
    }

    public final void k(com.google.android.gms.internal.measurement.Z5 z52) {
        if (this.f17511a != 0) {
            for (int i9 = 0; i9 < this.f17511a; i9++) {
                int i10 = this.f17512b[i9];
                java.lang.Object obj = this.f17513c[i9];
                int i11 = i10 & 7;
                int i12 = i10 >>> 3;
                if (i11 == 0) {
                    z52.l(i12, ((java.lang.Long) obj).longValue());
                } else if (i11 == 1) {
                    z52.C(i12, ((java.lang.Long) obj).longValue());
                } else if (i11 == 2) {
                    z52.J(i12, (com.google.android.gms.internal.measurement.E4) obj);
                } else if (i11 == 3) {
                    z52.G(i12);
                    ((com.google.android.gms.internal.measurement.P5) obj).k(z52);
                    z52.F(i12);
                } else {
                    if (i11 != 5) {
                        throw new java.lang.RuntimeException(new com.google.android.gms.internal.measurement.C1334h5("Protocol message tag had invalid wire type."));
                    }
                    z52.k(i12, ((java.lang.Integer) obj).intValue());
                }
            }
        }
    }
}
