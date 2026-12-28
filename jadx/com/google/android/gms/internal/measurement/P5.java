package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P5 {

    /* renamed from: f, reason: collision with root package name */
    private static final P5 f14427f = new P5(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f14428a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f14429b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f14430c;

    /* renamed from: d, reason: collision with root package name */
    private int f14431d = -1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14432e;

    private P5(int i5, int[] iArr, Object[] objArr, boolean z5) {
        this.f14428a = i5;
        this.f14429b = iArr;
        this.f14430c = objArr;
        this.f14432e = z5;
    }

    public static P5 c() {
        return f14427f;
    }

    static P5 e(P5 p5, P5 p52) {
        int i5 = p5.f14428a + p52.f14428a;
        int[] copyOf = Arrays.copyOf(p5.f14429b, i5);
        System.arraycopy(p52.f14429b, 0, copyOf, p5.f14428a, p52.f14428a);
        Object[] copyOf2 = Arrays.copyOf(p5.f14430c, i5);
        System.arraycopy(p52.f14430c, 0, copyOf2, p5.f14428a, p52.f14428a);
        return new P5(i5, copyOf, copyOf2, true);
    }

    static P5 f() {
        return new P5(0, new int[8], new Object[8], true);
    }

    private final void l(int i5) {
        int[] iArr = this.f14429b;
        if (i5 > iArr.length) {
            int i6 = this.f14428a;
            int i7 = i6 + (i6 / 2);
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f14429b = Arrays.copyOf(iArr, i5);
            this.f14430c = Arrays.copyOf(this.f14430c, i5);
        }
    }

    public final int a() {
        int z5;
        int a5;
        int i5;
        int i6 = this.f14431d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f14428a; i8++) {
            int i9 = this.f14429b[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            if (i11 != 0) {
                if (i11 == 1) {
                    ((Long) this.f14430c[i8]).getClass();
                    i5 = L4.z(i10 << 3) + 8;
                } else if (i11 == 2) {
                    int i12 = i10 << 3;
                    E4 e42 = (E4) this.f14430c[i8];
                    int z6 = L4.z(i12);
                    int d5 = e42.d();
                    i5 = z6 + L4.z(d5) + d5;
                } else if (i11 == 3) {
                    int z7 = L4.z(i10 << 3);
                    z5 = z7 + z7;
                    a5 = ((P5) this.f14430c[i8]).a();
                } else {
                    if (i11 != 5) {
                        throw new IllegalStateException(new C0974h5("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f14430c[i8]).getClass();
                    i5 = L4.z(i10 << 3) + 4;
                }
                i7 += i5;
            } else {
                int i13 = i10 << 3;
                long longValue = ((Long) this.f14430c[i8]).longValue();
                z5 = L4.z(i13);
                a5 = L4.a(longValue);
            }
            i5 = z5 + a5;
            i7 += i5;
        }
        this.f14431d = i7;
        return i7;
    }

    public final int b() {
        int i5 = this.f14431d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f14428a; i7++) {
            int i8 = this.f14429b[i7] >>> 3;
            E4 e42 = (E4) this.f14430c[i7];
            int z5 = L4.z(8);
            int z6 = L4.z(16) + L4.z(i8);
            int z7 = L4.z(24);
            int d5 = e42.d();
            i6 += z5 + z5 + z6 + z7 + L4.z(d5) + d5;
        }
        this.f14431d = i6;
        return i6;
    }

    final P5 d(P5 p5) {
        if (p5.equals(f14427f)) {
            return this;
        }
        g();
        int i5 = this.f14428a + p5.f14428a;
        l(i5);
        System.arraycopy(p5.f14429b, 0, this.f14429b, this.f14428a, p5.f14428a);
        System.arraycopy(p5.f14430c, 0, this.f14430c, this.f14428a, p5.f14428a);
        this.f14428a = i5;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof P5)) {
            return false;
        }
        P5 p5 = (P5) obj;
        int i5 = this.f14428a;
        if (i5 == p5.f14428a) {
            int[] iArr = this.f14429b;
            int[] iArr2 = p5.f14429b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    Object[] objArr = this.f14430c;
                    Object[] objArr2 = p5.f14430c;
                    int i7 = this.f14428a;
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
        if (!this.f14432e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f14432e) {
            this.f14432e = false;
        }
    }

    public final int hashCode() {
        int i5 = this.f14428a;
        int i6 = i5 + 527;
        int[] iArr = this.f14429b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = ((i6 * 31) + i8) * 31;
        Object[] objArr = this.f14430c;
        int i11 = this.f14428a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }

    final void i(StringBuilder sb, int i5) {
        for (int i6 = 0; i6 < this.f14428a; i6++) {
            AbstractC1124z5.b(sb, i5, String.valueOf(this.f14429b[i6] >>> 3), this.f14430c[i6]);
        }
    }

    final void j(int i5, Object obj) {
        g();
        l(this.f14428a + 1);
        int[] iArr = this.f14429b;
        int i6 = this.f14428a;
        iArr[i6] = i5;
        this.f14430c[i6] = obj;
        this.f14428a = i6 + 1;
    }

    public final void k(Z5 z5) {
        if (this.f14428a != 0) {
            for (int i5 = 0; i5 < this.f14428a; i5++) {
                int i6 = this.f14429b[i5];
                Object obj = this.f14430c[i5];
                int i7 = i6 & 7;
                int i8 = i6 >>> 3;
                if (i7 == 0) {
                    z5.l(i8, ((Long) obj).longValue());
                } else if (i7 == 1) {
                    z5.C(i8, ((Long) obj).longValue());
                } else if (i7 == 2) {
                    z5.J(i8, (E4) obj);
                } else if (i7 == 3) {
                    z5.G(i8);
                    ((P5) obj).k(z5);
                    z5.F(i8);
                } else {
                    if (i7 != 5) {
                        throw new RuntimeException(new C0974h5("Protocol message tag had invalid wire type."));
                    }
                    z5.k(i8, ((Integer) obj).intValue());
                }
            }
        }
    }
}
