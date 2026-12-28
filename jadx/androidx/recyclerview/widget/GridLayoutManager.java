package androidx.recyclerview.widget;

import X.I;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: I, reason: collision with root package name */
    boolean f7707I;

    /* renamed from: J, reason: collision with root package name */
    int f7708J;

    /* renamed from: K, reason: collision with root package name */
    int[] f7709K;

    /* renamed from: L, reason: collision with root package name */
    View[] f7710L;

    /* renamed from: M, reason: collision with root package name */
    final SparseIntArray f7711M;

    /* renamed from: N, reason: collision with root package name */
    final SparseIntArray f7712N;

    /* renamed from: O, reason: collision with root package name */
    c f7713O;

    /* renamed from: P, reason: collision with root package name */
    final Rect f7714P;

    /* renamed from: Q, reason: collision with root package name */
    private boolean f7715Q;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i5, int i6) {
            return i5 % i6;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i5) {
            return 1;
        }
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final SparseIntArray f7718a = new SparseIntArray();

        /* renamed from: b, reason: collision with root package name */
        final SparseIntArray f7719b = new SparseIntArray();

        /* renamed from: c, reason: collision with root package name */
        private boolean f7720c = false;

        /* renamed from: d, reason: collision with root package name */
        private boolean f7721d = false;

        static int a(SparseIntArray sparseIntArray, int i5) {
            int size = sparseIntArray.size() - 1;
            int i6 = 0;
            while (i6 <= size) {
                int i7 = (i6 + size) >>> 1;
                if (sparseIntArray.keyAt(i7) < i5) {
                    i6 = i7 + 1;
                } else {
                    size = i7 - 1;
                }
            }
            int i8 = i6 - 1;
            if (i8 < 0 || i8 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i8);
        }

        int b(int i5, int i6) {
            if (!this.f7721d) {
                return d(i5, i6);
            }
            int i7 = this.f7719b.get(i5, -1);
            if (i7 != -1) {
                return i7;
            }
            int d5 = d(i5, i6);
            this.f7719b.put(i5, d5);
            return d5;
        }

        int c(int i5, int i6) {
            if (!this.f7720c) {
                return e(i5, i6);
            }
            int i7 = this.f7718a.get(i5, -1);
            if (i7 != -1) {
                return i7;
            }
            int e5 = e(i5, i6);
            this.f7718a.put(i5, e5);
            return e5;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int d(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f7721d
                r1 = 0
                if (r0 == 0) goto L25
                android.util.SparseIntArray r0 = r6.f7719b
                int r0 = a(r0, r7)
                r2 = -1
                if (r0 == r2) goto L25
                android.util.SparseIntArray r2 = r6.f7719b
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.c(r0, r8)
                int r0 = r6.f(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L28
                int r2 = r2 + 1
            L23:
                r4 = 0
                goto L28
            L25:
                r2 = 0
                r3 = 0
                goto L23
            L28:
                int r0 = r6.f(r7)
            L2c:
                if (r3 >= r7) goto L41
                int r5 = r6.f(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L39
                int r2 = r2 + 1
                r4 = 0
                goto L3e
            L39:
                if (r4 <= r8) goto L3e
                int r2 = r2 + 1
                r4 = r5
            L3e:
                int r3 = r3 + 1
                goto L2c
            L41:
                int r4 = r4 + r0
                if (r4 <= r8) goto L46
                int r2 = r2 + 1
            L46:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.d(int, int):int");
        }

        public abstract int e(int i5, int i6);

        public abstract int f(int i5);

        public void g() {
            this.f7719b.clear();
        }

        public void h() {
            this.f7718a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f7707I = false;
        this.f7708J = -1;
        this.f7711M = new SparseIntArray();
        this.f7712N = new SparseIntArray();
        this.f7713O = new a();
        this.f7714P = new Rect();
        i3(RecyclerView.o.m0(context, attributeSet, i5, i6).f7909b);
    }

    private void R2(RecyclerView.u uVar, RecyclerView.y yVar, int i5, boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        if (z5) {
            i7 = i5;
            i6 = 0;
            i8 = 1;
        } else {
            i6 = i5 - 1;
            i7 = -1;
            i8 = -1;
        }
        while (i6 != i7) {
            View view = this.f7710L[i6];
            b bVar = (b) view.getLayoutParams();
            int e32 = e3(uVar, yVar, l0(view));
            bVar.f7717f = e32;
            bVar.f7716e = i9;
            i9 += e32;
            i6 += i8;
        }
    }

    private void S2() {
        int O5 = O();
        for (int i5 = 0; i5 < O5; i5++) {
            b bVar = (b) N(i5).getLayoutParams();
            int a5 = bVar.a();
            this.f7711M.put(a5, bVar.f());
            this.f7712N.put(a5, bVar.e());
        }
    }

    private void T2(int i5) {
        this.f7709K = U2(this.f7709K, this.f7708J, i5);
    }

    static int[] U2(int[] iArr, int i5, int i6) {
        int i7;
        if (iArr == null || iArr.length != i5 + 1 || iArr[iArr.length - 1] != i6) {
            iArr = new int[i5 + 1];
        }
        int i8 = 0;
        iArr[0] = 0;
        int i9 = i6 / i5;
        int i10 = i6 % i5;
        int i11 = 0;
        for (int i12 = 1; i12 <= i5; i12++) {
            i8 += i10;
            if (i8 <= 0 || i5 - i8 >= i10) {
                i7 = i9;
            } else {
                i7 = i9 + 1;
                i8 -= i5;
            }
            i11 += i7;
            iArr[i12] = i11;
        }
        return iArr;
    }

    private void V2() {
        this.f7711M.clear();
        this.f7712N.clear();
    }

    private int W2(RecyclerView.y yVar) {
        if (O() != 0 && yVar.b() != 0) {
            X1();
            boolean v22 = v2();
            View c22 = c2(!v22, true);
            View b22 = b2(!v22, true);
            if (c22 != null && b22 != null) {
                int b5 = this.f7713O.b(l0(c22), this.f7708J);
                int b6 = this.f7713O.b(l0(b22), this.f7708J);
                int max = this.f7735x ? Math.max(0, ((this.f7713O.b(yVar.b() - 1, this.f7708J) + 1) - Math.max(b5, b6)) - 1) : Math.max(0, Math.min(b5, b6));
                if (v22) {
                    return Math.round((max * (Math.abs(this.f7732u.d(b22) - this.f7732u.g(c22)) / ((this.f7713O.b(l0(b22), this.f7708J) - this.f7713O.b(l0(c22), this.f7708J)) + 1))) + (this.f7732u.m() - this.f7732u.g(c22)));
                }
                return max;
            }
        }
        return 0;
    }

    private int X2(RecyclerView.y yVar) {
        if (O() != 0 && yVar.b() != 0) {
            X1();
            View c22 = c2(!v2(), true);
            View b22 = b2(!v2(), true);
            if (c22 != null && b22 != null) {
                if (!v2()) {
                    return this.f7713O.b(yVar.b() - 1, this.f7708J) + 1;
                }
                int d5 = this.f7732u.d(b22) - this.f7732u.g(c22);
                int b5 = this.f7713O.b(l0(c22), this.f7708J);
                return (int) ((d5 / ((this.f7713O.b(l0(b22), this.f7708J) - b5) + 1)) * (this.f7713O.b(yVar.b() - 1, this.f7708J) + 1));
            }
        }
        return 0;
    }

    private void Y2(RecyclerView.u uVar, RecyclerView.y yVar, LinearLayoutManager.a aVar, int i5) {
        boolean z5 = i5 == 1;
        int d32 = d3(uVar, yVar, aVar.f7742b);
        if (z5) {
            while (d32 > 0) {
                int i6 = aVar.f7742b;
                if (i6 <= 0) {
                    return;
                }
                int i7 = i6 - 1;
                aVar.f7742b = i7;
                d32 = d3(uVar, yVar, i7);
            }
            return;
        }
        int b5 = yVar.b() - 1;
        int i8 = aVar.f7742b;
        while (i8 < b5) {
            int i9 = i8 + 1;
            int d33 = d3(uVar, yVar, i9);
            if (d33 <= d32) {
                break;
            }
            i8 = i9;
            d32 = d33;
        }
        aVar.f7742b = i8;
    }

    private void Z2() {
        View[] viewArr = this.f7710L;
        if (viewArr == null || viewArr.length != this.f7708J) {
            this.f7710L = new View[this.f7708J];
        }
    }

    private int c3(RecyclerView.u uVar, RecyclerView.y yVar, int i5) {
        if (!yVar.e()) {
            return this.f7713O.b(i5, this.f7708J);
        }
        int f5 = uVar.f(i5);
        if (f5 != -1) {
            return this.f7713O.b(f5, this.f7708J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i5);
        return 0;
    }

    private int d3(RecyclerView.u uVar, RecyclerView.y yVar, int i5) {
        if (!yVar.e()) {
            return this.f7713O.c(i5, this.f7708J);
        }
        int i6 = this.f7712N.get(i5, -1);
        if (i6 != -1) {
            return i6;
        }
        int f5 = uVar.f(i5);
        if (f5 != -1) {
            return this.f7713O.c(f5, this.f7708J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i5);
        return 0;
    }

    private int e3(RecyclerView.u uVar, RecyclerView.y yVar, int i5) {
        if (!yVar.e()) {
            return this.f7713O.f(i5);
        }
        int i6 = this.f7711M.get(i5, -1);
        if (i6 != -1) {
            return i6;
        }
        int f5 = uVar.f(i5);
        if (f5 != -1) {
            return this.f7713O.f(f5);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i5);
        return 1;
    }

    private void f3(float f5, int i5) {
        T2(Math.max(Math.round(f5 * this.f7708J), i5));
    }

    private void g3(View view, int i5, boolean z5) {
        int i6;
        int i7;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f7913b;
        int i8 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i9 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int a32 = a3(bVar.f7716e, bVar.f7717f);
        if (this.f7730s == 1) {
            i7 = RecyclerView.o.P(a32, i5, i9, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            i6 = RecyclerView.o.P(this.f7732u.n(), c0(), i8, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int P5 = RecyclerView.o.P(a32, i5, i8, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int P6 = RecyclerView.o.P(this.f7732u.n(), t0(), i9, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            i6 = P5;
            i7 = P6;
        }
        h3(view, i7, i6, z5);
    }

    private void h3(View view, int i5, int i6, boolean z5) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z5 ? L1(view, i5, i6, pVar) : J1(view, i5, i6, pVar)) {
            view.measure(i5, i6);
        }
    }

    private void j3() {
        int b02;
        int k02;
        if (t2() == 1) {
            b02 = s0() - j0();
            k02 = i0();
        } else {
            b02 = b0() - h0();
            k02 = k0();
        }
        T2(b02 - k02);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.y yVar) {
        return this.f7715Q ? X2(yVar) : super.A(yVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int A1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        j3();
        Z2();
        return super.A1(i5, uVar, yVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        j3();
        Z2();
        return super.C1(i5, uVar, yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G1(Rect rect, int i5, int i6) {
        int s5;
        int s6;
        if (this.f7709K == null) {
            super.G1(rect, i5, i6);
        }
        int i02 = i0() + j0();
        int k02 = k0() + h0();
        if (this.f7730s == 1) {
            s6 = RecyclerView.o.s(i6, rect.height() + k02, f0());
            int[] iArr = this.f7709K;
            s5 = RecyclerView.o.s(i5, iArr[iArr.length - 1] + i02, g0());
        } else {
            s5 = RecyclerView.o.s(i5, rect.width() + i02, g0());
            int[] iArr2 = this.f7709K;
            s6 = RecyclerView.o.s(i6, iArr2[iArr2.length - 1] + k02, f0());
        }
        F1(s5, s6);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return this.f7730s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void I2(boolean z5) {
        if (z5) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.I2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p J(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f3, code lost:
    
        if (r13 == (r2 > r4)) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View N0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.u r26, androidx.recyclerview.widget.RecyclerView.y r27) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.N0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.RecyclerView$y):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean P1() {
        return this.f7725D == null && !this.f7707I;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void R1(RecyclerView.y yVar, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int i5 = this.f7708J;
        for (int i6 = 0; i6 < this.f7708J && cVar.c(yVar) && i5 > 0; i6++) {
            int i7 = cVar.f7753d;
            cVar2.a(i7, Math.max(0, cVar.f7756g));
            i5 -= this.f7713O.f(i7);
            cVar.f7753d += cVar.f7754e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int S(RecyclerView.u uVar, RecyclerView.y yVar) {
        if (this.f7730s == 1) {
            return this.f7708J;
        }
        if (yVar.b() < 1) {
            return 0;
        }
        return c3(uVar, yVar, yVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView.u uVar, RecyclerView.y yVar, View view, I i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.S0(view, i5);
            return;
        }
        b bVar = (b) layoutParams;
        int c32 = c3(uVar, yVar, bVar.a());
        if (this.f7730s == 0) {
            i5.n0(I.f.a(bVar.e(), bVar.f(), c32, 1, false, false));
        } else {
            i5.n0(I.f.a(c32, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView, int i5, int i6) {
        this.f7713O.h();
        this.f7713O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView) {
        this.f7713O.h();
        this.f7713O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i5, int i6, int i7) {
        this.f7713O.h();
        this.f7713O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView recyclerView, int i5, int i6) {
        this.f7713O.h();
        this.f7713O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView recyclerView, int i5, int i6, Object obj) {
        this.f7713O.h();
        this.f7713O.g();
    }

    int a3(int i5, int i6) {
        if (this.f7730s != 1 || !u2()) {
            int[] iArr = this.f7709K;
            return iArr[i6 + i5] - iArr[i5];
        }
        int[] iArr2 = this.f7709K;
        int i7 = this.f7708J;
        return iArr2[i7 - i5] - iArr2[(i7 - i5) - i6];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.u uVar, RecyclerView.y yVar) {
        if (yVar.e()) {
            S2();
        }
        super.b1(uVar, yVar);
        V2();
    }

    public int b3() {
        return this.f7708J;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView.y yVar) {
        super.c1(yVar);
        this.f7707I = false;
    }

    public void i3(int i5) {
        if (i5 == this.f7708J) {
            return;
        }
        this.f7707I = true;
        if (i5 >= 1) {
            this.f7708J = i5;
            this.f7713O.h();
            x1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i5);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View l2(RecyclerView.u uVar, RecyclerView.y yVar, int i5, int i6, int i7) {
        X1();
        int m5 = this.f7732u.m();
        int i8 = this.f7732u.i();
        int i9 = i6 > i5 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i5 != i6) {
            View N5 = N(i5);
            int l02 = l0(N5);
            if (l02 >= 0 && l02 < i7 && d3(uVar, yVar, l02) == 0) {
                if (((RecyclerView.p) N5.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = N5;
                    }
                } else {
                    if (this.f7732u.g(N5) < i8 && this.f7732u.d(N5) >= m5) {
                        return N5;
                    }
                    if (view == null) {
                        view = N5;
                    }
                }
            }
            i5 += i9;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int o0(RecyclerView.u uVar, RecyclerView.y yVar) {
        if (this.f7730s == 0) {
            return this.f7708J;
        }
        if (yVar.b() < 1) {
            return 0;
        }
        return c3(uVar, yVar, yVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean r(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.y yVar) {
        return this.f7715Q ? W2(yVar) : super.w(yVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
    
        r21.f7747b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void w2(androidx.recyclerview.widget.RecyclerView.u r18, androidx.recyclerview.widget.RecyclerView.y r19, androidx.recyclerview.widget.LinearLayoutManager.c r20, androidx.recyclerview.widget.LinearLayoutManager.b r21) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.w2(androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.RecyclerView$y, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.y yVar) {
        return this.f7715Q ? X2(yVar) : super.x(yVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void y2(RecyclerView.u uVar, RecyclerView.y yVar, LinearLayoutManager.a aVar, int i5) {
        super.y2(uVar, yVar, aVar, i5);
        j3();
        if (yVar.b() > 0 && !yVar.e()) {
            Y2(uVar, yVar, aVar, i5);
        }
        Z2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.y yVar) {
        return this.f7715Q ? W2(yVar) : super.z(yVar);
    }

    public static class b extends RecyclerView.p {

        /* renamed from: e, reason: collision with root package name */
        int f7716e;

        /* renamed from: f, reason: collision with root package name */
        int f7717f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7716e = -1;
            this.f7717f = 0;
        }

        public int e() {
            return this.f7716e;
        }

        public int f() {
            return this.f7717f;
        }

        public b(int i5, int i6) {
            super(i5, i6);
            this.f7716e = -1;
            this.f7717f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7716e = -1;
            this.f7717f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7716e = -1;
            this.f7717f = 0;
        }
    }

    public GridLayoutManager(Context context, int i5, int i6, boolean z5) {
        super(context, i6, z5);
        this.f7707I = false;
        this.f7708J = -1;
        this.f7711M = new SparseIntArray();
        this.f7712N = new SparseIntArray();
        this.f7713O = new a();
        this.f7714P = new Rect();
        i3(i5);
    }
}
