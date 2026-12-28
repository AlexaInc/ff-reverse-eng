package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.play_billing.s2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1217s2 {

    /* renamed from: f, reason: collision with root package name */
    private static final C1217s2 f15575f = new C1217s2(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f15576a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f15577b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f15578c;

    /* renamed from: d, reason: collision with root package name */
    private int f15579d = -1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f15580e;

    private C1217s2(int i5, int[] iArr, Object[] objArr, boolean z5) {
        this.f15576a = i5;
        this.f15577b = iArr;
        this.f15578c = objArr;
        this.f15580e = z5;
    }

    public static C1217s2 c() {
        return f15575f;
    }

    static C1217s2 e(C1217s2 c1217s2, C1217s2 c1217s22) {
        int i5 = c1217s2.f15576a + c1217s22.f15576a;
        int[] copyOf = Arrays.copyOf(c1217s2.f15577b, i5);
        System.arraycopy(c1217s22.f15577b, 0, copyOf, c1217s2.f15576a, c1217s22.f15576a);
        Object[] copyOf2 = Arrays.copyOf(c1217s2.f15578c, i5);
        System.arraycopy(c1217s22.f15578c, 0, copyOf2, c1217s2.f15576a, c1217s22.f15576a);
        return new C1217s2(i5, copyOf, copyOf2, true);
    }

    static C1217s2 f() {
        return new C1217s2(0, new int[8], new Object[8], true);
    }

    private final void l(int i5) {
        int[] iArr = this.f15577b;
        if (i5 > iArr.length) {
            int i6 = this.f15576a;
            int i7 = i6 + (i6 / 2);
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f15577b = Arrays.copyOf(iArr, i5);
            this.f15578c = Arrays.copyOf(this.f15578c, i5);
        }
    }

    public final int a() {
        int c5;
        int d5;
        int i5;
        int i6 = this.f15579d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f15576a; i8++) {
            int i9 = this.f15577b[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            if (i11 != 0) {
                if (i11 == 1) {
                    ((Long) this.f15578c[i8]).getClass();
                    i5 = AbstractC1212r1.c(i10 << 3) + 8;
                } else if (i11 == 2) {
                    int i12 = i10 << 3;
                    AbstractC1178k1 abstractC1178k1 = (AbstractC1178k1) this.f15578c[i8];
                    int c6 = AbstractC1212r1.c(i12);
                    int d6 = abstractC1178k1.d();
                    i5 = c6 + AbstractC1212r1.c(d6) + d6;
                } else if (i11 == 3) {
                    int c7 = AbstractC1212r1.c(i10 << 3);
                    c5 = c7 + c7;
                    d5 = ((C1217s2) this.f15578c[i8]).a();
                } else {
                    if (i11 != 5) {
                        throw new IllegalStateException(new M1("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f15578c[i8]).getClass();
                    i5 = AbstractC1212r1.c(i10 << 3) + 4;
                }
                i7 += i5;
            } else {
                int i13 = i10 << 3;
                long longValue = ((Long) this.f15578c[i8]).longValue();
                c5 = AbstractC1212r1.c(i13);
                d5 = AbstractC1212r1.d(longValue);
            }
            i5 = c5 + d5;
            i7 += i5;
        }
        this.f15579d = i7;
        return i7;
    }

    public final int b() {
        int i5 = this.f15579d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f15576a; i7++) {
            int i8 = this.f15577b[i7] >>> 3;
            AbstractC1178k1 abstractC1178k1 = (AbstractC1178k1) this.f15578c[i7];
            int c5 = AbstractC1212r1.c(8);
            int c6 = AbstractC1212r1.c(16) + AbstractC1212r1.c(i8);
            int c7 = AbstractC1212r1.c(24);
            int d5 = abstractC1178k1.d();
            i6 += c5 + c5 + c6 + c7 + AbstractC1212r1.c(d5) + d5;
        }
        this.f15579d = i6;
        return i6;
    }

    final C1217s2 d(C1217s2 c1217s2) {
        if (c1217s2.equals(f15575f)) {
            return this;
        }
        g();
        int i5 = this.f15576a + c1217s2.f15576a;
        l(i5);
        System.arraycopy(c1217s2.f15577b, 0, this.f15577b, this.f15576a, c1217s2.f15576a);
        System.arraycopy(c1217s2.f15578c, 0, this.f15578c, this.f15576a, c1217s2.f15576a);
        this.f15576a = i5;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1217s2)) {
            return false;
        }
        C1217s2 c1217s2 = (C1217s2) obj;
        int i5 = this.f15576a;
        if (i5 == c1217s2.f15576a) {
            int[] iArr = this.f15577b;
            int[] iArr2 = c1217s2.f15577b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    Object[] objArr = this.f15578c;
                    Object[] objArr2 = c1217s2.f15578c;
                    int i7 = this.f15576a;
                    for (int i8 = 0; i8 < i7; i8++) {
                        if (objArr[i8].equals(objArr2[i8])) {
                        }
                    }
                    return true;
                }
                if (iArr[i6] != iArr2[i6]) {
                    break;
                }
                i6++;
            }
        }
        return false;
    }

    final void g() {
        if (!this.f15580e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f15580e) {
            this.f15580e = false;
        }
    }

    public final int hashCode() {
        int i5 = this.f15576a;
        int i6 = i5 + 527;
        int[] iArr = this.f15577b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = ((i6 * 31) + i8) * 31;
        Object[] objArr = this.f15578c;
        int i11 = this.f15576a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }

    final void i(StringBuilder sb, int i5) {
        for (int i6 = 0; i6 < this.f15576a; i6++) {
            AbstractC1144d2.b(sb, i5, String.valueOf(this.f15577b[i6] >>> 3), this.f15578c[i6]);
        }
    }

    final void j(int i5, Object obj) {
        g();
        l(this.f15576a + 1);
        int[] iArr = this.f15577b;
        int i6 = this.f15576a;
        iArr[i6] = i5;
        this.f15578c[i6] = obj;
        this.f15576a = i6 + 1;
    }

    public final void k(C2 c22) {
        if (this.f15576a != 0) {
            for (int i5 = 0; i5 < this.f15576a; i5++) {
                int i6 = this.f15577b[i5];
                Object obj = this.f15578c[i5];
                int i7 = i6 & 7;
                int i8 = i6 >>> 3;
                if (i7 == 0) {
                    c22.l(i8, ((Long) obj).longValue());
                } else if (i7 == 1) {
                    c22.C(i8, ((Long) obj).longValue());
                } else if (i7 == 2) {
                    c22.I(i8, (AbstractC1178k1) obj);
                } else if (i7 == 3) {
                    c22.G(i8);
                    ((C1217s2) obj).k(c22);
                    c22.F(i8);
                } else {
                    if (i7 != 5) {
                        throw new RuntimeException(new M1("Protocol message tag had invalid wire type."));
                    }
                    c22.k(i8, ((Integer) obj).intValue());
                }
            }
        }
    }
}
