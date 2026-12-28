package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.s2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1577s2 {

    /* renamed from: f, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.C1577s2 f18658f = new com.google.android.gms.internal.play_billing.C1577s2(0, new int[0], new java.lang.Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f18659a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f18660b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object[] f18661c;

    /* renamed from: d, reason: collision with root package name */
    private int f18662d = -1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f18663e;

    private C1577s2(int i9, int[] iArr, java.lang.Object[] objArr, boolean z9) {
        this.f18659a = i9;
        this.f18660b = iArr;
        this.f18661c = objArr;
        this.f18663e = z9;
    }

    public static com.google.android.gms.internal.play_billing.C1577s2 c() {
        return f18658f;
    }

    static com.google.android.gms.internal.play_billing.C1577s2 e(com.google.android.gms.internal.play_billing.C1577s2 c1577s2, com.google.android.gms.internal.play_billing.C1577s2 c1577s22) {
        int i9 = c1577s2.f18659a + c1577s22.f18659a;
        int[] copyOf = java.util.Arrays.copyOf(c1577s2.f18660b, i9);
        java.lang.System.arraycopy(c1577s22.f18660b, 0, copyOf, c1577s2.f18659a, c1577s22.f18659a);
        java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(c1577s2.f18661c, i9);
        java.lang.System.arraycopy(c1577s22.f18661c, 0, copyOf2, c1577s2.f18659a, c1577s22.f18659a);
        return new com.google.android.gms.internal.play_billing.C1577s2(i9, copyOf, copyOf2, true);
    }

    static com.google.android.gms.internal.play_billing.C1577s2 f() {
        return new com.google.android.gms.internal.play_billing.C1577s2(0, new int[8], new java.lang.Object[8], true);
    }

    private final void l(int i9) {
        int[] iArr = this.f18660b;
        if (i9 > iArr.length) {
            int i10 = this.f18659a;
            int i11 = i10 + (i10 / 2);
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f18660b = java.util.Arrays.copyOf(iArr, i9);
            this.f18661c = java.util.Arrays.copyOf(this.f18661c, i9);
        }
    }

    public final int a() {
        int c9;
        int d9;
        int i9;
        int i10 = this.f18662d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f18659a; i12++) {
            int i13 = this.f18660b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((java.lang.Long) this.f18661c[i12]).getClass();
                    i9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    com.google.android.gms.internal.play_billing.AbstractC1538k1 abstractC1538k1 = (com.google.android.gms.internal.play_billing.AbstractC1538k1) this.f18661c[i12];
                    int c10 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(i16);
                    int d10 = abstractC1538k1.d();
                    i9 = c10 + com.google.android.gms.internal.play_billing.AbstractC1572r1.c(d10) + d10;
                } else if (i15 == 3) {
                    int c11 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(i14 << 3);
                    c9 = c11 + c11;
                    d9 = ((com.google.android.gms.internal.play_billing.C1577s2) this.f18661c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new java.lang.IllegalStateException(new com.google.android.gms.internal.play_billing.M1("Protocol message tag had invalid wire type."));
                    }
                    ((java.lang.Integer) this.f18661c[i12]).getClass();
                    i9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(i14 << 3) + 4;
                }
                i11 += i9;
            } else {
                int i17 = i14 << 3;
                long longValue = ((java.lang.Long) this.f18661c[i12]).longValue();
                c9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(i17);
                d9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.d(longValue);
            }
            i9 = c9 + d9;
            i11 += i9;
        }
        this.f18662d = i11;
        return i11;
    }

    public final int b() {
        int i9 = this.f18662d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f18659a; i11++) {
            int i12 = this.f18660b[i11] >>> 3;
            com.google.android.gms.internal.play_billing.AbstractC1538k1 abstractC1538k1 = (com.google.android.gms.internal.play_billing.AbstractC1538k1) this.f18661c[i11];
            int c9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(8);
            int c10 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(16) + com.google.android.gms.internal.play_billing.AbstractC1572r1.c(i12);
            int c11 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(24);
            int d9 = abstractC1538k1.d();
            i10 += c9 + c9 + c10 + c11 + com.google.android.gms.internal.play_billing.AbstractC1572r1.c(d9) + d9;
        }
        this.f18662d = i10;
        return i10;
    }

    final com.google.android.gms.internal.play_billing.C1577s2 d(com.google.android.gms.internal.play_billing.C1577s2 c1577s2) {
        if (c1577s2.equals(f18658f)) {
            return this;
        }
        g();
        int i9 = this.f18659a + c1577s2.f18659a;
        l(i9);
        java.lang.System.arraycopy(c1577s2.f18660b, 0, this.f18660b, this.f18659a, c1577s2.f18659a);
        java.lang.System.arraycopy(c1577s2.f18661c, 0, this.f18661c, this.f18659a, c1577s2.f18659a);
        this.f18659a = i9;
        return this;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof com.google.android.gms.internal.play_billing.C1577s2)) {
            return false;
        }
        com.google.android.gms.internal.play_billing.C1577s2 c1577s2 = (com.google.android.gms.internal.play_billing.C1577s2) obj;
        int i9 = this.f18659a;
        if (i9 == c1577s2.f18659a) {
            int[] iArr = this.f18660b;
            int[] iArr2 = c1577s2.f18660b;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    java.lang.Object[] objArr = this.f18661c;
                    java.lang.Object[] objArr2 = c1577s2.f18661c;
                    int i11 = this.f18659a;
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
        if (!this.f18663e) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f18663e) {
            this.f18663e = false;
        }
    }

    public final int hashCode() {
        int i9 = this.f18659a;
        int i10 = i9 + 527;
        int[] iArr = this.f18660b;
        int i11 = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i9; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i10 * 31) + i12) * 31;
        java.lang.Object[] objArr = this.f18661c;
        int i15 = this.f18659a;
        for (int i16 = 0; i16 < i15; i16++) {
            i11 = (i11 * 31) + objArr[i16].hashCode();
        }
        return i14 + i11;
    }

    final void i(java.lang.StringBuilder sb, int i9) {
        for (int i10 = 0; i10 < this.f18659a; i10++) {
            com.google.android.gms.internal.play_billing.AbstractC1504d2.b(sb, i9, java.lang.String.valueOf(this.f18660b[i10] >>> 3), this.f18661c[i10]);
        }
    }

    final void j(int i9, java.lang.Object obj) {
        g();
        l(this.f18659a + 1);
        int[] iArr = this.f18660b;
        int i10 = this.f18659a;
        iArr[i10] = i9;
        this.f18661c[i10] = obj;
        this.f18659a = i10 + 1;
    }

    public final void k(com.google.android.gms.internal.play_billing.C2 c22) {
        if (this.f18659a != 0) {
            for (int i9 = 0; i9 < this.f18659a; i9++) {
                int i10 = this.f18660b[i9];
                java.lang.Object obj = this.f18661c[i9];
                int i11 = i10 & 7;
                int i12 = i10 >>> 3;
                if (i11 == 0) {
                    c22.l(i12, ((java.lang.Long) obj).longValue());
                } else if (i11 == 1) {
                    c22.C(i12, ((java.lang.Long) obj).longValue());
                } else if (i11 == 2) {
                    c22.I(i12, (com.google.android.gms.internal.play_billing.AbstractC1538k1) obj);
                } else if (i11 == 3) {
                    c22.G(i12);
                    ((com.google.android.gms.internal.play_billing.C1577s2) obj).k(c22);
                    c22.F(i12);
                } else {
                    if (i11 != 5) {
                        throw new java.lang.RuntimeException(new com.google.android.gms.internal.play_billing.M1("Protocol message tag had invalid wire type."));
                    }
                    c22.k(i12, ((java.lang.Integer) obj).intValue());
                }
            }
        }
    }
}
