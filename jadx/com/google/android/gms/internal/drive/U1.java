package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.T0;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class U1 {

    /* renamed from: f, reason: collision with root package name */
    private static final U1 f13916f = new U1(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f13917a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f13918b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f13919c;

    /* renamed from: d, reason: collision with root package name */
    private int f13920d = -1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13921e;

    private U1(int i5, int[] iArr, Object[] objArr, boolean z5) {
        this.f13917a = i5;
        this.f13918b = iArr;
        this.f13919c = objArr;
        this.f13921e = z5;
    }

    static U1 a(U1 u12, U1 u13) {
        int i5 = u12.f13917a + u13.f13917a;
        int[] copyOf = Arrays.copyOf(u12.f13918b, i5);
        System.arraycopy(u13.f13918b, 0, copyOf, u12.f13917a, u13.f13917a);
        Object[] copyOf2 = Arrays.copyOf(u12.f13919c, i5);
        System.arraycopy(u13.f13919c, 0, copyOf2, u12.f13917a, u13.f13917a);
        return new U1(i5, copyOf, copyOf2, true);
    }

    private static void d(int i5, Object obj, o2 o2Var) {
        int i6 = i5 >>> 3;
        int i7 = i5 & 7;
        if (i7 == 0) {
            o2Var.r(i6, ((Long) obj).longValue());
            return;
        }
        if (i7 == 1) {
            o2Var.n(i6, ((Long) obj).longValue());
            return;
        }
        if (i7 == 2) {
            o2Var.E(i6, (AbstractC0874p0) obj);
            return;
        }
        if (i7 != 3) {
            if (i7 != 5) {
                throw new RuntimeException(W0.c());
            }
            o2Var.C(i6, ((Integer) obj).intValue());
        } else if (o2Var.t() == T0.c.f13908l) {
            o2Var.w(i6);
            ((U1) obj).e(o2Var);
            o2Var.k(i6);
        } else {
            o2Var.k(i6);
            ((U1) obj).e(o2Var);
            o2Var.w(i6);
        }
    }

    public static U1 h() {
        return f13916f;
    }

    final void b(o2 o2Var) {
        if (o2Var.t() == T0.c.f13909m) {
            for (int i5 = this.f13917a - 1; i5 >= 0; i5--) {
                o2Var.o(this.f13918b[i5] >>> 3, this.f13919c[i5]);
            }
            return;
        }
        for (int i6 = 0; i6 < this.f13917a; i6++) {
            o2Var.o(this.f13918b[i6] >>> 3, this.f13919c[i6]);
        }
    }

    final void c(StringBuilder sb, int i5) {
        for (int i6 = 0; i6 < this.f13917a; i6++) {
            AbstractC0886t1.c(sb, i5, String.valueOf(this.f13918b[i6] >>> 3), this.f13919c[i6]);
        }
    }

    public final void e(o2 o2Var) {
        if (this.f13917a == 0) {
            return;
        }
        if (o2Var.t() == T0.c.f13908l) {
            for (int i5 = 0; i5 < this.f13917a; i5++) {
                d(this.f13918b[i5], this.f13919c[i5], o2Var);
            }
            return;
        }
        for (int i6 = this.f13917a - 1; i6 >= 0; i6--) {
            d(this.f13918b[i6], this.f13919c[i6], o2Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof U1)) {
            return false;
        }
        U1 u12 = (U1) obj;
        int i5 = this.f13917a;
        if (i5 == u12.f13917a) {
            int[] iArr = this.f13918b;
            int[] iArr2 = u12.f13918b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    Object[] objArr = this.f13919c;
                    Object[] objArr2 = u12.f13919c;
                    int i7 = this.f13917a;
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

    public final void f() {
        this.f13921e = false;
    }

    public final int g() {
        int b02;
        int i5 = this.f13920d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f13917a; i7++) {
            int i8 = this.f13918b[i7];
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            if (i10 == 0) {
                b02 = D0.b0(i9, ((Long) this.f13919c[i7]).longValue());
            } else if (i10 == 1) {
                b02 = D0.g0(i9, ((Long) this.f13919c[i7]).longValue());
            } else if (i10 == 2) {
                b02 = D0.K(i9, (AbstractC0874p0) this.f13919c[i7]);
            } else if (i10 == 3) {
                b02 = (D0.o(i9) << 1) + ((U1) this.f13919c[i7]).g();
            } else {
                if (i10 != 5) {
                    throw new IllegalStateException(W0.c());
                }
                b02 = D0.k0(i9, ((Integer) this.f13919c[i7]).intValue());
            }
            i6 += b02;
        }
        this.f13920d = i6;
        return i6;
    }

    public final int hashCode() {
        int i5 = this.f13917a;
        int i6 = (i5 + 527) * 31;
        int[] iArr = this.f13918b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = (i6 + i8) * 31;
        Object[] objArr = this.f13919c;
        int i11 = this.f13917a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }

    public final int i() {
        int i5 = this.f13920d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f13917a; i7++) {
            i6 += D0.X(this.f13918b[i7] >>> 3, (AbstractC0874p0) this.f13919c[i7]);
        }
        this.f13920d = i6;
        return i6;
    }
}
