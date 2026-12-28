package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.l0;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g0 {

    /* renamed from: f, reason: collision with root package name */
    private static final g0 f6534f = new g0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f6535a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f6536b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f6537c;

    /* renamed from: d, reason: collision with root package name */
    private int f6538d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6539e;

    private g0() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i5) {
        int[] iArr = this.f6536b;
        if (i5 > iArr.length) {
            int i6 = this.f6535a;
            int i7 = i6 + (i6 / 2);
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f6536b = Arrays.copyOf(iArr, i5);
            this.f6537c = Arrays.copyOf(this.f6537c, i5);
        }
    }

    public static g0 c() {
        return f6534f;
    }

    private static int f(int[] iArr, int i5) {
        int i6 = 17;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        return i6;
    }

    private static int g(Object[] objArr, int i5) {
        int i6 = 17;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 = (i6 * 31) + objArr[i7].hashCode();
        }
        return i6;
    }

    static g0 j(g0 g0Var, g0 g0Var2) {
        int i5 = g0Var.f6535a + g0Var2.f6535a;
        int[] copyOf = Arrays.copyOf(g0Var.f6536b, i5);
        System.arraycopy(g0Var2.f6536b, 0, copyOf, g0Var.f6535a, g0Var2.f6535a);
        Object[] copyOf2 = Arrays.copyOf(g0Var.f6537c, i5);
        System.arraycopy(g0Var2.f6537c, 0, copyOf2, g0Var.f6535a, g0Var2.f6535a);
        return new g0(i5, copyOf, copyOf2, true);
    }

    static g0 k() {
        return new g0();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (!objArr[i6].equals(objArr2[i6])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (iArr[i6] != iArr2[i6]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i5, Object obj, l0 l0Var) {
        int a5 = k0.a(i5);
        int b5 = k0.b(i5);
        if (b5 == 0) {
            l0Var.writeInt64(a5, ((Long) obj).longValue());
            return;
        }
        if (b5 == 1) {
            l0Var.writeFixed64(a5, ((Long) obj).longValue());
            return;
        }
        if (b5 == 2) {
            l0Var.c(a5, (AbstractC0477f) obj);
            return;
        }
        if (b5 != 3) {
            if (b5 != 5) {
                throw new RuntimeException(C0492v.e());
            }
            l0Var.writeFixed32(a5, ((Integer) obj).intValue());
        } else if (l0Var.fieldOrder() == l0.a.ASCENDING) {
            l0Var.writeStartGroup(a5);
            ((g0) obj).r(l0Var);
            l0Var.writeEndGroup(a5);
        } else {
            l0Var.writeEndGroup(a5);
            ((g0) obj).r(l0Var);
            l0Var.writeStartGroup(a5);
        }
    }

    void a() {
        if (!this.f6539e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int R5;
        int i5 = this.f6538d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f6535a; i7++) {
            int i8 = this.f6536b[i7];
            int a5 = k0.a(i8);
            int b5 = k0.b(i8);
            if (b5 == 0) {
                R5 = AbstractC0480i.R(a5, ((Long) this.f6537c[i7]).longValue());
            } else if (b5 == 1) {
                R5 = AbstractC0480i.n(a5, ((Long) this.f6537c[i7]).longValue());
            } else if (b5 == 2) {
                R5 = AbstractC0480i.f(a5, (AbstractC0477f) this.f6537c[i7]);
            } else if (b5 == 3) {
                R5 = (AbstractC0480i.O(a5) * 2) + ((g0) this.f6537c[i7]).d();
            } else {
                if (b5 != 5) {
                    throw new IllegalStateException(C0492v.e());
                }
                R5 = AbstractC0480i.l(a5, ((Integer) this.f6537c[i7]).intValue());
            }
            i6 += R5;
        }
        this.f6538d = i6;
        return i6;
    }

    public int e() {
        int i5 = this.f6538d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f6535a; i7++) {
            i6 += AbstractC0480i.D(k0.a(this.f6536b[i7]), (AbstractC0477f) this.f6537c[i7]);
        }
        this.f6538d = i6;
        return i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        int i5 = this.f6535a;
        return i5 == g0Var.f6535a && o(this.f6536b, g0Var.f6536b, i5) && l(this.f6537c, g0Var.f6537c, this.f6535a);
    }

    public void h() {
        if (this.f6539e) {
            this.f6539e = false;
        }
    }

    public int hashCode() {
        int i5 = this.f6535a;
        return ((((527 + i5) * 31) + f(this.f6536b, i5)) * 31) + g(this.f6537c, this.f6535a);
    }

    g0 i(g0 g0Var) {
        if (g0Var.equals(c())) {
            return this;
        }
        a();
        int i5 = this.f6535a + g0Var.f6535a;
        b(i5);
        System.arraycopy(g0Var.f6536b, 0, this.f6536b, this.f6535a, g0Var.f6535a);
        System.arraycopy(g0Var.f6537c, 0, this.f6537c, this.f6535a, g0Var.f6535a);
        this.f6535a = i5;
        return this;
    }

    final void m(StringBuilder sb, int i5) {
        for (int i6 = 0; i6 < this.f6535a; i6++) {
            L.d(sb, i5, String.valueOf(k0.a(this.f6536b[i6])), this.f6537c[i6]);
        }
    }

    void n(int i5, Object obj) {
        a();
        b(this.f6535a + 1);
        int[] iArr = this.f6536b;
        int i6 = this.f6535a;
        iArr[i6] = i5;
        this.f6537c[i6] = obj;
        this.f6535a = i6 + 1;
    }

    void p(l0 l0Var) {
        if (l0Var.fieldOrder() == l0.a.DESCENDING) {
            for (int i5 = this.f6535a - 1; i5 >= 0; i5--) {
                l0Var.writeMessageSetItem(k0.a(this.f6536b[i5]), this.f6537c[i5]);
            }
            return;
        }
        for (int i6 = 0; i6 < this.f6535a; i6++) {
            l0Var.writeMessageSetItem(k0.a(this.f6536b[i6]), this.f6537c[i6]);
        }
    }

    public void r(l0 l0Var) {
        if (this.f6535a == 0) {
            return;
        }
        if (l0Var.fieldOrder() == l0.a.ASCENDING) {
            for (int i5 = 0; i5 < this.f6535a; i5++) {
                q(this.f6536b[i5], this.f6537c[i5], l0Var);
            }
            return;
        }
        for (int i6 = this.f6535a - 1; i6 >= 0; i6--) {
            q(this.f6536b[i6], this.f6537c[i6], l0Var);
        }
    }

    private g0(int i5, int[] iArr, Object[] objArr, boolean z5) {
        this.f6538d = -1;
        this.f6535a = i5;
        this.f6536b = iArr;
        this.f6537c = objArr;
        this.f6539e = z5;
    }
}
