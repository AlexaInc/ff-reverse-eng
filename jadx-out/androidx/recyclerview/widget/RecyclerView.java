package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class RecyclerView extends android.view.ViewGroup implements W.B {

    /* renamed from: Z1, reason: collision with root package name */
    private static final int[] f10729Z1 = {android.R.attr.nestedScrollingEnabled};

    /* renamed from: a2, reason: collision with root package name */
    static final boolean f10730a2;

    /* renamed from: b2, reason: collision with root package name */
    static final boolean f10731b2;

    /* renamed from: c2, reason: collision with root package name */
    static final boolean f10732c2;

    /* renamed from: d2, reason: collision with root package name */
    static final boolean f10733d2;

    /* renamed from: e2, reason: collision with root package name */
    private static final boolean f10734e2;

    /* renamed from: f2, reason: collision with root package name */
    private static final boolean f10735f2;

    /* renamed from: g2, reason: collision with root package name */
    private static final java.lang.Class[] f10736g2;

    /* renamed from: h2, reason: collision with root package name */
    static final android.view.animation.Interpolator f10737h2;

    /* renamed from: A1, reason: collision with root package name */
    private androidx.recyclerview.widget.RecyclerView.q f10738A1;

    /* renamed from: B1, reason: collision with root package name */
    private final int f10739B1;

    /* renamed from: C1, reason: collision with root package name */
    private final int f10740C1;

    /* renamed from: D1, reason: collision with root package name */
    private float f10741D1;

    /* renamed from: E1, reason: collision with root package name */
    private float f10742E1;

    /* renamed from: F1, reason: collision with root package name */
    private boolean f10743F1;

    /* renamed from: G1, reason: collision with root package name */
    final androidx.recyclerview.widget.RecyclerView.A f10744G1;

    /* renamed from: H1, reason: collision with root package name */
    androidx.recyclerview.widget.e f10745H1;

    /* renamed from: I1, reason: collision with root package name */
    androidx.recyclerview.widget.e.b f10746I1;

    /* renamed from: J1, reason: collision with root package name */
    final androidx.recyclerview.widget.RecyclerView.y f10747J1;

    /* renamed from: K1, reason: collision with root package name */
    private androidx.recyclerview.widget.RecyclerView.s f10748K1;

    /* renamed from: L1, reason: collision with root package name */
    private java.util.List f10749L1;

    /* renamed from: M1, reason: collision with root package name */
    boolean f10750M1;

    /* renamed from: N1, reason: collision with root package name */
    boolean f10751N1;

    /* renamed from: O1, reason: collision with root package name */
    private androidx.recyclerview.widget.RecyclerView.l.a f10752O1;

    /* renamed from: P1, reason: collision with root package name */
    boolean f10753P1;

    /* renamed from: Q1, reason: collision with root package name */
    androidx.recyclerview.widget.l f10754Q1;

    /* renamed from: R1, reason: collision with root package name */
    private final int[] f10755R1;

    /* renamed from: S1, reason: collision with root package name */
    private W.C f10756S1;

    /* renamed from: T1, reason: collision with root package name */
    private final int[] f10757T1;

    /* renamed from: U1, reason: collision with root package name */
    private final int[] f10758U1;

    /* renamed from: V1, reason: collision with root package name */
    final int[] f10759V1;

    /* renamed from: W0, reason: collision with root package name */
    boolean f10760W0;

    /* renamed from: W1, reason: collision with root package name */
    final java.util.List f10761W1;

    /* renamed from: X0, reason: collision with root package name */
    boolean f10762X0;

    /* renamed from: X1, reason: collision with root package name */
    private java.lang.Runnable f10763X1;

    /* renamed from: Y0, reason: collision with root package name */
    boolean f10764Y0;

    /* renamed from: Y1, reason: collision with root package name */
    private final androidx.recyclerview.widget.q.b f10765Y1;

    /* renamed from: Z0, reason: collision with root package name */
    boolean f10766Z0;

    /* renamed from: a, reason: collision with root package name */
    private final androidx.recyclerview.widget.RecyclerView.w f10767a;

    /* renamed from: a1, reason: collision with root package name */
    private int f10768a1;

    /* renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.RecyclerView.u f10769b;

    /* renamed from: b1, reason: collision with root package name */
    boolean f10770b1;

    /* renamed from: c, reason: collision with root package name */
    private androidx.recyclerview.widget.RecyclerView.SavedState f10771c;

    /* renamed from: c1, reason: collision with root package name */
    boolean f10772c1;

    /* renamed from: d, reason: collision with root package name */
    androidx.recyclerview.widget.a f10773d;

    /* renamed from: d1, reason: collision with root package name */
    private boolean f10774d1;

    /* renamed from: e, reason: collision with root package name */
    androidx.recyclerview.widget.b f10775e;

    /* renamed from: e1, reason: collision with root package name */
    private int f10776e1;

    /* renamed from: f, reason: collision with root package name */
    final androidx.recyclerview.widget.q f10777f;

    /* renamed from: f1, reason: collision with root package name */
    boolean f10778f1;

    /* renamed from: g, reason: collision with root package name */
    boolean f10779g;

    /* renamed from: g1, reason: collision with root package name */
    private final android.view.accessibility.AccessibilityManager f10780g1;

    /* renamed from: h, reason: collision with root package name */
    final java.lang.Runnable f10781h;

    /* renamed from: h1, reason: collision with root package name */
    private java.util.List f10782h1;

    /* renamed from: i, reason: collision with root package name */
    final android.graphics.Rect f10783i;

    /* renamed from: i1, reason: collision with root package name */
    boolean f10784i1;

    /* renamed from: j, reason: collision with root package name */
    private final android.graphics.Rect f10785j;

    /* renamed from: j1, reason: collision with root package name */
    boolean f10786j1;

    /* renamed from: k, reason: collision with root package name */
    final android.graphics.RectF f10787k;

    /* renamed from: k1, reason: collision with root package name */
    private int f10788k1;

    /* renamed from: l, reason: collision with root package name */
    androidx.recyclerview.widget.RecyclerView.g f10789l;

    /* renamed from: l1, reason: collision with root package name */
    private int f10790l1;

    /* renamed from: m1, reason: collision with root package name */
    private androidx.recyclerview.widget.RecyclerView.k f10791m1;

    /* renamed from: n1, reason: collision with root package name */
    private android.widget.EdgeEffect f10792n1;

    /* renamed from: o1, reason: collision with root package name */
    private android.widget.EdgeEffect f10793o1;

    /* renamed from: p1, reason: collision with root package name */
    private android.widget.EdgeEffect f10794p1;

    /* renamed from: q1, reason: collision with root package name */
    private android.widget.EdgeEffect f10795q1;

    /* renamed from: r1, reason: collision with root package name */
    androidx.recyclerview.widget.RecyclerView.l f10796r1;

    /* renamed from: s1, reason: collision with root package name */
    private int f10797s1;

    /* renamed from: t1, reason: collision with root package name */
    private int f10798t1;

    /* renamed from: u1, reason: collision with root package name */
    private android.view.VelocityTracker f10799u1;

    /* renamed from: v, reason: collision with root package name */
    androidx.recyclerview.widget.RecyclerView.o f10800v;

    /* renamed from: v1, reason: collision with root package name */
    private int f10801v1;

    /* renamed from: w, reason: collision with root package name */
    final java.util.ArrayList f10802w;

    /* renamed from: w1, reason: collision with root package name */
    private int f10803w1;

    /* renamed from: x, reason: collision with root package name */
    private final java.util.ArrayList f10804x;

    /* renamed from: x1, reason: collision with root package name */
    private int f10805x1;

    /* renamed from: y, reason: collision with root package name */
    private androidx.recyclerview.widget.RecyclerView.r f10806y;

    /* renamed from: y1, reason: collision with root package name */
    private int f10807y1;

    /* renamed from: z1, reason: collision with root package name */
    private int f10808z1;

    class A implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private int f10809a;

        /* renamed from: b, reason: collision with root package name */
        private int f10810b;

        /* renamed from: c, reason: collision with root package name */
        android.widget.OverScroller f10811c;

        /* renamed from: d, reason: collision with root package name */
        android.view.animation.Interpolator f10812d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f10813e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f10814f;

        A() {
            android.view.animation.Interpolator interpolator = androidx.recyclerview.widget.RecyclerView.f10737h2;
            this.f10812d = interpolator;
            this.f10813e = false;
            this.f10814f = false;
            this.f10811c = new android.widget.OverScroller(androidx.recyclerview.widget.RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i9, int i10, int i11, int i12) {
            int i13;
            int abs = java.lang.Math.abs(i9);
            int abs2 = java.lang.Math.abs(i10);
            boolean z9 = abs > abs2;
            int sqrt = (int) java.lang.Math.sqrt((i11 * i11) + (i12 * i12));
            int sqrt2 = (int) java.lang.Math.sqrt((i9 * i9) + (i10 * i10));
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            int width = z9 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i14 = width / 2;
            float f9 = width;
            float f10 = i14;
            float b9 = f10 + (b(java.lang.Math.min(1.0f, (sqrt2 * 1.0f) / f9)) * f10);
            if (sqrt > 0) {
                i13 = java.lang.Math.round(java.lang.Math.abs(b9 / sqrt) * 1000.0f) * 4;
            } else {
                if (!z9) {
                    abs = abs2;
                }
                i13 = (int) (((abs / f9) + 1.0f) * 300.0f);
            }
            return java.lang.Math.min(i13, 2000);
        }

        private float b(float f9) {
            return (float) java.lang.Math.sin((f9 - 0.5f) * 0.47123894f);
        }

        private void d() {
            androidx.recyclerview.widget.RecyclerView.this.removeCallbacks(this);
            W.X.g0(androidx.recyclerview.widget.RecyclerView.this, this);
        }

        public void c(int i9, int i10) {
            androidx.recyclerview.widget.RecyclerView.this.setScrollState(2);
            this.f10810b = 0;
            this.f10809a = 0;
            android.view.animation.Interpolator interpolator = this.f10812d;
            android.view.animation.Interpolator interpolator2 = androidx.recyclerview.widget.RecyclerView.f10737h2;
            if (interpolator != interpolator2) {
                this.f10812d = interpolator2;
                this.f10811c = new android.widget.OverScroller(androidx.recyclerview.widget.RecyclerView.this.getContext(), interpolator2);
            }
            this.f10811c.fling(0, 0, i9, i10, Integer.MIN_VALUE, com.google.protobuf.Reader.READ_DONE, Integer.MIN_VALUE, com.google.protobuf.Reader.READ_DONE);
            e();
        }

        void e() {
            if (this.f10813e) {
                this.f10814f = true;
            } else {
                d();
            }
        }

        public void f(int i9, int i10, int i11, android.view.animation.Interpolator interpolator) {
            if (i11 == Integer.MIN_VALUE) {
                i11 = a(i9, i10, 0, 0);
            }
            int i12 = i11;
            if (interpolator == null) {
                interpolator = androidx.recyclerview.widget.RecyclerView.f10737h2;
            }
            if (this.f10812d != interpolator) {
                this.f10812d = interpolator;
                this.f10811c = new android.widget.OverScroller(androidx.recyclerview.widget.RecyclerView.this.getContext(), interpolator);
            }
            this.f10810b = 0;
            this.f10809a = 0;
            androidx.recyclerview.widget.RecyclerView.this.setScrollState(2);
            this.f10811c.startScroll(0, 0, i9, i10, i12);
            if (android.os.Build.VERSION.SDK_INT < 23) {
                this.f10811c.computeScrollOffset();
            }
            e();
        }

        public void g() {
            androidx.recyclerview.widget.RecyclerView.this.removeCallbacks(this);
            this.f10811c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i9;
            int i10;
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            if (recyclerView.f10800v == null) {
                g();
                return;
            }
            this.f10814f = false;
            this.f10813e = true;
            recyclerView.u();
            android.widget.OverScroller overScroller = this.f10811c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i11 = currX - this.f10809a;
                int i12 = currY - this.f10810b;
                this.f10809a = currX;
                this.f10810b = currY;
                androidx.recyclerview.widget.RecyclerView recyclerView2 = androidx.recyclerview.widget.RecyclerView.this;
                int[] iArr = recyclerView2.f10759V1;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.F(i11, i12, iArr, null, 1)) {
                    int[] iArr2 = androidx.recyclerview.widget.RecyclerView.this.f10759V1;
                    i11 -= iArr2[0];
                    i12 -= iArr2[1];
                }
                if (androidx.recyclerview.widget.RecyclerView.this.getOverScrollMode() != 2) {
                    androidx.recyclerview.widget.RecyclerView.this.t(i11, i12);
                }
                androidx.recyclerview.widget.RecyclerView recyclerView3 = androidx.recyclerview.widget.RecyclerView.this;
                if (recyclerView3.f10789l != null) {
                    int[] iArr3 = recyclerView3.f10759V1;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.f1(i11, i12, iArr3);
                    androidx.recyclerview.widget.RecyclerView recyclerView4 = androidx.recyclerview.widget.RecyclerView.this;
                    int[] iArr4 = recyclerView4.f10759V1;
                    int i13 = iArr4[0];
                    int i14 = iArr4[1];
                    i11 -= i13;
                    i12 -= i14;
                    androidx.recyclerview.widget.RecyclerView.x xVar = recyclerView4.f10800v.f10860g;
                    if (xVar != null && !xVar.g() && xVar.h()) {
                        int b9 = androidx.recyclerview.widget.RecyclerView.this.f10747J1.b();
                        if (b9 == 0) {
                            xVar.r();
                        } else if (xVar.f() >= b9) {
                            xVar.p(b9 - 1);
                            xVar.j(i13, i14);
                        } else {
                            xVar.j(i13, i14);
                        }
                    }
                    i10 = i14;
                    i9 = i13;
                } else {
                    i9 = 0;
                    i10 = 0;
                }
                int i15 = i11;
                int i16 = i12;
                if (!androidx.recyclerview.widget.RecyclerView.this.f10802w.isEmpty()) {
                    androidx.recyclerview.widget.RecyclerView.this.invalidate();
                }
                androidx.recyclerview.widget.RecyclerView recyclerView5 = androidx.recyclerview.widget.RecyclerView.this;
                int[] iArr5 = recyclerView5.f10759V1;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.G(i9, i10, i15, i16, null, 1, iArr5);
                androidx.recyclerview.widget.RecyclerView recyclerView6 = androidx.recyclerview.widget.RecyclerView.this;
                int[] iArr6 = recyclerView6.f10759V1;
                int i17 = i15 - iArr6[0];
                int i18 = i16 - iArr6[1];
                if (i9 != 0 || i10 != 0) {
                    recyclerView6.I(i9, i10);
                }
                if (!androidx.recyclerview.widget.RecyclerView.this.awakenScrollBars()) {
                    androidx.recyclerview.widget.RecyclerView.this.invalidate();
                }
                boolean z9 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i17 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i18 != 0));
                androidx.recyclerview.widget.RecyclerView.x xVar2 = androidx.recyclerview.widget.RecyclerView.this.f10800v.f10860g;
                if ((xVar2 == null || !xVar2.g()) && z9) {
                    if (androidx.recyclerview.widget.RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i19 = i17 < 0 ? -currVelocity : i17 > 0 ? currVelocity : 0;
                        if (i18 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i18 <= 0) {
                            currVelocity = 0;
                        }
                        androidx.recyclerview.widget.RecyclerView.this.a(i19, currVelocity);
                    }
                    if (androidx.recyclerview.widget.RecyclerView.f10733d2) {
                        androidx.recyclerview.widget.RecyclerView.this.f10746I1.b();
                    }
                } else {
                    e();
                    androidx.recyclerview.widget.RecyclerView recyclerView7 = androidx.recyclerview.widget.RecyclerView.this;
                    androidx.recyclerview.widget.e eVar = recyclerView7.f10745H1;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i9, i10);
                    }
                }
            }
            androidx.recyclerview.widget.RecyclerView.x xVar3 = androidx.recyclerview.widget.RecyclerView.this.f10800v.f10860g;
            if (xVar3 != null && xVar3.g()) {
                xVar3.j(0, 0);
            }
            this.f10813e = false;
            if (this.f10814f) {
                d();
            } else {
                androidx.recyclerview.widget.RecyclerView.this.setScrollState(0);
                androidx.recyclerview.widget.RecyclerView.this.s1(1);
            }
        }
    }

    public static abstract class B {

        /* renamed from: s, reason: collision with root package name */
        private static final java.util.List f10816s = java.util.Collections.EMPTY_LIST;

        /* renamed from: a, reason: collision with root package name */
        public final android.view.View f10817a;

        /* renamed from: b, reason: collision with root package name */
        java.lang.ref.WeakReference f10818b;

        /* renamed from: j, reason: collision with root package name */
        int f10826j;

        /* renamed from: r, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView f10834r;

        /* renamed from: c, reason: collision with root package name */
        int f10819c = -1;

        /* renamed from: d, reason: collision with root package name */
        int f10820d = -1;

        /* renamed from: e, reason: collision with root package name */
        long f10821e = -1;

        /* renamed from: f, reason: collision with root package name */
        int f10822f = -1;

        /* renamed from: g, reason: collision with root package name */
        int f10823g = -1;

        /* renamed from: h, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView.B f10824h = null;

        /* renamed from: i, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView.B f10825i = null;

        /* renamed from: k, reason: collision with root package name */
        java.util.List f10827k = null;

        /* renamed from: l, reason: collision with root package name */
        java.util.List f10828l = null;

        /* renamed from: m, reason: collision with root package name */
        private int f10829m = 0;

        /* renamed from: n, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView.u f10830n = null;

        /* renamed from: o, reason: collision with root package name */
        boolean f10831o = false;

        /* renamed from: p, reason: collision with root package name */
        private int f10832p = 0;

        /* renamed from: q, reason: collision with root package name */
        int f10833q = -1;

        public B(android.view.View view) {
            if (view == null) {
                throw new java.lang.IllegalArgumentException("itemView may not be null");
            }
            this.f10817a = view;
        }

        private void g() {
            if (this.f10827k == null) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                this.f10827k = arrayList;
                this.f10828l = j$.util.DesugarCollections.unmodifiableList(arrayList);
            }
        }

        void A(int i9, boolean z9) {
            if (this.f10820d == -1) {
                this.f10820d = this.f10819c;
            }
            if (this.f10823g == -1) {
                this.f10823g = this.f10819c;
            }
            if (z9) {
                this.f10823g += i9;
            }
            this.f10819c += i9;
            if (this.f10817a.getLayoutParams() != null) {
                ((androidx.recyclerview.widget.RecyclerView.p) this.f10817a.getLayoutParams()).f10880c = true;
            }
        }

        void B(androidx.recyclerview.widget.RecyclerView recyclerView) {
            int i9 = this.f10833q;
            if (i9 != -1) {
                this.f10832p = i9;
            } else {
                this.f10832p = W.X.A(this.f10817a);
            }
            recyclerView.i1(this, 4);
        }

        void C(androidx.recyclerview.widget.RecyclerView recyclerView) {
            recyclerView.i1(this, this.f10832p);
            this.f10832p = 0;
        }

        void D() {
            this.f10826j = 0;
            this.f10819c = -1;
            this.f10820d = -1;
            this.f10821e = -1L;
            this.f10823g = -1;
            this.f10829m = 0;
            this.f10824h = null;
            this.f10825i = null;
            d();
            this.f10832p = 0;
            this.f10833q = -1;
            androidx.recyclerview.widget.RecyclerView.r(this);
        }

        void E() {
            if (this.f10820d == -1) {
                this.f10820d = this.f10819c;
            }
        }

        void F(int i9, int i10) {
            this.f10826j = (i9 & i10) | (this.f10826j & (~i10));
        }

        public final void G(boolean z9) {
            int i9 = this.f10829m;
            int i10 = z9 ? i9 - 1 : i9 + 1;
            this.f10829m = i10;
            if (i10 < 0) {
                this.f10829m = 0;
                android.util.Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z9 && i10 == 1) {
                this.f10826j |= 16;
            } else if (z9 && i10 == 0) {
                this.f10826j &= -17;
            }
        }

        void H(androidx.recyclerview.widget.RecyclerView.u uVar, boolean z9) {
            this.f10830n = uVar;
            this.f10831o = z9;
        }

        boolean I() {
            return (this.f10826j & 16) != 0;
        }

        boolean J() {
            return (this.f10826j & 128) != 0;
        }

        void K() {
            this.f10830n.J(this);
        }

        boolean L() {
            return (this.f10826j & 32) != 0;
        }

        void a(java.lang.Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.f10826j) == 0) {
                g();
                this.f10827k.add(obj);
            }
        }

        void b(int i9) {
            this.f10826j = i9 | this.f10826j;
        }

        void c() {
            this.f10820d = -1;
            this.f10823g = -1;
        }

        void d() {
            java.util.List list = this.f10827k;
            if (list != null) {
                list.clear();
            }
            this.f10826j &= -1025;
        }

        void e() {
            this.f10826j &= -33;
        }

        void f() {
            this.f10826j &= -257;
        }

        boolean h() {
            return (this.f10826j & 16) == 0 && W.X.Q(this.f10817a);
        }

        void i(int i9, int i10, boolean z9) {
            b(8);
            A(i10, z9);
            this.f10819c = i9;
        }

        public final int j() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10834r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.b0(this);
        }

        public final long k() {
            return this.f10821e;
        }

        public final int l() {
            return this.f10822f;
        }

        public final int m() {
            int i9 = this.f10823g;
            return i9 == -1 ? this.f10819c : i9;
        }

        public final int n() {
            return this.f10820d;
        }

        java.util.List o() {
            if ((this.f10826j & 1024) != 0) {
                return f10816s;
            }
            java.util.List list = this.f10827k;
            return (list == null || list.size() == 0) ? f10816s : this.f10828l;
        }

        boolean p(int i9) {
            return (i9 & this.f10826j) != 0;
        }

        boolean q() {
            return (this.f10826j & 512) != 0 || t();
        }

        boolean r() {
            return (this.f10817a.getParent() == null || this.f10817a.getParent() == this.f10834r) ? false : true;
        }

        boolean s() {
            return (this.f10826j & 1) != 0;
        }

        boolean t() {
            return (this.f10826j & 4) != 0;
        }

        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + java.lang.Integer.toHexString(hashCode()) + " position=" + this.f10819c + " id=" + this.f10821e + ", oldPos=" + this.f10820d + ", pLpos:" + this.f10823g);
            if (w()) {
                sb.append(" scrap ");
                sb.append(this.f10831o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (t()) {
                sb.append(" invalid");
            }
            if (!s()) {
                sb.append(" unbound");
            }
            if (z()) {
                sb.append(" update");
            }
            if (v()) {
                sb.append(" removed");
            }
            if (J()) {
                sb.append(" ignored");
            }
            if (x()) {
                sb.append(" tmpDetached");
            }
            if (!u()) {
                sb.append(" not recyclable(" + this.f10829m + ")");
            }
            if (q()) {
                sb.append(" undefined adapter position");
            }
            if (this.f10817a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final boolean u() {
            return (this.f10826j & 16) == 0 && !W.X.Q(this.f10817a);
        }

        boolean v() {
            return (this.f10826j & 8) != 0;
        }

        boolean w() {
            return this.f10830n != null;
        }

        boolean x() {
            return (this.f10826j & 256) != 0;
        }

        boolean y() {
            return (this.f10826j & 2) != 0;
        }

        boolean z() {
            return (this.f10826j & 2) != 0;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    class RunnableC0868a implements java.lang.Runnable {
        RunnableC0868a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            if (!recyclerView.f10766Z0 || recyclerView.isLayoutRequested()) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView2 = androidx.recyclerview.widget.RecyclerView.this;
            if (!recyclerView2.f10760W0) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f10772c1) {
                recyclerView2.f10770b1 = true;
            } else {
                recyclerView2.u();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    class RunnableC0869b implements java.lang.Runnable {
        RunnableC0869b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.recyclerview.widget.RecyclerView.l lVar = androidx.recyclerview.widget.RecyclerView.this.f10796r1;
            if (lVar != null) {
                lVar.u();
            }
            androidx.recyclerview.widget.RecyclerView.this.f10753P1 = false;
        }
    }

    static class c implements android.view.animation.Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f9) {
            float f10 = f9 - 1.0f;
            return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    }

    class d implements androidx.recyclerview.widget.q.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.q.b
        public void a(androidx.recyclerview.widget.RecyclerView.B b9) {
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            recyclerView.f10800v.q1(b9.f10817a, recyclerView.f10769b);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void b(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
            androidx.recyclerview.widget.RecyclerView.this.l(b9, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void c(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
            androidx.recyclerview.widget.RecyclerView.this.f10769b.J(b9);
            androidx.recyclerview.widget.RecyclerView.this.n(b9, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void d(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
            b9.G(false);
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            if (recyclerView.f10784i1) {
                if (recyclerView.f10796r1.b(b9, b9, bVar, bVar2)) {
                    androidx.recyclerview.widget.RecyclerView.this.L0();
                }
            } else if (recyclerView.f10796r1.d(b9, bVar, bVar2)) {
                androidx.recyclerview.widget.RecyclerView.this.L0();
            }
        }
    }

    class e implements androidx.recyclerview.widget.b.InterfaceC0179b {
        e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public android.view.View a(int i9) {
            return androidx.recyclerview.widget.RecyclerView.this.getChildAt(i9);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public void b(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (f02 != null) {
                f02.B(androidx.recyclerview.widget.RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public int c() {
            return androidx.recyclerview.widget.RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public void d() {
            int c9 = c();
            for (int i9 = 0; i9 < c9; i9++) {
                android.view.View a9 = a(i9);
                androidx.recyclerview.widget.RecyclerView.this.z(a9);
                a9.clearAnimation();
            }
            androidx.recyclerview.widget.RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public int e(android.view.View view) {
            return androidx.recyclerview.widget.RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public androidx.recyclerview.widget.RecyclerView.B f(android.view.View view) {
            return androidx.recyclerview.widget.RecyclerView.f0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public void g(int i9) {
            androidx.recyclerview.widget.RecyclerView.B f02;
            android.view.View a9 = a(i9);
            if (a9 != null && (f02 = androidx.recyclerview.widget.RecyclerView.f0(a9)) != null) {
                if (f02.x() && !f02.J()) {
                    throw new java.lang.IllegalArgumentException("called detach on an already detached child " + f02 + androidx.recyclerview.widget.RecyclerView.this.P());
                }
                f02.b(256);
            }
            androidx.recyclerview.widget.RecyclerView.this.detachViewFromParent(i9);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public void h(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (f02 != null) {
                f02.C(androidx.recyclerview.widget.RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public void i(android.view.View view, int i9) {
            androidx.recyclerview.widget.RecyclerView.this.addView(view, i9);
            androidx.recyclerview.widget.RecyclerView.this.y(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public void j(int i9) {
            android.view.View childAt = androidx.recyclerview.widget.RecyclerView.this.getChildAt(i9);
            if (childAt != null) {
                androidx.recyclerview.widget.RecyclerView.this.z(childAt);
                childAt.clearAnimation();
            }
            androidx.recyclerview.widget.RecyclerView.this.removeViewAt(i9);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0179b
        public void k(android.view.View view, int i9, android.view.ViewGroup.LayoutParams layoutParams) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (f02 != null) {
                if (!f02.x() && !f02.J()) {
                    throw new java.lang.IllegalArgumentException("Called attach on a child which is not detached: " + f02 + androidx.recyclerview.widget.RecyclerView.this.P());
                }
                f02.f();
            }
            androidx.recyclerview.widget.RecyclerView.this.attachViewToParent(view, i9, layoutParams);
        }
    }

    class f implements androidx.recyclerview.widget.a.InterfaceC0178a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public void a(int i9, int i10) {
            androidx.recyclerview.widget.RecyclerView.this.B0(i9, i10);
            androidx.recyclerview.widget.RecyclerView.this.f10750M1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public void b(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public void c(int i9, int i10, java.lang.Object obj) {
            androidx.recyclerview.widget.RecyclerView.this.v1(i9, i10, obj);
            androidx.recyclerview.widget.RecyclerView.this.f10751N1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public void d(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public androidx.recyclerview.widget.RecyclerView.B e(int i9) {
            androidx.recyclerview.widget.RecyclerView.B Z8 = androidx.recyclerview.widget.RecyclerView.this.Z(i9, true);
            if (Z8 == null || androidx.recyclerview.widget.RecyclerView.this.f10775e.n(Z8.f10817a)) {
                return null;
            }
            return Z8;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public void f(int i9, int i10) {
            androidx.recyclerview.widget.RecyclerView.this.C0(i9, i10, false);
            androidx.recyclerview.widget.RecyclerView.this.f10750M1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public void g(int i9, int i10) {
            androidx.recyclerview.widget.RecyclerView.this.A0(i9, i10);
            androidx.recyclerview.widget.RecyclerView.this.f10750M1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0178a
        public void h(int i9, int i10) {
            androidx.recyclerview.widget.RecyclerView.this.C0(i9, i10, true);
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            recyclerView.f10750M1 = true;
            recyclerView.f10747J1.f10915d += i10;
        }

        void i(androidx.recyclerview.widget.a.b bVar) {
            int i9 = bVar.f10993a;
            if (i9 == 1) {
                androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
                recyclerView.f10800v.V0(recyclerView, bVar.f10994b, bVar.f10996d);
                return;
            }
            if (i9 == 2) {
                androidx.recyclerview.widget.RecyclerView recyclerView2 = androidx.recyclerview.widget.RecyclerView.this;
                recyclerView2.f10800v.Y0(recyclerView2, bVar.f10994b, bVar.f10996d);
            } else if (i9 == 4) {
                androidx.recyclerview.widget.RecyclerView recyclerView3 = androidx.recyclerview.widget.RecyclerView.this;
                recyclerView3.f10800v.a1(recyclerView3, bVar.f10994b, bVar.f10996d, bVar.f10995c);
            } else {
                if (i9 != 8) {
                    return;
                }
                androidx.recyclerview.widget.RecyclerView recyclerView4 = androidx.recyclerview.widget.RecyclerView.this;
                recyclerView4.f10800v.X0(recyclerView4, bVar.f10994b, bVar.f10996d, 1);
            }
        }
    }

    public static abstract class g {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.recyclerview.widget.RecyclerView.h f10841a = new androidx.recyclerview.widget.RecyclerView.h();

        /* renamed from: b, reason: collision with root package name */
        private boolean f10842b = false;

        public final void a(androidx.recyclerview.widget.RecyclerView.B b9, int i9) {
            b9.f10819c = i9;
            if (g()) {
                b9.f10821e = d(i9);
            }
            b9.F(1, 519);
            R.u.a("RV OnBindView");
            k(b9, i9, b9.o());
            b9.d();
            android.view.ViewGroup.LayoutParams layoutParams = b9.f10817a.getLayoutParams();
            if (layoutParams instanceof androidx.recyclerview.widget.RecyclerView.p) {
                ((androidx.recyclerview.widget.RecyclerView.p) layoutParams).f10880c = true;
            }
            R.u.b();
        }

        public final androidx.recyclerview.widget.RecyclerView.B b(android.view.ViewGroup viewGroup, int i9) {
            try {
                R.u.a("RV CreateView");
                androidx.recyclerview.widget.RecyclerView.B l9 = l(viewGroup, i9);
                if (l9.f10817a.getParent() != null) {
                    throw new java.lang.IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                l9.f10822f = i9;
                return l9;
            } finally {
                R.u.b();
            }
        }

        public abstract int c();

        public long d(int i9) {
            return -1L;
        }

        public int e(int i9) {
            return 0;
        }

        public final boolean f() {
            return this.f10841a.a();
        }

        public final boolean g() {
            return this.f10842b;
        }

        public final void h() {
            this.f10841a.b();
        }

        public void i(androidx.recyclerview.widget.RecyclerView recyclerView) {
        }

        public abstract void j(androidx.recyclerview.widget.RecyclerView.B b9, int i9);

        public void k(androidx.recyclerview.widget.RecyclerView.B b9, int i9, java.util.List list) {
            j(b9, i9);
        }

        public abstract androidx.recyclerview.widget.RecyclerView.B l(android.view.ViewGroup viewGroup, int i9);

        public void m(androidx.recyclerview.widget.RecyclerView recyclerView) {
        }

        public boolean n(androidx.recyclerview.widget.RecyclerView.B b9) {
            return false;
        }

        public void o(androidx.recyclerview.widget.RecyclerView.B b9) {
        }

        public void p(androidx.recyclerview.widget.RecyclerView.B b9) {
        }

        public void q(androidx.recyclerview.widget.RecyclerView.B b9) {
        }

        public void r(androidx.recyclerview.widget.RecyclerView.i iVar) {
            this.f10841a.registerObserver(iVar);
        }

        public void s(boolean z9) {
            if (f()) {
                throw new java.lang.IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f10842b = z9;
        }

        public void t(androidx.recyclerview.widget.RecyclerView.i iVar) {
            this.f10841a.unregisterObserver(iVar);
        }
    }

    static class h extends android.database.Observable {
        h() {
        }

        public boolean a() {
            return !((android.database.Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((android.database.Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((androidx.recyclerview.widget.RecyclerView.i) ((android.database.Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public static abstract class i {
        public abstract void a();
    }

    public interface j {
    }

    public static class k {
        protected android.widget.EdgeEffect a(androidx.recyclerview.widget.RecyclerView recyclerView, int i9) {
            return new android.widget.EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class l {

        /* renamed from: a, reason: collision with root package name */
        private androidx.recyclerview.widget.RecyclerView.l.a f10843a = null;

        /* renamed from: b, reason: collision with root package name */
        private java.util.ArrayList f10844b = new java.util.ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private long f10845c = 120;

        /* renamed from: d, reason: collision with root package name */
        private long f10846d = 120;

        /* renamed from: e, reason: collision with root package name */
        private long f10847e = 250;

        /* renamed from: f, reason: collision with root package name */
        private long f10848f = 250;

        interface a {
            void a(androidx.recyclerview.widget.RecyclerView.B b9);
        }

        public static class b {

            /* renamed from: a, reason: collision with root package name */
            public int f10849a;

            /* renamed from: b, reason: collision with root package name */
            public int f10850b;

            /* renamed from: c, reason: collision with root package name */
            public int f10851c;

            /* renamed from: d, reason: collision with root package name */
            public int f10852d;

            public androidx.recyclerview.widget.RecyclerView.l.b a(androidx.recyclerview.widget.RecyclerView.B b9) {
                return b(b9, 0);
            }

            public androidx.recyclerview.widget.RecyclerView.l.b b(androidx.recyclerview.widget.RecyclerView.B b9, int i9) {
                android.view.View view = b9.f10817a;
                this.f10849a = view.getLeft();
                this.f10850b = view.getTop();
                this.f10851c = view.getRight();
                this.f10852d = view.getBottom();
                return this;
            }
        }

        static int e(androidx.recyclerview.widget.RecyclerView.B b9) {
            int i9 = b9.f10826j;
            int i10 = i9 & 14;
            if (b9.t()) {
                return 4;
            }
            if ((i9 & 4) == 0) {
                int n9 = b9.n();
                int j9 = b9.j();
                if (n9 != -1 && j9 != -1 && n9 != j9) {
                    return i10 | 2048;
                }
            }
            return i10;
        }

        public abstract boolean a(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2);

        public abstract boolean b(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.B b10, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2);

        public abstract boolean c(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2);

        public abstract boolean d(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2);

        public abstract boolean f(androidx.recyclerview.widget.RecyclerView.B b9);

        public boolean g(androidx.recyclerview.widget.RecyclerView.B b9, java.util.List list) {
            return f(b9);
        }

        public final void h(androidx.recyclerview.widget.RecyclerView.B b9) {
            r(b9);
            androidx.recyclerview.widget.RecyclerView.l.a aVar = this.f10843a;
            if (aVar != null) {
                aVar.a(b9);
            }
        }

        public final void i() {
            if (this.f10844b.size() <= 0) {
                this.f10844b.clear();
            } else {
                android.support.v4.media.session.b.a(this.f10844b.get(0));
                throw null;
            }
        }

        public abstract void j(androidx.recyclerview.widget.RecyclerView.B b9);

        public abstract void k();

        public long l() {
            return this.f10845c;
        }

        public long m() {
            return this.f10848f;
        }

        public long n() {
            return this.f10847e;
        }

        public long o() {
            return this.f10846d;
        }

        public abstract boolean p();

        public androidx.recyclerview.widget.RecyclerView.l.b q() {
            return new androidx.recyclerview.widget.RecyclerView.l.b();
        }

        public void r(androidx.recyclerview.widget.RecyclerView.B b9) {
        }

        public androidx.recyclerview.widget.RecyclerView.l.b s(androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.B b9) {
            return q().a(b9);
        }

        public androidx.recyclerview.widget.RecyclerView.l.b t(androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.B b9, int i9, java.util.List list) {
            return q().a(b9);
        }

        public abstract void u();

        void v(androidx.recyclerview.widget.RecyclerView.l.a aVar) {
            this.f10843a = aVar;
        }
    }

    private class m implements androidx.recyclerview.widget.RecyclerView.l.a {
        m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.a
        public void a(androidx.recyclerview.widget.RecyclerView.B b9) {
            b9.G(true);
            if (b9.f10824h != null && b9.f10825i == null) {
                b9.f10824h = null;
            }
            b9.f10825i = null;
            if (b9.I() || androidx.recyclerview.widget.RecyclerView.this.U0(b9.f10817a) || !b9.x()) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView.this.removeDetachedView(b9.f10817a, false);
        }
    }

    public static abstract class n {
        public void d(android.graphics.Rect rect, int i9, androidx.recyclerview.widget.RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(android.graphics.Rect rect, android.view.View view, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.y yVar) {
            d(rect, ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).a(), recyclerView);
        }

        public void f(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView) {
        }

        public void g(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.y yVar) {
            f(canvas, recyclerView);
        }

        public void h(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView) {
        }

        public void i(android.graphics.Canvas canvas, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.y yVar) {
            h(canvas, recyclerView);
        }
    }

    public static abstract class o {

        /* renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.b f10854a;

        /* renamed from: b, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView f10855b;

        /* renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.p.b f10856c;

        /* renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.p.b f10857d;

        /* renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.p f10858e;

        /* renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.p f10859f;

        /* renamed from: g, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView.x f10860g;

        /* renamed from: h, reason: collision with root package name */
        boolean f10861h;

        /* renamed from: i, reason: collision with root package name */
        boolean f10862i;

        /* renamed from: j, reason: collision with root package name */
        boolean f10863j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f10864k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f10865l;

        /* renamed from: m, reason: collision with root package name */
        int f10866m;

        /* renamed from: n, reason: collision with root package name */
        boolean f10867n;

        /* renamed from: o, reason: collision with root package name */
        private int f10868o;

        /* renamed from: p, reason: collision with root package name */
        private int f10869p;

        /* renamed from: q, reason: collision with root package name */
        private int f10870q;

        /* renamed from: r, reason: collision with root package name */
        private int f10871r;

        class a implements androidx.recyclerview.widget.p.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.p.b
            public android.view.View a(int i9) {
                return androidx.recyclerview.widget.RecyclerView.o.this.N(i9);
            }

            @Override // androidx.recyclerview.widget.p.b
            public int b(android.view.View view) {
                return androidx.recyclerview.widget.RecyclerView.o.this.V(view) - ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.p.b
            public int c() {
                return androidx.recyclerview.widget.RecyclerView.o.this.i0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int d() {
                return androidx.recyclerview.widget.RecyclerView.o.this.s0() - androidx.recyclerview.widget.RecyclerView.o.this.j0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int e(android.view.View view) {
                return androidx.recyclerview.widget.RecyclerView.o.this.Y(view) + ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).rightMargin;
            }
        }

        class b implements androidx.recyclerview.widget.p.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.p.b
            public android.view.View a(int i9) {
                return androidx.recyclerview.widget.RecyclerView.o.this.N(i9);
            }

            @Override // androidx.recyclerview.widget.p.b
            public int b(android.view.View view) {
                return androidx.recyclerview.widget.RecyclerView.o.this.Z(view) - ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.p.b
            public int c() {
                return androidx.recyclerview.widget.RecyclerView.o.this.k0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int d() {
                return androidx.recyclerview.widget.RecyclerView.o.this.b0() - androidx.recyclerview.widget.RecyclerView.o.this.h0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int e(android.view.View view) {
                return androidx.recyclerview.widget.RecyclerView.o.this.T(view) + ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
            void a(int i9, int i10);
        }

        public static class d {

            /* renamed from: a, reason: collision with root package name */
            public int f10874a;

            /* renamed from: b, reason: collision with root package name */
            public int f10875b;

            /* renamed from: c, reason: collision with root package name */
            public boolean f10876c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f10877d;
        }

        public o() {
            androidx.recyclerview.widget.RecyclerView.o.a aVar = new androidx.recyclerview.widget.RecyclerView.o.a();
            this.f10856c = aVar;
            androidx.recyclerview.widget.RecyclerView.o.b bVar = new androidx.recyclerview.widget.RecyclerView.o.b();
            this.f10857d = bVar;
            this.f10858e = new androidx.recyclerview.widget.p(aVar);
            this.f10859f = new androidx.recyclerview.widget.p(bVar);
            this.f10861h = false;
            this.f10862i = false;
            this.f10863j = false;
            this.f10864k = true;
            this.f10865l = true;
        }

        private static boolean A0(int i9, int i10, int i11) {
            int mode = android.view.View.MeasureSpec.getMode(i10);
            int size = android.view.View.MeasureSpec.getSize(i10);
            if (i11 > 0 && i9 != i11) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i9;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i9;
            }
            return true;
        }

        private void D(int i9, android.view.View view) {
            this.f10854a.d(i9);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        
            if (r5 == 1073741824) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int P(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1e
                if (r7 < 0) goto L13
            L10:
                r5 = 1073741824(0x40000000, float:2.0)
                goto L31
            L13:
                if (r7 != r1) goto L1b
                if (r5 == r2) goto L23
                if (r5 == 0) goto L1b
                if (r5 == r3) goto L23
            L1b:
                r5 = 0
                r7 = 0
                goto L31
            L1e:
                if (r7 < 0) goto L21
                goto L10
            L21:
                if (r7 != r1) goto L25
            L23:
                r7 = r4
                goto L31
            L25:
                if (r7 != r0) goto L1b
                if (r5 == r2) goto L2e
                if (r5 != r3) goto L2c
                goto L2e
            L2c:
                r5 = 0
                goto L23
            L2e:
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L23
            L31:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.o.P(int, int, int, int, boolean):int");
        }

        private int[] Q(android.view.View view, android.graphics.Rect rect) {
            int i02 = i0();
            int k02 = k0();
            int s02 = s0() - j0();
            int b02 = b0() - h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i9 = left - i02;
            int min = java.lang.Math.min(0, i9);
            int i10 = top - k02;
            int min2 = java.lang.Math.min(0, i10);
            int i11 = width - s02;
            int max = java.lang.Math.max(0, i11);
            int max2 = java.lang.Math.max(0, height - b02);
            if (d0() != 1) {
                if (min == 0) {
                    min = java.lang.Math.min(i9, max);
                }
                max = min;
            } else if (max == 0) {
                max = java.lang.Math.max(min, i11);
            }
            if (min2 == 0) {
                min2 = java.lang.Math.min(i10, max2);
            }
            return new int[]{max, min2};
        }

        private void k(android.view.View view, int i9, boolean z9) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (z9 || f02.v()) {
                this.f10855b.f10777f.b(f02);
            } else {
                this.f10855b.f10777f.p(f02);
            }
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            if (f02.L() || f02.w()) {
                if (f02.w()) {
                    f02.K();
                } else {
                    f02.e();
                }
                this.f10854a.c(view, i9, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f10855b) {
                int m9 = this.f10854a.m(view);
                if (i9 == -1) {
                    i9 = this.f10854a.g();
                }
                if (m9 == -1) {
                    throw new java.lang.IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f10855b.indexOfChild(view) + this.f10855b.P());
                }
                if (m9 != i9) {
                    this.f10855b.f10800v.F0(m9, i9);
                }
            } else {
                this.f10854a.a(view, i9, false);
                pVar.f10880c = true;
                androidx.recyclerview.widget.RecyclerView.x xVar = this.f10860g;
                if (xVar != null && xVar.h()) {
                    this.f10860g.k(view);
                }
            }
            if (pVar.f10881d) {
                f02.f10817a.invalidate();
                pVar.f10881d = false;
            }
        }

        public static androidx.recyclerview.widget.RecyclerView.o.d m0(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
            androidx.recyclerview.widget.RecyclerView.o.d dVar = new androidx.recyclerview.widget.RecyclerView.o.d();
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B0.c.f102f, i9, i10);
            dVar.f10874a = obtainStyledAttributes.getInt(B0.c.f103g, 1);
            dVar.f10875b = obtainStyledAttributes.getInt(B0.c.f113q, 1);
            dVar.f10876c = obtainStyledAttributes.getBoolean(B0.c.f112p, false);
            dVar.f10877d = obtainStyledAttributes.getBoolean(B0.c.f114r, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static int s(int i9, int i10, int i11) {
            int mode = android.view.View.MeasureSpec.getMode(i9);
            int size = android.view.View.MeasureSpec.getSize(i9);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? java.lang.Math.max(i10, i11) : size : java.lang.Math.min(size, java.lang.Math.max(i10, i11));
        }

        private boolean x0(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10) {
            android.view.View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int i02 = i0();
            int k02 = k0();
            int s02 = s0() - j0();
            int b02 = b0() - h0();
            android.graphics.Rect rect = this.f10855b.f10783i;
            U(focusedChild, rect);
            return rect.left - i9 < s02 && rect.right - i9 > i02 && rect.top - i10 < b02 && rect.bottom - i10 > k02;
        }

        private void z1(androidx.recyclerview.widget.RecyclerView.u uVar, int i9, android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (f02.J()) {
                return;
            }
            if (f02.t() && !f02.v() && !this.f10855b.f10789l.g()) {
                u1(i9);
                uVar.C(f02);
            } else {
                C(i9);
                uVar.D(view);
                this.f10855b.f10777f.k(f02);
            }
        }

        public abstract int A(androidx.recyclerview.widget.RecyclerView.y yVar);

        public abstract int A1(int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar);

        public void B(androidx.recyclerview.widget.RecyclerView.u uVar) {
            for (int O9 = O() - 1; O9 >= 0; O9--) {
                z1(uVar, O9, N(O9));
            }
        }

        public boolean B0() {
            androidx.recyclerview.widget.RecyclerView.x xVar = this.f10860g;
            return xVar != null && xVar.h();
        }

        public abstract void B1(int i9);

        public void C(int i9) {
            D(i9, N(i9));
        }

        public boolean C0(android.view.View view, boolean z9, boolean z10) {
            boolean z11 = this.f10858e.b(view, 24579) && this.f10859f.b(view, 24579);
            return z9 ? z11 : !z11;
        }

        public abstract int C1(int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar);

        public void D0(android.view.View view, int i9, int i10, int i11, int i12) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            android.graphics.Rect rect = pVar.f10879b;
            view.layout(i9 + rect.left + ((android.view.ViewGroup.MarginLayoutParams) pVar).leftMargin, i10 + rect.top + ((android.view.ViewGroup.MarginLayoutParams) pVar).topMargin, (i11 - rect.right) - ((android.view.ViewGroup.MarginLayoutParams) pVar).rightMargin, (i12 - rect.bottom) - ((android.view.ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        void D1(androidx.recyclerview.widget.RecyclerView recyclerView) {
            E1(android.view.View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        void E(androidx.recyclerview.widget.RecyclerView recyclerView) {
            this.f10862i = true;
            K0(recyclerView);
        }

        public void E0(android.view.View view, int i9, int i10) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            android.graphics.Rect j02 = this.f10855b.j0(view);
            int i11 = i9 + j02.left + j02.right;
            int i12 = i10 + j02.top + j02.bottom;
            int P8 = P(s0(), t0(), i0() + j0() + ((android.view.ViewGroup.MarginLayoutParams) pVar).leftMargin + ((android.view.ViewGroup.MarginLayoutParams) pVar).rightMargin + i11, ((android.view.ViewGroup.MarginLayoutParams) pVar).width, p());
            int P9 = P(b0(), c0(), k0() + h0() + ((android.view.ViewGroup.MarginLayoutParams) pVar).topMargin + ((android.view.ViewGroup.MarginLayoutParams) pVar).bottomMargin + i12, ((android.view.ViewGroup.MarginLayoutParams) pVar).height, q());
            if (J1(view, P8, P9, pVar)) {
                view.measure(P8, P9);
            }
        }

        void E1(int i9, int i10) {
            this.f10870q = android.view.View.MeasureSpec.getSize(i9);
            int mode = android.view.View.MeasureSpec.getMode(i9);
            this.f10868o = mode;
            if (mode == 0 && !androidx.recyclerview.widget.RecyclerView.f10731b2) {
                this.f10870q = 0;
            }
            this.f10871r = android.view.View.MeasureSpec.getSize(i10);
            int mode2 = android.view.View.MeasureSpec.getMode(i10);
            this.f10869p = mode2;
            if (mode2 != 0 || androidx.recyclerview.widget.RecyclerView.f10731b2) {
                return;
            }
            this.f10871r = 0;
        }

        void F(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.u uVar) {
            this.f10862i = false;
            M0(recyclerView, uVar);
        }

        public void F0(int i9, int i10) {
            android.view.View N9 = N(i9);
            if (N9 != null) {
                C(i9);
                m(N9, i10);
            } else {
                throw new java.lang.IllegalArgumentException("Cannot move a child from non-existing index:" + i9 + this.f10855b.toString());
            }
        }

        public void F1(int i9, int i10) {
            this.f10855b.setMeasuredDimension(i9, i10);
        }

        public android.view.View G(android.view.View view) {
            android.view.View R8;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView == null || (R8 = recyclerView.R(view)) == null || this.f10854a.n(R8)) {
                return null;
            }
            return R8;
        }

        public void G0(int i9) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                recyclerView.y0(i9);
            }
        }

        public void G1(android.graphics.Rect rect, int i9, int i10) {
            F1(s(i9, rect.width() + i0() + j0(), g0()), s(i10, rect.height() + k0() + h0(), f0()));
        }

        public android.view.View H(int i9) {
            int O9 = O();
            for (int i10 = 0; i10 < O9; i10++) {
                android.view.View N9 = N(i10);
                androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(N9);
                if (f02 != null && f02.m() == i9 && !f02.J() && (this.f10855b.f10747J1.e() || !f02.v())) {
                    return N9;
                }
            }
            return null;
        }

        public void H0(int i9) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                recyclerView.z0(i9);
            }
        }

        void H1(int i9, int i10) {
            int O9 = O();
            if (O9 == 0) {
                this.f10855b.w(i9, i10);
                return;
            }
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE;
            int i13 = com.google.protobuf.Reader.READ_DONE;
            int i14 = com.google.protobuf.Reader.READ_DONE;
            for (int i15 = 0; i15 < O9; i15++) {
                android.view.View N9 = N(i15);
                android.graphics.Rect rect = this.f10855b.f10783i;
                U(N9, rect);
                int i16 = rect.left;
                if (i16 < i13) {
                    i13 = i16;
                }
                int i17 = rect.right;
                if (i17 > i11) {
                    i11 = i17;
                }
                int i18 = rect.top;
                if (i18 < i14) {
                    i14 = i18;
                }
                int i19 = rect.bottom;
                if (i19 > i12) {
                    i12 = i19;
                }
            }
            this.f10855b.f10783i.set(i13, i14, i11, i12);
            G1(this.f10855b.f10783i, i9, i10);
        }

        public abstract androidx.recyclerview.widget.RecyclerView.p I();

        public void I0(androidx.recyclerview.widget.RecyclerView.g gVar, androidx.recyclerview.widget.RecyclerView.g gVar2) {
        }

        void I1(androidx.recyclerview.widget.RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f10855b = null;
                this.f10854a = null;
                this.f10870q = 0;
                this.f10871r = 0;
            } else {
                this.f10855b = recyclerView;
                this.f10854a = recyclerView.f10775e;
                this.f10870q = recyclerView.getWidth();
                this.f10871r = recyclerView.getHeight();
            }
            this.f10868o = 1073741824;
            this.f10869p = 1073741824;
        }

        public androidx.recyclerview.widget.RecyclerView.p J(android.content.Context context, android.util.AttributeSet attributeSet) {
            return new androidx.recyclerview.widget.RecyclerView.p(context, attributeSet);
        }

        public boolean J0(androidx.recyclerview.widget.RecyclerView recyclerView, java.util.ArrayList arrayList, int i9, int i10) {
            return false;
        }

        boolean J1(android.view.View view, int i9, int i10, androidx.recyclerview.widget.RecyclerView.p pVar) {
            return (!view.isLayoutRequested() && this.f10864k && A0(view.getWidth(), i9, ((android.view.ViewGroup.MarginLayoutParams) pVar).width) && A0(view.getHeight(), i10, ((android.view.ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public androidx.recyclerview.widget.RecyclerView.p K(android.view.ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof androidx.recyclerview.widget.RecyclerView.p ? new androidx.recyclerview.widget.RecyclerView.p((androidx.recyclerview.widget.RecyclerView.p) layoutParams) : layoutParams instanceof android.view.ViewGroup.MarginLayoutParams ? new androidx.recyclerview.widget.RecyclerView.p((android.view.ViewGroup.MarginLayoutParams) layoutParams) : new androidx.recyclerview.widget.RecyclerView.p(layoutParams);
        }

        public void K0(androidx.recyclerview.widget.RecyclerView recyclerView) {
        }

        boolean K1() {
            return false;
        }

        public int L() {
            return -1;
        }

        public void L0(androidx.recyclerview.widget.RecyclerView recyclerView) {
        }

        boolean L1(android.view.View view, int i9, int i10, androidx.recyclerview.widget.RecyclerView.p pVar) {
            return (this.f10864k && A0(view.getMeasuredWidth(), i9, ((android.view.ViewGroup.MarginLayoutParams) pVar).width) && A0(view.getMeasuredHeight(), i10, ((android.view.ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int M(android.view.View view) {
            return ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10879b.bottom;
        }

        public void M0(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.u uVar) {
            L0(recyclerView);
        }

        public abstract void M1(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.y yVar, int i9);

        public android.view.View N(int i9) {
            androidx.recyclerview.widget.b bVar = this.f10854a;
            if (bVar != null) {
                return bVar.f(i9);
            }
            return null;
        }

        public abstract android.view.View N0(android.view.View view, int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar);

        public void N1(androidx.recyclerview.widget.RecyclerView.x xVar) {
            androidx.recyclerview.widget.RecyclerView.x xVar2 = this.f10860g;
            if (xVar2 != null && xVar != xVar2 && xVar2.h()) {
                this.f10860g.r();
            }
            this.f10860g = xVar;
            xVar.q(this.f10855b, this);
        }

        public int O() {
            androidx.recyclerview.widget.b bVar = this.f10854a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public void O0(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            P0(recyclerView.f10769b, recyclerView.f10747J1, accessibilityEvent);
        }

        void O1() {
            androidx.recyclerview.widget.RecyclerView.x xVar = this.f10860g;
            if (xVar != null) {
                xVar.r();
            }
        }

        public void P0(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z9 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f10855b.canScrollVertically(-1) && !this.f10855b.canScrollHorizontally(-1) && !this.f10855b.canScrollHorizontally(1)) {
                z9 = false;
            }
            accessibilityEvent.setScrollable(z9);
            androidx.recyclerview.widget.RecyclerView.g gVar = this.f10855b.f10789l;
            if (gVar != null) {
                accessibilityEvent.setItemCount(gVar.c());
            }
        }

        public boolean P1() {
            return false;
        }

        void Q0(X.I i9) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            R0(recyclerView.f10769b, recyclerView.f10747J1, i9);
        }

        public boolean R() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            return recyclerView != null && recyclerView.f10779g;
        }

        public void R0(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, X.I i9) {
            if (this.f10855b.canScrollVertically(-1) || this.f10855b.canScrollHorizontally(-1)) {
                i9.a(8192);
                i9.C0(true);
            }
            if (this.f10855b.canScrollVertically(1) || this.f10855b.canScrollHorizontally(1)) {
                i9.a(4096);
                i9.C0(true);
            }
            i9.m0(X.I.e.a(o0(uVar, yVar), S(uVar, yVar), z0(uVar, yVar), p0(uVar, yVar)));
        }

        public int S(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView == null || recyclerView.f10789l == null || !p()) {
                return 1;
            }
            return this.f10855b.f10789l.c();
        }

        void S0(android.view.View view, X.I i9) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (f02 == null || f02.v() || this.f10854a.n(f02.f10817a)) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            T0(recyclerView.f10769b, recyclerView.f10747J1, view, i9);
        }

        public int T(android.view.View view) {
            return view.getBottom() + M(view);
        }

        public void T0(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, android.view.View view, X.I i9) {
            i9.n0(X.I.f.a(q() ? l0(view) : 0, 1, p() ? l0(view) : 0, 1, false, false));
        }

        public void U(android.view.View view, android.graphics.Rect rect) {
            androidx.recyclerview.widget.RecyclerView.g0(view, rect);
        }

        public android.view.View U0(android.view.View view, int i9) {
            return null;
        }

        public int V(android.view.View view) {
            return view.getLeft() - e0(view);
        }

        public void V0(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10) {
        }

        public int W(android.view.View view) {
            android.graphics.Rect rect = ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10879b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void W0(androidx.recyclerview.widget.RecyclerView recyclerView) {
        }

        public int X(android.view.View view) {
            android.graphics.Rect rect = ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10879b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void X0(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10, int i11) {
        }

        public int Y(android.view.View view) {
            return view.getRight() + n0(view);
        }

        public void Y0(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10) {
        }

        public int Z(android.view.View view) {
            return view.getTop() - q0(view);
        }

        public void Z0(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10) {
        }

        public android.view.View a0() {
            android.view.View focusedChild;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f10854a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void a1(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10, java.lang.Object obj) {
            Z0(recyclerView, i9, i10);
        }

        public int b0() {
            return this.f10871r;
        }

        public abstract void b1(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar);

        public int c0() {
            return this.f10869p;
        }

        public void c1(androidx.recyclerview.widget.RecyclerView.y yVar) {
        }

        public int d0() {
            return W.X.C(this.f10855b);
        }

        public void d1(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, int i9, int i10) {
            this.f10855b.w(i9, i10);
        }

        public int e() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            androidx.recyclerview.widget.RecyclerView.g adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.c();
            }
            return 0;
        }

        public int e0(android.view.View view) {
            return ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10879b.left;
        }

        public boolean e1(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view, android.view.View view2) {
            return B0() || recyclerView.t0();
        }

        public int f0() {
            return W.X.D(this.f10855b);
        }

        public boolean f1(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.y yVar, android.view.View view, android.view.View view2) {
            return e1(recyclerView, view, view2);
        }

        public void g(android.view.View view) {
            h(view, -1);
        }

        public int g0() {
            return W.X.E(this.f10855b);
        }

        public void g1(android.os.Parcelable parcelable) {
        }

        public void h(android.view.View view, int i9) {
            k(view, i9, true);
        }

        public int h0() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public android.os.Parcelable h1() {
            return null;
        }

        public void i(android.view.View view) {
            j(view, -1);
        }

        public int i0() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void i1(int i9) {
        }

        public void j(android.view.View view, int i9) {
            k(view, i9, false);
        }

        public int j0() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void j1(androidx.recyclerview.widget.RecyclerView.x xVar) {
            if (this.f10860g == xVar) {
                this.f10860g = null;
            }
        }

        public int k0() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean k1(int i9, android.os.Bundle bundle) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            return l1(recyclerView.f10769b, recyclerView.f10747J1, i9, bundle);
        }

        public void l(java.lang.String str) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int l0(android.view.View view) {
            return ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).a();
        }

        public boolean l1(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, int i9, android.os.Bundle bundle) {
            int b02;
            int s02;
            int i10;
            int i11;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView == null) {
                return false;
            }
            if (i9 == 4096) {
                b02 = recyclerView.canScrollVertically(1) ? (b0() - k0()) - h0() : 0;
                if (this.f10855b.canScrollHorizontally(1)) {
                    s02 = (s0() - i0()) - j0();
                    i10 = b02;
                    i11 = s02;
                }
                i10 = b02;
                i11 = 0;
            } else if (i9 != 8192) {
                i11 = 0;
                i10 = 0;
            } else {
                b02 = recyclerView.canScrollVertically(-1) ? -((b0() - k0()) - h0()) : 0;
                if (this.f10855b.canScrollHorizontally(-1)) {
                    s02 = -((s0() - i0()) - j0());
                    i10 = b02;
                    i11 = s02;
                }
                i10 = b02;
                i11 = 0;
            }
            if (i10 == 0 && i11 == 0) {
                return false;
            }
            this.f10855b.n1(i11, i10, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void m(android.view.View view, int i9) {
            n(view, i9, (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams());
        }

        boolean m1(android.view.View view, int i9, android.os.Bundle bundle) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            return n1(recyclerView.f10769b, recyclerView.f10747J1, view, i9, bundle);
        }

        public void n(android.view.View view, int i9, androidx.recyclerview.widget.RecyclerView.p pVar) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (f02.v()) {
                this.f10855b.f10777f.b(f02);
            } else {
                this.f10855b.f10777f.p(f02);
            }
            this.f10854a.c(view, i9, pVar, f02.v());
        }

        public int n0(android.view.View view) {
            return ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10879b.right;
        }

        public boolean n1(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, android.view.View view, int i9, android.os.Bundle bundle) {
            return false;
        }

        public void o(android.view.View view, android.graphics.Rect rect) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.j0(view));
            }
        }

        public int o0(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView == null || recyclerView.f10789l == null || !q()) {
                return 1;
            }
            return this.f10855b.f10789l.c();
        }

        public void o1(androidx.recyclerview.widget.RecyclerView.u uVar) {
            for (int O9 = O() - 1; O9 >= 0; O9--) {
                if (!androidx.recyclerview.widget.RecyclerView.f0(N(O9)).J()) {
                    r1(O9, uVar);
                }
            }
        }

        public abstract boolean p();

        public int p0(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
            return 0;
        }

        void p1(androidx.recyclerview.widget.RecyclerView.u uVar) {
            int j9 = uVar.j();
            for (int i9 = j9 - 1; i9 >= 0; i9--) {
                android.view.View n9 = uVar.n(i9);
                androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(n9);
                if (!f02.J()) {
                    f02.G(false);
                    if (f02.x()) {
                        this.f10855b.removeDetachedView(n9, false);
                    }
                    androidx.recyclerview.widget.RecyclerView.l lVar = this.f10855b.f10796r1;
                    if (lVar != null) {
                        lVar.j(f02);
                    }
                    f02.G(true);
                    uVar.y(n9);
                }
            }
            uVar.e();
            if (j9 > 0) {
                this.f10855b.invalidate();
            }
        }

        public abstract boolean q();

        public int q0(android.view.View view) {
            return ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10879b.top;
        }

        public void q1(android.view.View view, androidx.recyclerview.widget.RecyclerView.u uVar) {
            t1(view);
            uVar.B(view);
        }

        public boolean r(androidx.recyclerview.widget.RecyclerView.p pVar) {
            return pVar != null;
        }

        public void r0(android.view.View view, boolean z9, android.graphics.Rect rect) {
            android.graphics.Matrix matrix;
            if (z9) {
                android.graphics.Rect rect2 = ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10879b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f10855b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                android.graphics.RectF rectF = this.f10855b.f10787k;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) java.lang.Math.floor(rectF.left), (int) java.lang.Math.floor(rectF.top), (int) java.lang.Math.ceil(rectF.right), (int) java.lang.Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void r1(int i9, androidx.recyclerview.widget.RecyclerView.u uVar) {
            android.view.View N9 = N(i9);
            u1(i9);
            uVar.B(N9);
        }

        public int s0() {
            return this.f10870q;
        }

        public boolean s1(java.lang.Runnable runnable) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void t(int i9, int i10, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.o.c cVar) {
        }

        public int t0() {
            return this.f10868o;
        }

        public void t1(android.view.View view) {
            this.f10854a.p(view);
        }

        public void u(int i9, androidx.recyclerview.widget.RecyclerView.o.c cVar) {
        }

        boolean u0() {
            int O9 = O();
            for (int i9 = 0; i9 < O9; i9++) {
                android.view.ViewGroup.LayoutParams layoutParams = N(i9).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void u1(int i9) {
            if (N(i9) != null) {
                this.f10854a.q(i9);
            }
        }

        public abstract int v(androidx.recyclerview.widget.RecyclerView.y yVar);

        public boolean v0() {
            return this.f10862i;
        }

        public boolean v1(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view, android.graphics.Rect rect, boolean z9) {
            return w1(recyclerView, view, rect, z9, false);
        }

        public abstract int w(androidx.recyclerview.widget.RecyclerView.y yVar);

        public abstract boolean w0();

        public boolean w1(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view, android.graphics.Rect rect, boolean z9, boolean z10) {
            int[] Q8 = Q(view, rect);
            int i9 = Q8[0];
            int i10 = Q8[1];
            if ((z10 && !x0(recyclerView, i9, i10)) || (i9 == 0 && i10 == 0)) {
                return false;
            }
            if (z9) {
                recyclerView.scrollBy(i9, i10);
            } else {
                recyclerView.k1(i9, i10);
            }
            return true;
        }

        public abstract int x(androidx.recyclerview.widget.RecyclerView.y yVar);

        public void x1() {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10855b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int y(androidx.recyclerview.widget.RecyclerView.y yVar);

        public final boolean y0() {
            return this.f10865l;
        }

        public void y1() {
            this.f10861h = true;
        }

        public abstract int z(androidx.recyclerview.widget.RecyclerView.y yVar);

        public boolean z0(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
            return false;
        }
    }

    public static abstract class q {
        public abstract boolean a(int i9, int i10);
    }

    public interface r {
        void a(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.MotionEvent motionEvent);

        boolean b(androidx.recyclerview.widget.RecyclerView recyclerView, android.view.MotionEvent motionEvent);

        void c(boolean z9);
    }

    public static abstract class s {
        public void a(androidx.recyclerview.widget.RecyclerView recyclerView, int i9) {
        }

        public abstract void b(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10);
    }

    public static class t {

        /* renamed from: a, reason: collision with root package name */
        android.util.SparseArray f10882a = new android.util.SparseArray();

        /* renamed from: b, reason: collision with root package name */
        private int f10883b = 0;

        static class a {

            /* renamed from: a, reason: collision with root package name */
            final java.util.ArrayList f10884a = new java.util.ArrayList();

            /* renamed from: b, reason: collision with root package name */
            int f10885b = 5;

            /* renamed from: c, reason: collision with root package name */
            long f10886c = 0;

            /* renamed from: d, reason: collision with root package name */
            long f10887d = 0;

            a() {
            }
        }

        private androidx.recyclerview.widget.RecyclerView.t.a g(int i9) {
            androidx.recyclerview.widget.RecyclerView.t.a aVar = (androidx.recyclerview.widget.RecyclerView.t.a) this.f10882a.get(i9);
            if (aVar != null) {
                return aVar;
            }
            androidx.recyclerview.widget.RecyclerView.t.a aVar2 = new androidx.recyclerview.widget.RecyclerView.t.a();
            this.f10882a.put(i9, aVar2);
            return aVar2;
        }

        void a() {
            this.f10883b++;
        }

        public void b() {
            for (int i9 = 0; i9 < this.f10882a.size(); i9++) {
                ((androidx.recyclerview.widget.RecyclerView.t.a) this.f10882a.valueAt(i9)).f10884a.clear();
            }
        }

        void c() {
            this.f10883b--;
        }

        void d(int i9, long j9) {
            androidx.recyclerview.widget.RecyclerView.t.a g9 = g(i9);
            g9.f10887d = j(g9.f10887d, j9);
        }

        void e(int i9, long j9) {
            androidx.recyclerview.widget.RecyclerView.t.a g9 = g(i9);
            g9.f10886c = j(g9.f10886c, j9);
        }

        public androidx.recyclerview.widget.RecyclerView.B f(int i9) {
            androidx.recyclerview.widget.RecyclerView.t.a aVar = (androidx.recyclerview.widget.RecyclerView.t.a) this.f10882a.get(i9);
            if (aVar == null || aVar.f10884a.isEmpty()) {
                return null;
            }
            java.util.ArrayList arrayList = aVar.f10884a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((androidx.recyclerview.widget.RecyclerView.B) arrayList.get(size)).r()) {
                    return (androidx.recyclerview.widget.RecyclerView.B) arrayList.remove(size);
                }
            }
            return null;
        }

        void h(androidx.recyclerview.widget.RecyclerView.g gVar, androidx.recyclerview.widget.RecyclerView.g gVar2, boolean z9) {
            if (gVar != null) {
                c();
            }
            if (!z9 && this.f10883b == 0) {
                b();
            }
            if (gVar2 != null) {
                a();
            }
        }

        public void i(androidx.recyclerview.widget.RecyclerView.B b9) {
            int l9 = b9.l();
            java.util.ArrayList arrayList = g(l9).f10884a;
            if (((androidx.recyclerview.widget.RecyclerView.t.a) this.f10882a.get(l9)).f10885b <= arrayList.size()) {
                return;
            }
            b9.D();
            arrayList.add(b9);
        }

        long j(long j9, long j10) {
            return j9 == 0 ? j10 : ((j9 / 4) * 3) + (j10 / 4);
        }

        boolean k(int i9, long j9, long j10) {
            long j11 = g(i9).f10887d;
            return j11 == 0 || j9 + j11 < j10;
        }

        boolean l(int i9, long j9, long j10) {
            long j11 = g(i9).f10886c;
            return j11 == 0 || j9 + j11 < j10;
        }
    }

    public final class u {

        /* renamed from: a, reason: collision with root package name */
        final java.util.ArrayList f10888a;

        /* renamed from: b, reason: collision with root package name */
        java.util.ArrayList f10889b;

        /* renamed from: c, reason: collision with root package name */
        final java.util.ArrayList f10890c;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.List f10891d;

        /* renamed from: e, reason: collision with root package name */
        private int f10892e;

        /* renamed from: f, reason: collision with root package name */
        int f10893f;

        /* renamed from: g, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView.t f10894g;

        public u() {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            this.f10888a = arrayList;
            this.f10889b = null;
            this.f10890c = new java.util.ArrayList();
            this.f10891d = j$.util.DesugarCollections.unmodifiableList(arrayList);
            this.f10892e = 2;
            this.f10893f = 2;
        }

        private boolean H(androidx.recyclerview.widget.RecyclerView.B b9, int i9, int i10, long j9) {
            b9.f10834r = androidx.recyclerview.widget.RecyclerView.this;
            int l9 = b9.l();
            long nanoTime = androidx.recyclerview.widget.RecyclerView.this.getNanoTime();
            if (j9 != Long.MAX_VALUE && !this.f10894g.k(l9, nanoTime, j9)) {
                return false;
            }
            androidx.recyclerview.widget.RecyclerView.this.f10789l.a(b9, i9);
            this.f10894g.d(b9.l(), androidx.recyclerview.widget.RecyclerView.this.getNanoTime() - nanoTime);
            b(b9);
            if (!androidx.recyclerview.widget.RecyclerView.this.f10747J1.e()) {
                return true;
            }
            b9.f10823g = i10;
            return true;
        }

        private void b(androidx.recyclerview.widget.RecyclerView.B b9) {
            if (androidx.recyclerview.widget.RecyclerView.this.s0()) {
                android.view.View view = b9.f10817a;
                if (W.X.A(view) == 0) {
                    W.X.x0(view, 1);
                }
                androidx.recyclerview.widget.l lVar = androidx.recyclerview.widget.RecyclerView.this.f10754Q1;
                if (lVar == null) {
                    return;
                }
                W.C0660a n9 = lVar.n();
                if (n9 instanceof androidx.recyclerview.widget.l.a) {
                    ((androidx.recyclerview.widget.l.a) n9).o(view);
                }
                W.X.o0(view, n9);
            }
        }

        private void q(android.view.ViewGroup viewGroup, boolean z9) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                android.view.View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof android.view.ViewGroup) {
                    q((android.view.ViewGroup) childAt, true);
                }
            }
            if (z9) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(androidx.recyclerview.widget.RecyclerView.B b9) {
            android.view.View view = b9.f10817a;
            if (view instanceof android.view.ViewGroup) {
                q((android.view.ViewGroup) view, false);
            }
        }

        void A(int i9) {
            a((androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i9), true);
            this.f10890c.remove(i9);
        }

        public void B(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (f02.x()) {
                androidx.recyclerview.widget.RecyclerView.this.removeDetachedView(view, false);
            }
            if (f02.w()) {
                f02.K();
            } else if (f02.L()) {
                f02.e();
            }
            C(f02);
            if (androidx.recyclerview.widget.RecyclerView.this.f10796r1 == null || f02.u()) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView.this.f10796r1.j(f02);
        }

        void C(androidx.recyclerview.widget.RecyclerView.B b9) {
            boolean z9;
            boolean z10 = true;
            if (b9.w() || b9.f10817a.getParent() != null) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(b9.w());
                sb.append(" isAttached:");
                sb.append(b9.f10817a.getParent() != null);
                sb.append(androidx.recyclerview.widget.RecyclerView.this.P());
                throw new java.lang.IllegalArgumentException(sb.toString());
            }
            if (b9.x()) {
                throw new java.lang.IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + b9 + androidx.recyclerview.widget.RecyclerView.this.P());
            }
            if (b9.J()) {
                throw new java.lang.IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + androidx.recyclerview.widget.RecyclerView.this.P());
            }
            boolean h9 = b9.h();
            androidx.recyclerview.widget.RecyclerView.g gVar = androidx.recyclerview.widget.RecyclerView.this.f10789l;
            if ((gVar != null && h9 && gVar.n(b9)) || b9.u()) {
                if (this.f10893f <= 0 || b9.p(526)) {
                    z9 = false;
                } else {
                    int size = this.f10890c.size();
                    if (size >= this.f10893f && size > 0) {
                        A(0);
                        size--;
                    }
                    if (androidx.recyclerview.widget.RecyclerView.f10733d2 && size > 0 && !androidx.recyclerview.widget.RecyclerView.this.f10746I1.d(b9.f10819c)) {
                        int i9 = size - 1;
                        while (i9 >= 0) {
                            if (!androidx.recyclerview.widget.RecyclerView.this.f10746I1.d(((androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i9)).f10819c)) {
                                break;
                            } else {
                                i9--;
                            }
                        }
                        size = i9 + 1;
                    }
                    this.f10890c.add(size, b9);
                    z9 = true;
                }
                if (!z9) {
                    a(b9, true);
                    r1 = z9;
                    androidx.recyclerview.widget.RecyclerView.this.f10777f.q(b9);
                    if (r1 && !z10 && h9) {
                        b9.f10834r = null;
                        return;
                    }
                    return;
                }
                r1 = z9;
            }
            z10 = false;
            androidx.recyclerview.widget.RecyclerView.this.f10777f.q(b9);
            if (r1) {
            }
        }

        void D(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            if (!f02.p(12) && f02.y() && !androidx.recyclerview.widget.RecyclerView.this.p(f02)) {
                if (this.f10889b == null) {
                    this.f10889b = new java.util.ArrayList();
                }
                f02.H(this, true);
                this.f10889b.add(f02);
                return;
            }
            if (!f02.t() || f02.v() || androidx.recyclerview.widget.RecyclerView.this.f10789l.g()) {
                f02.H(this, false);
                this.f10888a.add(f02);
            } else {
                throw new java.lang.IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + androidx.recyclerview.widget.RecyclerView.this.P());
            }
        }

        void E(androidx.recyclerview.widget.RecyclerView.t tVar) {
            androidx.recyclerview.widget.RecyclerView.t tVar2 = this.f10894g;
            if (tVar2 != null) {
                tVar2.c();
            }
            this.f10894g = tVar;
            if (tVar == null || androidx.recyclerview.widget.RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f10894g.a();
        }

        void F(androidx.recyclerview.widget.RecyclerView.z zVar) {
        }

        public void G(int i9) {
            this.f10892e = i9;
            K();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01cb A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        androidx.recyclerview.widget.RecyclerView.B I(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 522
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.u.I(int, boolean, long):androidx.recyclerview.widget.RecyclerView$B");
        }

        void J(androidx.recyclerview.widget.RecyclerView.B b9) {
            if (b9.f10831o) {
                this.f10889b.remove(b9);
            } else {
                this.f10888a.remove(b9);
            }
            b9.f10830n = null;
            b9.f10831o = false;
            b9.e();
        }

        void K() {
            androidx.recyclerview.widget.RecyclerView.o oVar = androidx.recyclerview.widget.RecyclerView.this.f10800v;
            this.f10893f = this.f10892e + (oVar != null ? oVar.f10866m : 0);
            for (int size = this.f10890c.size() - 1; size >= 0 && this.f10890c.size() > this.f10893f; size--) {
                A(size);
            }
        }

        boolean L(androidx.recyclerview.widget.RecyclerView.B b9) {
            if (b9.v()) {
                return androidx.recyclerview.widget.RecyclerView.this.f10747J1.e();
            }
            int i9 = b9.f10819c;
            if (i9 >= 0 && i9 < androidx.recyclerview.widget.RecyclerView.this.f10789l.c()) {
                if (androidx.recyclerview.widget.RecyclerView.this.f10747J1.e() || androidx.recyclerview.widget.RecyclerView.this.f10789l.e(b9.f10819c) == b9.l()) {
                    return !androidx.recyclerview.widget.RecyclerView.this.f10789l.g() || b9.k() == androidx.recyclerview.widget.RecyclerView.this.f10789l.d(b9.f10819c);
                }
                return false;
            }
            throw new java.lang.IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + b9 + androidx.recyclerview.widget.RecyclerView.this.P());
        }

        void M(int i9, int i10) {
            int i11;
            int i12 = i10 + i9;
            for (int size = this.f10890c.size() - 1; size >= 0; size--) {
                androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(size);
                if (b9 != null && (i11 = b9.f10819c) >= i9 && i11 < i12) {
                    b9.b(2);
                    A(size);
                }
            }
        }

        void a(androidx.recyclerview.widget.RecyclerView.B b9, boolean z9) {
            androidx.recyclerview.widget.RecyclerView.r(b9);
            android.view.View view = b9.f10817a;
            androidx.recyclerview.widget.l lVar = androidx.recyclerview.widget.RecyclerView.this.f10754Q1;
            if (lVar != null) {
                W.C0660a n9 = lVar.n();
                W.X.o0(view, n9 instanceof androidx.recyclerview.widget.l.a ? ((androidx.recyclerview.widget.l.a) n9).n(view) : null);
            }
            if (z9) {
                g(b9);
            }
            b9.f10834r = null;
            i().i(b9);
        }

        public void c() {
            this.f10888a.clear();
            z();
        }

        void d() {
            int size = this.f10890c.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i9)).c();
            }
            int size2 = this.f10888a.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((androidx.recyclerview.widget.RecyclerView.B) this.f10888a.get(i10)).c();
            }
            java.util.ArrayList arrayList = this.f10889b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    ((androidx.recyclerview.widget.RecyclerView.B) this.f10889b.get(i11)).c();
                }
            }
        }

        void e() {
            this.f10888a.clear();
            java.util.ArrayList arrayList = this.f10889b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i9) {
            if (i9 >= 0 && i9 < androidx.recyclerview.widget.RecyclerView.this.f10747J1.b()) {
                return !androidx.recyclerview.widget.RecyclerView.this.f10747J1.e() ? i9 : androidx.recyclerview.widget.RecyclerView.this.f10773d.m(i9);
            }
            throw new java.lang.IndexOutOfBoundsException("invalid position " + i9 + ". State item count is " + androidx.recyclerview.widget.RecyclerView.this.f10747J1.b() + androidx.recyclerview.widget.RecyclerView.this.P());
        }

        void g(androidx.recyclerview.widget.RecyclerView.B b9) {
            androidx.recyclerview.widget.RecyclerView.this.getClass();
            androidx.recyclerview.widget.RecyclerView.g gVar = androidx.recyclerview.widget.RecyclerView.this.f10789l;
            if (gVar != null) {
                gVar.q(b9);
            }
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            if (recyclerView.f10747J1 != null) {
                recyclerView.f10777f.q(b9);
            }
        }

        androidx.recyclerview.widget.RecyclerView.B h(int i9) {
            int size;
            int m9;
            java.util.ArrayList arrayList = this.f10889b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10889b.get(i10);
                    if (!b9.L() && b9.m() == i9) {
                        b9.b(32);
                        return b9;
                    }
                }
                if (androidx.recyclerview.widget.RecyclerView.this.f10789l.g() && (m9 = androidx.recyclerview.widget.RecyclerView.this.f10773d.m(i9)) > 0 && m9 < androidx.recyclerview.widget.RecyclerView.this.f10789l.c()) {
                    long d9 = androidx.recyclerview.widget.RecyclerView.this.f10789l.d(m9);
                    for (int i11 = 0; i11 < size; i11++) {
                        androidx.recyclerview.widget.RecyclerView.B b10 = (androidx.recyclerview.widget.RecyclerView.B) this.f10889b.get(i11);
                        if (!b10.L() && b10.k() == d9) {
                            b10.b(32);
                            return b10;
                        }
                    }
                }
            }
            return null;
        }

        androidx.recyclerview.widget.RecyclerView.t i() {
            if (this.f10894g == null) {
                this.f10894g = new androidx.recyclerview.widget.RecyclerView.t();
            }
            return this.f10894g;
        }

        int j() {
            return this.f10888a.size();
        }

        public java.util.List k() {
            return this.f10891d;
        }

        androidx.recyclerview.widget.RecyclerView.B l(long j9, int i9, boolean z9) {
            for (int size = this.f10888a.size() - 1; size >= 0; size--) {
                androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10888a.get(size);
                if (b9.k() == j9 && !b9.L()) {
                    if (i9 == b9.l()) {
                        b9.b(32);
                        if (b9.v() && !androidx.recyclerview.widget.RecyclerView.this.f10747J1.e()) {
                            b9.F(2, 14);
                        }
                        return b9;
                    }
                    if (!z9) {
                        this.f10888a.remove(size);
                        androidx.recyclerview.widget.RecyclerView.this.removeDetachedView(b9.f10817a, false);
                        y(b9.f10817a);
                    }
                }
            }
            int size2 = this.f10890c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                androidx.recyclerview.widget.RecyclerView.B b10 = (androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(size2);
                if (b10.k() == j9 && !b10.r()) {
                    if (i9 == b10.l()) {
                        if (!z9) {
                            this.f10890c.remove(size2);
                        }
                        return b10;
                    }
                    if (!z9) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        androidx.recyclerview.widget.RecyclerView.B m(int i9, boolean z9) {
            android.view.View e9;
            int size = this.f10888a.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10888a.get(i10);
                if (!b9.L() && b9.m() == i9 && !b9.t() && (androidx.recyclerview.widget.RecyclerView.this.f10747J1.f10919h || !b9.v())) {
                    b9.b(32);
                    return b9;
                }
            }
            if (z9 || (e9 = androidx.recyclerview.widget.RecyclerView.this.f10775e.e(i9)) == null) {
                int size2 = this.f10890c.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    androidx.recyclerview.widget.RecyclerView.B b10 = (androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i11);
                    if (!b10.t() && b10.m() == i9 && !b10.r()) {
                        if (!z9) {
                            this.f10890c.remove(i11);
                        }
                        return b10;
                    }
                }
                return null;
            }
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(e9);
            androidx.recyclerview.widget.RecyclerView.this.f10775e.s(e9);
            int m9 = androidx.recyclerview.widget.RecyclerView.this.f10775e.m(e9);
            if (m9 != -1) {
                androidx.recyclerview.widget.RecyclerView.this.f10775e.d(m9);
                D(e9);
                f02.b(8224);
                return f02;
            }
            throw new java.lang.IllegalStateException("layout index should not be -1 after unhiding a view:" + f02 + androidx.recyclerview.widget.RecyclerView.this.P());
        }

        android.view.View n(int i9) {
            return ((androidx.recyclerview.widget.RecyclerView.B) this.f10888a.get(i9)).f10817a;
        }

        public android.view.View o(int i9) {
            return p(i9, false);
        }

        android.view.View p(int i9, boolean z9) {
            return I(i9, z9, Long.MAX_VALUE).f10817a;
        }

        void s() {
            int size = this.f10890c.size();
            for (int i9 = 0; i9 < size; i9++) {
                androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) ((androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i9)).f10817a.getLayoutParams();
                if (pVar != null) {
                    pVar.f10880c = true;
                }
            }
        }

        void t() {
            int size = this.f10890c.size();
            for (int i9 = 0; i9 < size; i9++) {
                androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i9);
                if (b9 != null) {
                    b9.b(6);
                    b9.a(null);
                }
            }
            androidx.recyclerview.widget.RecyclerView.g gVar = androidx.recyclerview.widget.RecyclerView.this.f10789l;
            if (gVar == null || !gVar.g()) {
                z();
            }
        }

        void u(int i9, int i10) {
            int size = this.f10890c.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i11);
                if (b9 != null && b9.f10819c >= i9) {
                    b9.A(i10, true);
                }
            }
        }

        void v(int i9, int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (i9 < i10) {
                i11 = -1;
                i13 = i9;
                i12 = i10;
            } else {
                i11 = 1;
                i12 = i9;
                i13 = i10;
            }
            int size = this.f10890c.size();
            for (int i15 = 0; i15 < size; i15++) {
                androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(i15);
                if (b9 != null && (i14 = b9.f10819c) >= i13 && i14 <= i12) {
                    if (i14 == i9) {
                        b9.A(i10 - i9, false);
                    } else {
                        b9.A(i11, false);
                    }
                }
            }
        }

        void w(int i9, int i10, boolean z9) {
            int i11 = i9 + i10;
            for (int size = this.f10890c.size() - 1; size >= 0; size--) {
                androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10890c.get(size);
                if (b9 != null) {
                    int i12 = b9.f10819c;
                    if (i12 >= i11) {
                        b9.A(-i10, z9);
                    } else if (i12 >= i9) {
                        b9.b(8);
                        A(size);
                    }
                }
            }
        }

        void x(androidx.recyclerview.widget.RecyclerView.g gVar, androidx.recyclerview.widget.RecyclerView.g gVar2, boolean z9) {
            c();
            i().h(gVar, gVar2, z9);
        }

        void y(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(view);
            f02.f10830n = null;
            f02.f10831o = false;
            f02.e();
            C(f02);
        }

        void z() {
            for (int size = this.f10890c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f10890c.clear();
            if (androidx.recyclerview.widget.RecyclerView.f10733d2) {
                androidx.recyclerview.widget.RecyclerView.this.f10746I1.b();
            }
        }
    }

    public interface v {
    }

    private class w extends androidx.recyclerview.widget.RecyclerView.i {
        w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            androidx.recyclerview.widget.RecyclerView.this.o(null);
            androidx.recyclerview.widget.RecyclerView recyclerView = androidx.recyclerview.widget.RecyclerView.this;
            recyclerView.f10747J1.f10918g = true;
            recyclerView.O0(true);
            if (androidx.recyclerview.widget.RecyclerView.this.f10773d.p()) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView.this.requestLayout();
        }
    }

    public static abstract class x {

        /* renamed from: b, reason: collision with root package name */
        private androidx.recyclerview.widget.RecyclerView f10898b;

        /* renamed from: c, reason: collision with root package name */
        private androidx.recyclerview.widget.RecyclerView.o f10899c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f10900d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f10901e;

        /* renamed from: f, reason: collision with root package name */
        private android.view.View f10902f;

        /* renamed from: h, reason: collision with root package name */
        private boolean f10904h;

        /* renamed from: a, reason: collision with root package name */
        private int f10897a = -1;

        /* renamed from: g, reason: collision with root package name */
        private final androidx.recyclerview.widget.RecyclerView.x.a f10903g = new androidx.recyclerview.widget.RecyclerView.x.a(0, 0);

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private int f10905a;

            /* renamed from: b, reason: collision with root package name */
            private int f10906b;

            /* renamed from: c, reason: collision with root package name */
            private int f10907c;

            /* renamed from: d, reason: collision with root package name */
            private int f10908d;

            /* renamed from: e, reason: collision with root package name */
            private android.view.animation.Interpolator f10909e;

            /* renamed from: f, reason: collision with root package name */
            private boolean f10910f;

            /* renamed from: g, reason: collision with root package name */
            private int f10911g;

            public a(int i9, int i10) {
                this(i9, i10, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f10909e != null && this.f10907c < 1) {
                    throw new java.lang.IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f10907c < 1) {
                    throw new java.lang.IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f10908d >= 0;
            }

            public void b(int i9) {
                this.f10908d = i9;
            }

            void c(androidx.recyclerview.widget.RecyclerView recyclerView) {
                int i9 = this.f10908d;
                if (i9 >= 0) {
                    this.f10908d = -1;
                    recyclerView.v0(i9);
                    this.f10910f = false;
                } else {
                    if (!this.f10910f) {
                        this.f10911g = 0;
                        return;
                    }
                    e();
                    recyclerView.f10744G1.f(this.f10905a, this.f10906b, this.f10907c, this.f10909e);
                    int i10 = this.f10911g + 1;
                    this.f10911g = i10;
                    if (i10 > 10) {
                        android.util.Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f10910f = false;
                }
            }

            public void d(int i9, int i10, int i11, android.view.animation.Interpolator interpolator) {
                this.f10905a = i9;
                this.f10906b = i10;
                this.f10907c = i11;
                this.f10909e = interpolator;
                this.f10910f = true;
            }

            public a(int i9, int i10, int i11, android.view.animation.Interpolator interpolator) {
                this.f10908d = -1;
                this.f10910f = false;
                this.f10911g = 0;
                this.f10905a = i9;
                this.f10906b = i10;
                this.f10907c = i11;
                this.f10909e = interpolator;
            }
        }

        public interface b {
            android.graphics.PointF c(int i9);
        }

        public android.graphics.PointF a(int i9) {
            java.lang.Object e9 = e();
            if (e9 instanceof androidx.recyclerview.widget.RecyclerView.x.b) {
                return ((androidx.recyclerview.widget.RecyclerView.x.b) e9).c(i9);
            }
            android.util.Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + androidx.recyclerview.widget.RecyclerView.x.b.class.getCanonicalName());
            return null;
        }

        public android.view.View b(int i9) {
            return this.f10898b.f10800v.H(i9);
        }

        public int c() {
            return this.f10898b.f10800v.O();
        }

        public int d(android.view.View view) {
            return this.f10898b.d0(view);
        }

        public androidx.recyclerview.widget.RecyclerView.o e() {
            return this.f10899c;
        }

        public int f() {
            return this.f10897a;
        }

        public boolean g() {
            return this.f10900d;
        }

        public boolean h() {
            return this.f10901e;
        }

        protected void i(android.graphics.PointF pointF) {
            float f9 = pointF.x;
            float f10 = pointF.y;
            float sqrt = (float) java.lang.Math.sqrt((f9 * f9) + (f10 * f10));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        void j(int i9, int i10) {
            android.graphics.PointF a9;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.f10898b;
            if (this.f10897a == -1 || recyclerView == null) {
                r();
            }
            if (this.f10900d && this.f10902f == null && this.f10899c != null && (a9 = a(this.f10897a)) != null) {
                float f9 = a9.x;
                if (f9 != 0.0f || a9.y != 0.0f) {
                    recyclerView.f1((int) java.lang.Math.signum(f9), (int) java.lang.Math.signum(a9.y), null);
                }
            }
            this.f10900d = false;
            android.view.View view = this.f10902f;
            if (view != null) {
                if (d(view) == this.f10897a) {
                    o(this.f10902f, recyclerView.f10747J1, this.f10903g);
                    this.f10903g.c(recyclerView);
                    r();
                } else {
                    android.util.Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f10902f = null;
                }
            }
            if (this.f10901e) {
                l(i9, i10, recyclerView.f10747J1, this.f10903g);
                boolean a10 = this.f10903g.a();
                this.f10903g.c(recyclerView);
                if (a10 && this.f10901e) {
                    this.f10900d = true;
                    recyclerView.f10744G1.e();
                }
            }
        }

        protected void k(android.view.View view) {
            if (d(view) == f()) {
                this.f10902f = view;
            }
        }

        protected abstract void l(int i9, int i10, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.x.a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(android.view.View view, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.x.a aVar);

        public void p(int i9) {
            this.f10897a = i9;
        }

        void q(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.o oVar) {
            recyclerView.f10744G1.g();
            if (this.f10904h) {
                android.util.Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f10898b = recyclerView;
            this.f10899c = oVar;
            int i9 = this.f10897a;
            if (i9 == -1) {
                throw new java.lang.IllegalArgumentException("Invalid target position");
            }
            recyclerView.f10747J1.f10912a = i9;
            this.f10901e = true;
            this.f10900d = true;
            this.f10902f = b(f());
            m();
            this.f10898b.f10744G1.e();
            this.f10904h = true;
        }

        protected final void r() {
            if (this.f10901e) {
                this.f10901e = false;
                n();
                this.f10898b.f10747J1.f10912a = -1;
                this.f10902f = null;
                this.f10897a = -1;
                this.f10900d = false;
                this.f10899c.j1(this);
                this.f10899c = null;
                this.f10898b = null;
            }
        }
    }

    public static class y {

        /* renamed from: b, reason: collision with root package name */
        private android.util.SparseArray f10913b;

        /* renamed from: m, reason: collision with root package name */
        int f10924m;

        /* renamed from: n, reason: collision with root package name */
        long f10925n;

        /* renamed from: o, reason: collision with root package name */
        int f10926o;

        /* renamed from: p, reason: collision with root package name */
        int f10927p;

        /* renamed from: q, reason: collision with root package name */
        int f10928q;

        /* renamed from: a, reason: collision with root package name */
        int f10912a = -1;

        /* renamed from: c, reason: collision with root package name */
        int f10914c = 0;

        /* renamed from: d, reason: collision with root package name */
        int f10915d = 0;

        /* renamed from: e, reason: collision with root package name */
        int f10916e = 1;

        /* renamed from: f, reason: collision with root package name */
        int f10917f = 0;

        /* renamed from: g, reason: collision with root package name */
        boolean f10918g = false;

        /* renamed from: h, reason: collision with root package name */
        boolean f10919h = false;

        /* renamed from: i, reason: collision with root package name */
        boolean f10920i = false;

        /* renamed from: j, reason: collision with root package name */
        boolean f10921j = false;

        /* renamed from: k, reason: collision with root package name */
        boolean f10922k = false;

        /* renamed from: l, reason: collision with root package name */
        boolean f10923l = false;

        void a(int i9) {
            if ((this.f10916e & i9) != 0) {
                return;
            }
            throw new java.lang.IllegalStateException("Layout state should be one of " + java.lang.Integer.toBinaryString(i9) + " but it is " + java.lang.Integer.toBinaryString(this.f10916e));
        }

        public int b() {
            return this.f10919h ? this.f10914c - this.f10915d : this.f10917f;
        }

        public int c() {
            return this.f10912a;
        }

        public boolean d() {
            return this.f10912a != -1;
        }

        public boolean e() {
            return this.f10919h;
        }

        void f(androidx.recyclerview.widget.RecyclerView.g gVar) {
            this.f10916e = 1;
            this.f10917f = gVar.c();
            this.f10919h = false;
            this.f10920i = false;
            this.f10921j = false;
        }

        public boolean g() {
            return this.f10923l;
        }

        public java.lang.String toString() {
            return "State{mTargetPosition=" + this.f10912a + ", mData=" + this.f10913b + ", mItemCount=" + this.f10917f + ", mIsMeasuring=" + this.f10921j + ", mPreviousLayoutItemCount=" + this.f10914c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f10915d + ", mStructureChanged=" + this.f10918g + ", mInPreLayout=" + this.f10919h + ", mRunSimpleAnimations=" + this.f10922k + ", mRunPredictiveAnimations=" + this.f10923l + '}';
        }
    }

    public static abstract class z {
    }

    static {
        int i9 = android.os.Build.VERSION.SDK_INT;
        f10730a2 = false;
        f10731b2 = i9 >= 23;
        f10732c2 = true;
        f10733d2 = true;
        f10734e2 = false;
        f10735f2 = false;
        java.lang.Class cls = java.lang.Integer.TYPE;
        f10736g2 = new java.lang.Class[]{android.content.Context.class, android.util.AttributeSet.class, cls, cls};
        f10737h2 = new androidx.recyclerview.widget.RecyclerView.c();
    }

    public RecyclerView(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, B0.a.f93a);
    }

    private void A() {
        int i9 = this.f10776e1;
        this.f10776e1 = 0;
        if (i9 == 0 || !s0()) {
            return;
        }
        android.view.accessibility.AccessibilityEvent obtain = android.view.accessibility.AccessibilityEvent.obtain();
        obtain.setEventType(2048);
        X.AbstractC0710b.b(obtain, i9);
        sendAccessibilityEventUnchecked(obtain);
    }

    private void C() {
        this.f10747J1.a(1);
        Q(this.f10747J1);
        this.f10747J1.f10921j = false;
        p1();
        this.f10777f.f();
        F0();
        N0();
        c1();
        androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
        yVar.f10920i = yVar.f10922k && this.f10751N1;
        this.f10751N1 = false;
        this.f10750M1 = false;
        yVar.f10919h = yVar.f10923l;
        yVar.f10917f = this.f10789l.c();
        U(this.f10755R1);
        if (this.f10747J1.f10922k) {
            int g9 = this.f10775e.g();
            for (int i9 = 0; i9 < g9; i9++) {
                androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.f(i9));
                if (!f02.J() && (!f02.t() || this.f10789l.g())) {
                    this.f10777f.e(f02, this.f10796r1.t(this.f10747J1, f02, androidx.recyclerview.widget.RecyclerView.l.e(f02), f02.o()));
                    if (this.f10747J1.f10920i && f02.y() && !f02.v() && !f02.J() && !f02.t()) {
                        this.f10777f.c(c0(f02), f02);
                    }
                }
            }
        }
        if (this.f10747J1.f10923l) {
            d1();
            androidx.recyclerview.widget.RecyclerView.y yVar2 = this.f10747J1;
            boolean z9 = yVar2.f10918g;
            yVar2.f10918g = false;
            this.f10800v.b1(this.f10769b, yVar2);
            this.f10747J1.f10918g = z9;
            for (int i10 = 0; i10 < this.f10775e.g(); i10++) {
                androidx.recyclerview.widget.RecyclerView.B f03 = f0(this.f10775e.f(i10));
                if (!f03.J() && !this.f10777f.i(f03)) {
                    int e9 = androidx.recyclerview.widget.RecyclerView.l.e(f03);
                    boolean p9 = f03.p(8192);
                    if (!p9) {
                        e9 |= 4096;
                    }
                    androidx.recyclerview.widget.RecyclerView.l.b t9 = this.f10796r1.t(this.f10747J1, f03, e9, f03.o());
                    if (p9) {
                        Q0(f03, t9);
                    } else {
                        this.f10777f.a(f03, t9);
                    }
                }
            }
            s();
        } else {
            s();
        }
        G0();
        r1(false);
        this.f10747J1.f10916e = 2;
    }

    private void D() {
        p1();
        F0();
        this.f10747J1.a(6);
        this.f10773d.j();
        this.f10747J1.f10917f = this.f10789l.c();
        androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
        yVar.f10915d = 0;
        yVar.f10919h = false;
        this.f10800v.b1(this.f10769b, yVar);
        androidx.recyclerview.widget.RecyclerView.y yVar2 = this.f10747J1;
        yVar2.f10918g = false;
        this.f10771c = null;
        yVar2.f10922k = yVar2.f10922k && this.f10796r1 != null;
        yVar2.f10916e = 4;
        G0();
        r1(false);
    }

    private void E() {
        androidx.recyclerview.widget.RecyclerView recyclerView;
        this.f10747J1.a(4);
        p1();
        F0();
        androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
        yVar.f10916e = 1;
        if (yVar.f10922k) {
            for (int g9 = this.f10775e.g() - 1; g9 >= 0; g9--) {
                androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.f(g9));
                if (!f02.J()) {
                    long c02 = c0(f02);
                    androidx.recyclerview.widget.RecyclerView.l.b s9 = this.f10796r1.s(this.f10747J1, f02);
                    androidx.recyclerview.widget.RecyclerView.B g10 = this.f10777f.g(c02);
                    if (g10 == null || g10.J()) {
                        this.f10777f.d(f02, s9);
                    } else {
                        boolean h9 = this.f10777f.h(g10);
                        boolean h10 = this.f10777f.h(f02);
                        if (h9 && g10 == f02) {
                            this.f10777f.d(f02, s9);
                        } else {
                            androidx.recyclerview.widget.RecyclerView.l.b n9 = this.f10777f.n(g10);
                            this.f10777f.d(f02, s9);
                            androidx.recyclerview.widget.RecyclerView.l.b m9 = this.f10777f.m(f02);
                            if (n9 == null) {
                                k0(c02, f02, g10);
                            } else {
                                m(g10, f02, n9, m9, h9, h10);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f10777f.o(recyclerView.f10765Y1);
        } else {
            recyclerView = this;
        }
        recyclerView.f10800v.p1(recyclerView.f10769b);
        androidx.recyclerview.widget.RecyclerView.y yVar2 = recyclerView.f10747J1;
        yVar2.f10914c = yVar2.f10917f;
        recyclerView.f10784i1 = false;
        recyclerView.f10786j1 = false;
        yVar2.f10922k = false;
        yVar2.f10923l = false;
        recyclerView.f10800v.f10861h = false;
        java.util.ArrayList arrayList = recyclerView.f10769b.f10889b;
        if (arrayList != null) {
            arrayList.clear();
        }
        androidx.recyclerview.widget.RecyclerView.o oVar = recyclerView.f10800v;
        if (oVar.f10867n) {
            oVar.f10866m = 0;
            oVar.f10867n = false;
            recyclerView.f10769b.K();
        }
        recyclerView.f10800v.c1(recyclerView.f10747J1);
        G0();
        r1(false);
        recyclerView.f10777f.f();
        int[] iArr = recyclerView.f10755R1;
        if (x(iArr[0], iArr[1])) {
            I(0, 0);
        }
        R0();
        a1();
    }

    private void I0(android.view.MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f10798t1) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.f10798t1 = motionEvent.getPointerId(i9);
            int x9 = (int) (motionEvent.getX(i9) + 0.5f);
            this.f10805x1 = x9;
            this.f10801v1 = x9;
            int y9 = (int) (motionEvent.getY(i9) + 0.5f);
            this.f10807y1 = y9;
            this.f10803w1 = y9;
        }
    }

    private boolean K(android.view.MotionEvent motionEvent) {
        androidx.recyclerview.widget.RecyclerView.r rVar = this.f10806y;
        if (rVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return T(motionEvent);
        }
        rVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f10806y = null;
        }
        return true;
    }

    private boolean M0() {
        return this.f10796r1 != null && this.f10800v.P1();
    }

    private void N0() {
        boolean z9;
        if (this.f10784i1) {
            this.f10773d.u();
            if (this.f10786j1) {
                this.f10800v.W0(this);
            }
        }
        if (M0()) {
            this.f10773d.s();
        } else {
            this.f10773d.j();
        }
        boolean z10 = this.f10750M1 || this.f10751N1;
        this.f10747J1.f10922k = this.f10766Z0 && this.f10796r1 != null && ((z9 = this.f10784i1) || z10 || this.f10800v.f10861h) && (!z9 || this.f10789l.g());
        androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
        yVar.f10923l = yVar.f10922k && z10 && !this.f10784i1 && M0();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void P0(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.M()
            android.widget.EdgeEffect r3 = r6.f10792n1
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            androidx.core.widget.d.c(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.N()
            android.widget.EdgeEffect r3 = r6.f10794p1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.d.c(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.O()
            android.widget.EdgeEffect r9 = r6.f10793o1
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.d.c(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.L()
            android.widget.EdgeEffect r9 = r6.f10795q1
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.d.c(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7e
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7e
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            return
        L7e:
            W.X.f0(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.P0(float, float, float, float):void");
    }

    private void R0() {
        android.view.View findViewById;
        if (!this.f10743F1 || this.f10789l == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            android.view.View focusedChild = getFocusedChild();
            if (!f10735f2 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f10775e.n(focusedChild)) {
                    return;
                }
            } else if (this.f10775e.g() == 0) {
                requestFocus();
                return;
            }
        }
        android.view.View view = null;
        androidx.recyclerview.widget.RecyclerView.B Y8 = (this.f10747J1.f10925n == -1 || !this.f10789l.g()) ? null : Y(this.f10747J1.f10925n);
        if (Y8 != null && !this.f10775e.n(Y8.f10817a) && Y8.f10817a.hasFocusable()) {
            view = Y8.f10817a;
        } else if (this.f10775e.g() > 0) {
            view = W();
        }
        if (view != null) {
            int i9 = this.f10747J1.f10926o;
            if (i9 != -1 && (findViewById = view.findViewById(i9)) != null && findViewById.isFocusable()) {
                view = findViewById;
            }
            view.requestFocus();
        }
    }

    private void S0() {
        boolean z9;
        android.widget.EdgeEffect edgeEffect = this.f10792n1;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z9 = this.f10792n1.isFinished();
        } else {
            z9 = false;
        }
        android.widget.EdgeEffect edgeEffect2 = this.f10793o1;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z9 |= this.f10793o1.isFinished();
        }
        android.widget.EdgeEffect edgeEffect3 = this.f10794p1;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z9 |= this.f10794p1.isFinished();
        }
        android.widget.EdgeEffect edgeEffect4 = this.f10795q1;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z9 |= this.f10795q1.isFinished();
        }
        if (z9) {
            W.X.f0(this);
        }
    }

    private boolean T(android.view.MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f10804x.size();
        for (int i9 = 0; i9 < size; i9++) {
            androidx.recyclerview.widget.RecyclerView.r rVar = (androidx.recyclerview.widget.RecyclerView.r) this.f10804x.get(i9);
            if (rVar.b(this, motionEvent) && action != 3) {
                this.f10806y = rVar;
                return true;
            }
        }
        return false;
    }

    private void U(int[] iArr) {
        int g9 = this.f10775e.g();
        if (g9 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i9 = com.google.protobuf.Reader.READ_DONE;
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < g9; i11++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.f(i11));
            if (!f02.J()) {
                int m9 = f02.m();
                if (m9 < i9) {
                    i9 = m9;
                }
                if (m9 > i10) {
                    i10 = m9;
                }
            }
        }
        iArr[0] = i9;
        iArr[1] = i10;
    }

    static androidx.recyclerview.widget.RecyclerView V(android.view.View view) {
        if (!(view instanceof android.view.ViewGroup)) {
            return null;
        }
        if (view instanceof androidx.recyclerview.widget.RecyclerView) {
            return (androidx.recyclerview.widget.RecyclerView) view;
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            androidx.recyclerview.widget.RecyclerView V8 = V(viewGroup.getChildAt(i9));
            if (V8 != null) {
                return V8;
            }
        }
        return null;
    }

    private android.view.View W() {
        androidx.recyclerview.widget.RecyclerView.B X8;
        androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
        int i9 = yVar.f10924m;
        if (i9 == -1) {
            i9 = 0;
        }
        int b9 = yVar.b();
        for (int i10 = i9; i10 < b9; i10++) {
            androidx.recyclerview.widget.RecyclerView.B X9 = X(i10);
            if (X9 == null) {
                break;
            }
            if (X9.f10817a.hasFocusable()) {
                return X9.f10817a;
            }
        }
        int min = java.lang.Math.min(b9, i9);
        do {
            min--;
            if (min < 0 || (X8 = X(min)) == null) {
                return null;
            }
        } while (!X8.f10817a.hasFocusable());
        return X8.f10817a;
    }

    private void Z0(android.view.View view, android.view.View view2) {
        android.view.View view3 = view2 != null ? view2 : view;
        this.f10783i.set(0, 0, view3.getWidth(), view3.getHeight());
        android.view.ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof androidx.recyclerview.widget.RecyclerView.p) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) layoutParams;
            if (!pVar.f10880c) {
                android.graphics.Rect rect = pVar.f10879b;
                android.graphics.Rect rect2 = this.f10783i;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f10783i);
            offsetRectIntoDescendantCoords(view, this.f10783i);
        }
        this.f10800v.w1(this, view, this.f10783i, !this.f10766Z0, view2 == null);
    }

    private void a1() {
        androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
        yVar.f10925n = -1L;
        yVar.f10924m = -1;
        yVar.f10926o = -1;
    }

    private void b1() {
        android.view.VelocityTracker velocityTracker = this.f10799u1;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        s1(0);
        S0();
    }

    private void c1() {
        android.view.View focusedChild = (this.f10743F1 && hasFocus() && this.f10789l != null) ? getFocusedChild() : null;
        androidx.recyclerview.widget.RecyclerView.B S8 = focusedChild != null ? S(focusedChild) : null;
        if (S8 == null) {
            a1();
            return;
        }
        this.f10747J1.f10925n = this.f10789l.g() ? S8.k() : -1L;
        this.f10747J1.f10924m = this.f10784i1 ? -1 : S8.v() ? S8.f10820d : S8.j();
        this.f10747J1.f10926o = h0(S8.f10817a);
    }

    static androidx.recyclerview.widget.RecyclerView.B f0(android.view.View view) {
        if (view == null) {
            return null;
        }
        return ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams()).f10878a;
    }

    private void g(androidx.recyclerview.widget.RecyclerView.B b9) {
        android.view.View view = b9.f10817a;
        boolean z9 = view.getParent() == this;
        this.f10769b.J(e0(view));
        if (b9.x()) {
            this.f10775e.c(view, -1, view.getLayoutParams(), true);
        } else if (z9) {
            this.f10775e.k(view);
        } else {
            this.f10775e.b(view, true);
        }
    }

    static void g0(android.view.View view, android.graphics.Rect rect) {
        androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
        android.graphics.Rect rect2 = pVar.f10879b;
        rect.set((view.getLeft() - rect2.left) - ((android.view.ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((android.view.ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((android.view.ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((android.view.ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private W.C getScrollingChildHelper() {
        if (this.f10756S1 == null) {
            this.f10756S1 = new W.C(this);
        }
        return this.f10756S1;
    }

    private int h0(android.view.View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof android.view.ViewGroup) && view.hasFocus()) {
            view = ((android.view.ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private void h1(androidx.recyclerview.widget.RecyclerView.g gVar, boolean z9, boolean z10) {
        androidx.recyclerview.widget.RecyclerView.g gVar2 = this.f10789l;
        if (gVar2 != null) {
            gVar2.t(this.f10767a);
            this.f10789l.m(this);
        }
        if (!z9 || z10) {
            T0();
        }
        this.f10773d.u();
        androidx.recyclerview.widget.RecyclerView.g gVar3 = this.f10789l;
        this.f10789l = gVar;
        if (gVar != null) {
            gVar.r(this.f10767a);
            gVar.i(this);
        }
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            oVar.I0(gVar3, this.f10789l);
        }
        this.f10769b.x(gVar3, this.f10789l, z9);
        this.f10747J1.f10918g = true;
    }

    private java.lang.String i0(android.content.Context context, java.lang.String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return androidx.recyclerview.widget.RecyclerView.class.getPackage().getName() + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR + str;
    }

    private void k0(long j9, androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.B b10) {
        int g9 = this.f10775e.g();
        for (int i9 = 0; i9 < g9; i9++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.f(i9));
            if (f02 != b9 && c0(f02) == j9) {
                androidx.recyclerview.widget.RecyclerView.g gVar = this.f10789l;
                if (gVar == null || !gVar.g()) {
                    throw new java.lang.IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + f02 + " \n View Holder 2:" + b9 + P());
                }
                throw new java.lang.IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + f02 + " \n View Holder 2:" + b9 + P());
            }
        }
        android.util.Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + b10 + " cannot be found but it is necessary for " + b9 + P());
    }

    private void m(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.B b10, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2, boolean z9, boolean z10) {
        b9.G(false);
        if (z9) {
            g(b9);
        }
        if (b9 != b10) {
            if (z10) {
                g(b10);
            }
            b9.f10824h = b10;
            g(b9);
            this.f10769b.J(b9);
            b10.G(false);
            b10.f10825i = b9;
        }
        if (this.f10796r1.b(b9, b10, bVar, bVar2)) {
            L0();
        }
    }

    private boolean m0() {
        int g9 = this.f10775e.g();
        for (int i9 = 0; i9 < g9; i9++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.f(i9));
            if (f02 != null && !f02.J() && f02.y()) {
                return true;
            }
        }
        return false;
    }

    private void o0() {
        if (W.X.B(this) == 0) {
            W.X.z0(this, 8);
        }
    }

    private void p0() {
        this.f10775e = new androidx.recyclerview.widget.b(new androidx.recyclerview.widget.RecyclerView.e());
    }

    private void q() {
        b1();
        setScrollState(0);
    }

    static void r(androidx.recyclerview.widget.RecyclerView.B b9) {
        java.lang.ref.WeakReference weakReference = b9.f10818b;
        if (weakReference != null) {
            android.view.View view = (android.view.View) weakReference.get();
            while (view != null) {
                if (view == b9.f10817a) {
                    return;
                }
                java.lang.Object parent = view.getParent();
                view = parent instanceof android.view.View ? (android.view.View) parent : null;
            }
            b9.f10818b = null;
        }
    }

    private boolean u0(android.view.View view, android.view.View view2, int i9) {
        int i10;
        if (view2 == null || view2 == this || R(view2) == null) {
            return false;
        }
        if (view == null || R(view) == null) {
            return true;
        }
        this.f10783i.set(0, 0, view.getWidth(), view.getHeight());
        this.f10785j.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f10783i);
        offsetDescendantRectToMyCoords(view2, this.f10785j);
        char c9 = 65535;
        int i11 = this.f10800v.d0() == 1 ? -1 : 1;
        android.graphics.Rect rect = this.f10783i;
        int i12 = rect.left;
        android.graphics.Rect rect2 = this.f10785j;
        int i13 = rect2.left;
        if ((i12 < i13 || rect.right <= i13) && rect.right < rect2.right) {
            i10 = 1;
        } else {
            int i14 = rect.right;
            int i15 = rect2.right;
            i10 = ((i14 > i15 || i12 >= i15) && i12 > i13) ? -1 : 0;
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        if ((i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom) {
            c9 = 1;
        } else {
            int i18 = rect.bottom;
            int i19 = rect2.bottom;
            if ((i18 <= i19 && i16 < i19) || i16 <= i17) {
                c9 = 0;
            }
        }
        if (i9 == 1) {
            return c9 < 0 || (c9 == 0 && i10 * i11 <= 0);
        }
        if (i9 == 2) {
            return c9 > 0 || (c9 == 0 && i10 * i11 >= 0);
        }
        if (i9 == 17) {
            return i10 < 0;
        }
        if (i9 == 33) {
            return c9 < 0;
        }
        if (i9 == 66) {
            return i10 > 0;
        }
        if (i9 == 130) {
            return c9 > 0;
        }
        throw new java.lang.IllegalArgumentException("Invalid direction: " + i9 + P());
    }

    private void u1() {
        this.f10744G1.g();
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            oVar.O1();
        }
    }

    private void v(android.content.Context context, java.lang.String str, android.util.AttributeSet attributeSet, int i9, int i10) {
        java.lang.Object[] objArr;
        java.lang.reflect.Constructor constructor;
        if (str != null) {
            java.lang.String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            java.lang.String i02 = i0(context, trim);
            try {
                java.lang.Class<? extends U> asSubclass = java.lang.Class.forName(i02, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(androidx.recyclerview.widget.RecyclerView.o.class);
                try {
                    constructor = asSubclass.getConstructor(f10736g2);
                    objArr = new java.lang.Object[]{context, attributeSet, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)};
                } catch (java.lang.NoSuchMethodException e9) {
                    objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(null);
                    } catch (java.lang.NoSuchMethodException e10) {
                        e10.initCause(e9);
                        throw new java.lang.IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + i02, e10);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((androidx.recyclerview.widget.RecyclerView.o) constructor.newInstance(objArr));
            } catch (java.lang.ClassCastException e11) {
                throw new java.lang.IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + i02, e11);
            } catch (java.lang.ClassNotFoundException e12) {
                throw new java.lang.IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + i02, e12);
            } catch (java.lang.IllegalAccessException e13) {
                throw new java.lang.IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + i02, e13);
            } catch (java.lang.InstantiationException e14) {
                throw new java.lang.IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + i02, e14);
            } catch (java.lang.reflect.InvocationTargetException e15) {
                throw new java.lang.IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + i02, e15);
            }
        }
    }

    private boolean x(int i9, int i10) {
        U(this.f10755R1);
        int[] iArr = this.f10755R1;
        return (iArr[0] == i9 && iArr[1] == i10) ? false : true;
    }

    void A0(int i9, int i10) {
        int j9 = this.f10775e.j();
        for (int i11 = 0; i11 < j9; i11++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i11));
            if (f02 != null && !f02.J() && f02.f10819c >= i9) {
                f02.A(i10, false);
                this.f10747J1.f10918g = true;
            }
        }
        this.f10769b.u(i9, i10);
        requestLayout();
    }

    void B() {
        if (this.f10789l == null) {
            android.util.Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f10800v == null) {
            android.util.Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
        yVar.f10921j = false;
        if (yVar.f10916e == 1) {
            C();
            this.f10800v.D1(this);
            D();
        } else if (!this.f10773d.q() && this.f10800v.s0() == getWidth() && this.f10800v.b0() == getHeight()) {
            this.f10800v.D1(this);
        } else {
            this.f10800v.D1(this);
            D();
        }
        E();
    }

    void B0(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int j9 = this.f10775e.j();
        if (i9 < i10) {
            i13 = -1;
            i12 = i9;
            i11 = i10;
        } else {
            i11 = i9;
            i12 = i10;
            i13 = 1;
        }
        for (int i15 = 0; i15 < j9; i15++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i15));
            if (f02 != null && (i14 = f02.f10819c) >= i12 && i14 <= i11) {
                if (i14 == i9) {
                    f02.A(i10 - i9, false);
                } else {
                    f02.A(i13, false);
                }
                this.f10747J1.f10918g = true;
            }
        }
        this.f10769b.v(i9, i10);
        requestLayout();
    }

    void C0(int i9, int i10, boolean z9) {
        int i11 = i9 + i10;
        int j9 = this.f10775e.j();
        for (int i12 = 0; i12 < j9; i12++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i12));
            if (f02 != null && !f02.J()) {
                int i13 = f02.f10819c;
                if (i13 >= i11) {
                    f02.A(-i10, z9);
                    this.f10747J1.f10918g = true;
                } else if (i13 >= i9) {
                    f02.i(i9 - 1, -i10, z9);
                    this.f10747J1.f10918g = true;
                }
            }
        }
        this.f10769b.w(i9, i10, z9);
        requestLayout();
    }

    public void D0(android.view.View view) {
    }

    public void E0(android.view.View view) {
    }

    public boolean F(int i9, int i10, int[] iArr, int[] iArr2, int i11) {
        return getScrollingChildHelper().d(i9, i10, iArr, iArr2, i11);
    }

    void F0() {
        this.f10788k1++;
    }

    public final void G(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        getScrollingChildHelper().e(i9, i10, i11, i12, iArr, i13, iArr2);
    }

    void G0() {
        H0(true);
    }

    void H(int i9) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            oVar.i1(i9);
        }
        J0(i9);
        androidx.recyclerview.widget.RecyclerView.s sVar = this.f10748K1;
        if (sVar != null) {
            sVar.a(this, i9);
        }
        java.util.List list = this.f10749L1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((androidx.recyclerview.widget.RecyclerView.s) this.f10749L1.get(size)).a(this, i9);
            }
        }
    }

    void H0(boolean z9) {
        int i9 = this.f10788k1 - 1;
        this.f10788k1 = i9;
        if (i9 < 1) {
            this.f10788k1 = 0;
            if (z9) {
                A();
                J();
            }
        }
    }

    void I(int i9, int i10) {
        this.f10790l1++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i9, scrollY - i10);
        K0(i9, i10);
        androidx.recyclerview.widget.RecyclerView.s sVar = this.f10748K1;
        if (sVar != null) {
            sVar.b(this, i9, i10);
        }
        java.util.List list = this.f10749L1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((androidx.recyclerview.widget.RecyclerView.s) this.f10749L1.get(size)).b(this, i9, i10);
            }
        }
        this.f10790l1--;
    }

    void J() {
        int i9;
        for (int size = this.f10761W1.size() - 1; size >= 0; size--) {
            androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) this.f10761W1.get(size);
            if (b9.f10817a.getParent() == this && !b9.J() && (i9 = b9.f10833q) != -1) {
                W.X.x0(b9.f10817a, i9);
                b9.f10833q = -1;
            }
        }
        this.f10761W1.clear();
    }

    public void J0(int i9) {
    }

    public void K0(int i9, int i10) {
    }

    void L() {
        if (this.f10795q1 != null) {
            return;
        }
        android.widget.EdgeEffect a9 = this.f10791m1.a(this, 3);
        this.f10795q1 = a9;
        if (this.f10779g) {
            a9.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a9.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void L0() {
        if (this.f10753P1 || !this.f10760W0) {
            return;
        }
        W.X.g0(this, this.f10763X1);
        this.f10753P1 = true;
    }

    void M() {
        if (this.f10792n1 != null) {
            return;
        }
        android.widget.EdgeEffect a9 = this.f10791m1.a(this, 0);
        this.f10792n1 = a9;
        if (this.f10779g) {
            a9.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a9.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void N() {
        if (this.f10794p1 != null) {
            return;
        }
        android.widget.EdgeEffect a9 = this.f10791m1.a(this, 2);
        this.f10794p1 = a9;
        if (this.f10779g) {
            a9.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a9.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void O() {
        if (this.f10793o1 != null) {
            return;
        }
        android.widget.EdgeEffect a9 = this.f10791m1.a(this, 1);
        this.f10793o1 = a9;
        if (this.f10779g) {
            a9.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a9.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void O0(boolean z9) {
        this.f10786j1 = z9 | this.f10786j1;
        this.f10784i1 = true;
        x0();
    }

    java.lang.String P() {
        return " " + super.toString() + ", adapter:" + this.f10789l + ", layout:" + this.f10800v + ", context:" + getContext();
    }

    final void Q(androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (getScrollState() != 2) {
            yVar.f10927p = 0;
            yVar.f10928q = 0;
        } else {
            android.widget.OverScroller overScroller = this.f10744G1.f10811c;
            yVar.f10927p = overScroller.getFinalX() - overScroller.getCurrX();
            yVar.f10928q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void Q0(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar) {
        b9.F(0, 8192);
        if (this.f10747J1.f10920i && b9.y() && !b9.v() && !b9.J()) {
            this.f10777f.c(c0(b9), b9);
        }
        this.f10777f.e(b9, bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View R(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            return r3
        L17:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.R(android.view.View):android.view.View");
    }

    public androidx.recyclerview.widget.RecyclerView.B S(android.view.View view) {
        android.view.View R8 = R(view);
        if (R8 == null) {
            return null;
        }
        return e0(R8);
    }

    void T0() {
        androidx.recyclerview.widget.RecyclerView.l lVar = this.f10796r1;
        if (lVar != null) {
            lVar.k();
        }
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            oVar.o1(this.f10769b);
            this.f10800v.p1(this.f10769b);
        }
        this.f10769b.c();
    }

    boolean U0(android.view.View view) {
        p1();
        boolean r9 = this.f10775e.r(view);
        if (r9) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(view);
            this.f10769b.J(f02);
            this.f10769b.C(f02);
        }
        r1(!r9);
        return r9;
    }

    public void V0(androidx.recyclerview.widget.RecyclerView.n nVar) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            oVar.l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f10802w.remove(nVar);
        if (this.f10802w.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        w0();
        requestLayout();
    }

    public void W0(androidx.recyclerview.widget.RecyclerView.r rVar) {
        this.f10804x.remove(rVar);
        if (this.f10806y == rVar) {
            this.f10806y = null;
        }
    }

    public androidx.recyclerview.widget.RecyclerView.B X(int i9) {
        androidx.recyclerview.widget.RecyclerView.B b9 = null;
        if (this.f10784i1) {
            return null;
        }
        int j9 = this.f10775e.j();
        for (int i10 = 0; i10 < j9; i10++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i10));
            if (f02 != null && !f02.v() && b0(f02) == i9) {
                if (!this.f10775e.n(f02.f10817a)) {
                    return f02;
                }
                b9 = f02;
            }
        }
        return b9;
    }

    public void X0(androidx.recyclerview.widget.RecyclerView.s sVar) {
        java.util.List list = this.f10749L1;
        if (list != null) {
            list.remove(sVar);
        }
    }

    public androidx.recyclerview.widget.RecyclerView.B Y(long j9) {
        androidx.recyclerview.widget.RecyclerView.g gVar = this.f10789l;
        androidx.recyclerview.widget.RecyclerView.B b9 = null;
        if (gVar != null && gVar.g()) {
            int j10 = this.f10775e.j();
            for (int i9 = 0; i9 < j10; i9++) {
                androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i9));
                if (f02 != null && !f02.v() && f02.k() == j9) {
                    if (!this.f10775e.n(f02.f10817a)) {
                        return f02;
                    }
                    b9 = f02;
                }
            }
        }
        return b9;
    }

    void Y0() {
        androidx.recyclerview.widget.RecyclerView.B b9;
        int g9 = this.f10775e.g();
        for (int i9 = 0; i9 < g9; i9++) {
            android.view.View f9 = this.f10775e.f(i9);
            androidx.recyclerview.widget.RecyclerView.B e02 = e0(f9);
            if (e02 != null && (b9 = e02.f10825i) != null) {
                android.view.View view = b9.f10817a;
                int left = f9.getLeft();
                int top = f9.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.recyclerview.widget.RecyclerView.B Z(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.b r0 = r5.f10775e
            int r0 = r0.j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.b r3 = r5.f10775e
            android.view.View r3 = r3.i(r2)
            androidx.recyclerview.widget.RecyclerView$B r3 = f0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.v()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.f10819c
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.m()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.b r1 = r5.f10775e
            android.view.View r4 = r3.f10817a
            boolean r1 = r1.n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.Z(int, boolean):androidx.recyclerview.widget.RecyclerView$B");
    }

    void a(int i9, int i10) {
        if (i9 < 0) {
            M();
            if (this.f10792n1.isFinished()) {
                this.f10792n1.onAbsorb(-i9);
            }
        } else if (i9 > 0) {
            N();
            if (this.f10794p1.isFinished()) {
                this.f10794p1.onAbsorb(i9);
            }
        }
        if (i10 < 0) {
            O();
            if (this.f10793o1.isFinished()) {
                this.f10793o1.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            L();
            if (this.f10795q1.isFinished()) {
                this.f10795q1.onAbsorb(i10);
            }
        }
        if (i9 == 0 && i10 == 0) {
            return;
        }
        W.X.f0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean a0(int i9, int i10) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null) {
            android.util.Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f10772c1) {
            return false;
        }
        int p9 = oVar.p();
        boolean q9 = this.f10800v.q();
        if (p9 == 0 || java.lang.Math.abs(i9) < this.f10739B1) {
            i9 = 0;
        }
        if (!q9 || java.lang.Math.abs(i10) < this.f10739B1) {
            i10 = 0;
        }
        if (i9 == 0 && i10 == 0) {
            return false;
        }
        float f9 = i9;
        float f10 = i10;
        if (!dispatchNestedPreFling(f9, f10)) {
            boolean z9 = p9 != 0 || q9;
            dispatchNestedFling(f9, f10, z9);
            androidx.recyclerview.widget.RecyclerView.q qVar = this.f10738A1;
            if (qVar != null && qVar.a(i9, i10)) {
                return true;
            }
            if (z9) {
                if (q9) {
                    p9 = (p9 == true ? 1 : 0) | 2;
                }
                q1(p9, 1);
                int i11 = this.f10740C1;
                int max = java.lang.Math.max(-i11, java.lang.Math.min(i9, i11));
                int i12 = this.f10740C1;
                this.f10744G1.c(max, java.lang.Math.max(-i12, java.lang.Math.min(i10, i12)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(java.util.ArrayList arrayList, int i9, int i10) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null || !oVar.J0(this, arrayList, i9, i10)) {
            super.addFocusables(arrayList, i9, i10);
        }
    }

    int b0(androidx.recyclerview.widget.RecyclerView.B b9) {
        if (b9.p(524) || !b9.s()) {
            return -1;
        }
        return this.f10773d.e(b9.f10819c);
    }

    long c0(androidx.recyclerview.widget.RecyclerView.B b9) {
        return this.f10789l.g() ? b9.k() : b9.f10819c;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof androidx.recyclerview.widget.RecyclerView.p) && this.f10800v.r((androidx.recyclerview.widget.RecyclerView.p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null && oVar.p()) {
            return this.f10800v.v(this.f10747J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null && oVar.p()) {
            return this.f10800v.w(this.f10747J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null && oVar.p()) {
            return this.f10800v.x(this.f10747J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null && oVar.q()) {
            return this.f10800v.y(this.f10747J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null && oVar.q()) {
            return this.f10800v.z(this.f10747J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null && oVar.q()) {
            return this.f10800v.A(this.f10747J1);
        }
        return 0;
    }

    public int d0(android.view.View view) {
        androidx.recyclerview.widget.RecyclerView.B f02 = f0(view);
        if (f02 != null) {
            return f02.m();
        }
        return -1;
    }

    void d1() {
        int j9 = this.f10775e.j();
        for (int i9 = 0; i9 < j9; i9++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i9));
            if (!f02.J()) {
                f02.E();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f9, float f10, boolean z9) {
        return getScrollingChildHelper().a(f9, f10, z9);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f9, float f10) {
        return getScrollingChildHelper().b(f9, f10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i9, i10, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return getScrollingChildHelper().f(i9, i10, i11, i12, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(android.util.SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(android.util.SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(android.graphics.Canvas canvas) {
        boolean z9;
        super.draw(canvas);
        int size = this.f10802w.size();
        boolean z10 = false;
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.recyclerview.widget.RecyclerView.n) this.f10802w.get(i9)).i(canvas, this, this.f10747J1);
        }
        android.widget.EdgeEffect edgeEffect = this.f10792n1;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z9 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f10779g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            android.widget.EdgeEffect edgeEffect2 = this.f10792n1;
            z9 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        android.widget.EdgeEffect edgeEffect3 = this.f10793o1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f10779g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            android.widget.EdgeEffect edgeEffect4 = this.f10793o1;
            z9 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        android.widget.EdgeEffect edgeEffect5 = this.f10794p1;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f10779g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            android.widget.EdgeEffect edgeEffect6 = this.f10794p1;
            z9 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        android.widget.EdgeEffect edgeEffect7 = this.f10795q1;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f10779g) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            android.widget.EdgeEffect edgeEffect8 = this.f10795q1;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z10 = true;
            }
            z9 |= z10;
            canvas.restoreToCount(save4);
        }
        if ((z9 || this.f10796r1 == null || this.f10802w.size() <= 0 || !this.f10796r1.p()) ? z9 : true) {
            W.X.f0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(android.graphics.Canvas canvas, android.view.View view, long j9) {
        return super.drawChild(canvas, view, j9);
    }

    public androidx.recyclerview.widget.RecyclerView.B e0(android.view.View view) {
        android.view.ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return f0(view);
        }
        throw new java.lang.IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    boolean e1(int i9, int i10, android.view.MotionEvent motionEvent) {
        int i11;
        int i12;
        int i13;
        int i14;
        u();
        if (this.f10789l != null) {
            int[] iArr = this.f10759V1;
            iArr[0] = 0;
            iArr[1] = 0;
            f1(i9, i10, iArr);
            int[] iArr2 = this.f10759V1;
            int i15 = iArr2[0];
            int i16 = iArr2[1];
            i13 = i9 - i15;
            i14 = i10 - i16;
            i12 = i16;
            i11 = i15;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (!this.f10802w.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f10759V1;
        iArr3[0] = 0;
        iArr3[1] = 0;
        G(i11, i12, i13, i14, this.f10757T1, 0, iArr3);
        int[] iArr4 = this.f10759V1;
        int i17 = iArr4[0];
        int i18 = i13 - i17;
        int i19 = iArr4[1];
        int i20 = i14 - i19;
        boolean z9 = (i17 == 0 && i19 == 0) ? false : true;
        int i21 = this.f10805x1;
        int[] iArr5 = this.f10757T1;
        int i22 = iArr5[0];
        this.f10805x1 = i21 - i22;
        int i23 = this.f10807y1;
        int i24 = iArr5[1];
        this.f10807y1 = i23 - i24;
        int[] iArr6 = this.f10758U1;
        iArr6[0] = iArr6[0] + i22;
        iArr6[1] = iArr6[1] + i24;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !W.A.a(motionEvent, 8194)) {
                P0(motionEvent.getX(), i18, motionEvent.getY(), i20);
            }
            t(i9, i10);
        }
        if (i11 != 0 || i12 != 0) {
            I(i11, i12);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z9 && i11 == 0 && i12 == 0) ? false : true;
    }

    void f1(int i9, int i10, int[] iArr) {
        p1();
        F0();
        R.u.a("RV Scroll");
        Q(this.f10747J1);
        int A12 = i9 != 0 ? this.f10800v.A1(i9, this.f10769b, this.f10747J1) : 0;
        int C12 = i10 != 0 ? this.f10800v.C1(i10, this.f10769b, this.f10747J1) : 0;
        R.u.b();
        Y0();
        G0();
        r1(false);
        if (iArr != null) {
            iArr[0] = A12;
            iArr[1] = C12;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.View focusSearch(android.view.View view, int i9) {
        android.view.View view2;
        boolean z9;
        android.view.View U02 = this.f10800v.U0(view, i9);
        if (U02 != null) {
            return U02;
        }
        boolean z10 = (this.f10789l == null || this.f10800v == null || t0() || this.f10772c1) ? false : true;
        android.view.FocusFinder focusFinder = android.view.FocusFinder.getInstance();
        if (z10 && (i9 == 2 || i9 == 1)) {
            if (this.f10800v.q()) {
                int i10 = i9 == 2 ? 130 : 33;
                z9 = focusFinder.findNextFocus(this, view, i10) == null;
                if (f10734e2) {
                    i9 = i10;
                }
            } else {
                z9 = false;
            }
            if (!z9 && this.f10800v.p()) {
                int i11 = (this.f10800v.d0() == 1) ^ (i9 == 2) ? 66 : 17;
                boolean z11 = focusFinder.findNextFocus(this, view, i11) == null;
                if (f10734e2) {
                    i9 = i11;
                }
                z9 = z11;
            }
            if (z9) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                this.f10800v.N0(view, i9, this.f10769b, this.f10747J1);
                r1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i9);
        } else {
            android.view.View findNextFocus = focusFinder.findNextFocus(this, view, i9);
            if (findNextFocus == null && z10) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                view2 = this.f10800v.N0(view, i9, this.f10769b, this.f10747J1);
                r1(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return u0(view, view2, i9) ? view2 : super.focusSearch(view, i9);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i9);
        }
        Z0(view2, null);
        return view;
    }

    public void g1(int i9) {
        if (this.f10772c1) {
            return;
        }
        t1();
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null) {
            android.util.Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.B1(i9);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    protected android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            return oVar.I();
        }
        throw new java.lang.IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup
    public android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet attributeSet) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            return oVar.J(getContext(), attributeSet);
        }
        throw new java.lang.IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup, android.view.View
    public java.lang.CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public androidx.recyclerview.widget.RecyclerView.g getAdapter() {
        return this.f10789l;
    }

    @Override // android.view.View
    public int getBaseline() {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        return oVar != null ? oVar.L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i9, int i10) {
        return super.getChildDrawingOrder(i9, i10);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f10779g;
    }

    public androidx.recyclerview.widget.l getCompatAccessibilityDelegate() {
        return this.f10754Q1;
    }

    @androidx.annotation.NonNull
    public androidx.recyclerview.widget.RecyclerView.k getEdgeEffectFactory() {
        return this.f10791m1;
    }

    public androidx.recyclerview.widget.RecyclerView.l getItemAnimator() {
        return this.f10796r1;
    }

    public int getItemDecorationCount() {
        return this.f10802w.size();
    }

    public androidx.recyclerview.widget.RecyclerView.o getLayoutManager() {
        return this.f10800v;
    }

    public int getMaxFlingVelocity() {
        return this.f10740C1;
    }

    public int getMinFlingVelocity() {
        return this.f10739B1;
    }

    long getNanoTime() {
        if (f10733d2) {
            return java.lang.System.nanoTime();
        }
        return 0L;
    }

    public androidx.recyclerview.widget.RecyclerView.q getOnFlingListener() {
        return this.f10738A1;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f10743F1;
    }

    @androidx.annotation.NonNull
    public androidx.recyclerview.widget.RecyclerView.t getRecycledViewPool() {
        return this.f10769b.i();
    }

    public int getScrollState() {
        return this.f10797s1;
    }

    public void h(androidx.recyclerview.widget.RecyclerView.n nVar) {
        i(nVar, -1);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(androidx.recyclerview.widget.RecyclerView.n nVar, int i9) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            oVar.l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f10802w.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i9 < 0) {
            this.f10802w.add(nVar);
        } else {
            this.f10802w.add(i9, nVar);
        }
        w0();
        requestLayout();
    }

    boolean i1(androidx.recyclerview.widget.RecyclerView.B b9, int i9) {
        if (!t0()) {
            W.X.x0(b9.f10817a, i9);
            return true;
        }
        b9.f10833q = i9;
        this.f10761W1.add(b9);
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f10760W0;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f10772c1;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(androidx.recyclerview.widget.RecyclerView.r rVar) {
        this.f10804x.add(rVar);
    }

    android.graphics.Rect j0(android.view.View view) {
        androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
        if (!pVar.f10880c) {
            return pVar.f10879b;
        }
        if (this.f10747J1.e() && (pVar.b() || pVar.d())) {
            return pVar.f10879b;
        }
        android.graphics.Rect rect = pVar.f10879b;
        rect.set(0, 0, 0, 0);
        int size = this.f10802w.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.f10783i.set(0, 0, 0, 0);
            ((androidx.recyclerview.widget.RecyclerView.n) this.f10802w.get(i9)).e(this.f10783i, view, this, this.f10747J1);
            int i10 = rect.left;
            android.graphics.Rect rect2 = this.f10783i;
            rect.left = i10 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.f10880c = false;
        return rect;
    }

    boolean j1(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        if (!t0()) {
            return false;
        }
        int a9 = accessibilityEvent != null ? X.AbstractC0710b.a(accessibilityEvent) : 0;
        this.f10776e1 |= a9 != 0 ? a9 : 0;
        return true;
    }

    public void k(androidx.recyclerview.widget.RecyclerView.s sVar) {
        if (this.f10749L1 == null) {
            this.f10749L1 = new java.util.ArrayList();
        }
        this.f10749L1.add(sVar);
    }

    public void k1(int i9, int i10) {
        l1(i9, i10, null);
    }

    void l(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
        b9.G(false);
        if (this.f10796r1.a(b9, bVar, bVar2)) {
            L0();
        }
    }

    public boolean l0() {
        return !this.f10766Z0 || this.f10784i1 || this.f10773d.p();
    }

    public void l1(int i9, int i10, android.view.animation.Interpolator interpolator) {
        m1(i9, i10, interpolator, Integer.MIN_VALUE);
    }

    public void m1(int i9, int i10, android.view.animation.Interpolator interpolator, int i11) {
        n1(i9, i10, interpolator, i11, false);
    }

    void n(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
        g(b9);
        b9.G(false);
        if (this.f10796r1.c(b9, bVar, bVar2)) {
            L0();
        }
    }

    void n0() {
        this.f10773d = new androidx.recyclerview.widget.a(new androidx.recyclerview.widget.RecyclerView.f());
    }

    void n1(int i9, int i10, android.view.animation.Interpolator interpolator, int i11, boolean z9) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null) {
            android.util.Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f10772c1) {
            return;
        }
        if (!oVar.p()) {
            i9 = 0;
        }
        if (!this.f10800v.q()) {
            i10 = 0;
        }
        if (i9 == 0 && i10 == 0) {
            return;
        }
        if (i11 != Integer.MIN_VALUE && i11 <= 0) {
            scrollBy(i9, i10);
            return;
        }
        if (z9) {
            int i12 = i9 != 0 ? 1 : 0;
            if (i10 != 0) {
                i12 |= 2;
            }
            q1(i12, 1);
        }
        this.f10744G1.f(i9, i10, i11, interpolator);
    }

    void o(java.lang.String str) {
        if (t0()) {
            if (str != null) {
                throw new java.lang.IllegalStateException(str);
            }
            throw new java.lang.IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + P());
        }
        if (this.f10790l1 > 0) {
            android.util.Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new java.lang.IllegalStateException("" + P()));
        }
    }

    public void o1(int i9) {
        if (this.f10772c1) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null) {
            android.util.Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.M1(this, this.f10747J1, i9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f10788k1 = r0
            r1 = 1
            r5.f10760W0 = r1
            boolean r2 = r5.f10766Z0
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r5.f10766Z0 = r1
            androidx.recyclerview.widget.RecyclerView$o r1 = r5.f10800v
            if (r1 == 0) goto L1e
            r1.E(r5)
        L1e:
            r5.f10753P1 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f10733d2
            if (r0 == 0) goto L61
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.e.f11089e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.e r1 = (androidx.recyclerview.widget.e) r1
            r5.f10745H1 = r1
            if (r1 != 0) goto L5c
            androidx.recyclerview.widget.e r1 = new androidx.recyclerview.widget.e
            r1.<init>()
            r5.f10745H1 = r1
            android.view.Display r1 = W.X.v(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4e
            if (r1 == 0) goto L4e
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4e
            goto L50
        L4e:
            r1 = 1114636288(0x42700000, float:60.0)
        L50:
            androidx.recyclerview.widget.e r2 = r5.f10745H1
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f11093c = r3
            r0.set(r2)
        L5c:
            androidx.recyclerview.widget.e r0 = r5.f10745H1
            r0.a(r5)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.e eVar;
        super.onDetachedFromWindow();
        androidx.recyclerview.widget.RecyclerView.l lVar = this.f10796r1;
        if (lVar != null) {
            lVar.k();
        }
        t1();
        this.f10760W0 = false;
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            oVar.F(this, this.f10769b);
        }
        this.f10761W1.clear();
        removeCallbacks(this.f10763X1);
        this.f10777f.j();
        if (!f10733d2 || (eVar = this.f10745H1) == null) {
            return;
        }
        eVar.j(this);
        this.f10745H1 = null;
    }

    @Override // android.view.View
    public void onDraw(android.graphics.Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f10802w.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.recyclerview.widget.RecyclerView.n) this.f10802w.get(i9)).g(canvas, this, this.f10747J1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f10800v
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f10772c1
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L79
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f10800v
            boolean r0 = r0.q()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f10800v
            boolean r3 = r3.p()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = 0
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f10800v
            boolean r3 = r3.q()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f10800v
            boolean r3 = r3.p()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = 0
            goto L64
        L62:
            r0 = 0
            goto L3c
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
        L6c:
            float r2 = r5.f10741D1
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f10742E1
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.e1(r2, r0, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent motionEvent) {
        boolean z9;
        if (this.f10772c1) {
            return false;
        }
        this.f10806y = null;
        if (T(motionEvent)) {
            q();
            return true;
        }
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null) {
            return false;
        }
        boolean p9 = oVar.p();
        boolean q9 = this.f10800v.q();
        if (this.f10799u1 == null) {
            this.f10799u1 = android.view.VelocityTracker.obtain();
        }
        this.f10799u1.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f10774d1) {
                this.f10774d1 = false;
            }
            this.f10798t1 = motionEvent.getPointerId(0);
            int x9 = (int) (motionEvent.getX() + 0.5f);
            this.f10805x1 = x9;
            this.f10801v1 = x9;
            int y9 = (int) (motionEvent.getY() + 0.5f);
            this.f10807y1 = y9;
            this.f10803w1 = y9;
            if (this.f10797s1 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                s1(1);
            }
            int[] iArr = this.f10758U1;
            iArr[1] = 0;
            iArr[0] = 0;
            int i9 = p9;
            if (q9) {
                i9 = (p9 ? 1 : 0) | 2;
            }
            q1(i9, 0);
        } else if (actionMasked == 1) {
            this.f10799u1.clear();
            s1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f10798t1);
            if (findPointerIndex < 0) {
                android.util.Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f10798t1 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x10 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y10 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f10797s1 != 1) {
                int i10 = x10 - this.f10801v1;
                int i11 = y10 - this.f10803w1;
                if (p9 == 0 || java.lang.Math.abs(i10) <= this.f10808z1) {
                    z9 = false;
                } else {
                    this.f10805x1 = x10;
                    z9 = true;
                }
                if (q9 && java.lang.Math.abs(i11) > this.f10808z1) {
                    this.f10807y1 = y10;
                    z9 = true;
                }
                if (z9) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.f10798t1 = motionEvent.getPointerId(actionIndex);
            int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f10805x1 = x11;
            this.f10801v1 = x11;
            int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f10807y1 = y11;
            this.f10803w1 = y11;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        return this.f10797s1 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        R.u.a("RV OnLayout");
        B();
        R.u.b();
        this.f10766Z0 = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null) {
            w(i9, i10);
            return;
        }
        if (oVar.w0()) {
            int mode = android.view.View.MeasureSpec.getMode(i9);
            int mode2 = android.view.View.MeasureSpec.getMode(i10);
            this.f10800v.d1(this.f10769b, this.f10747J1, i9, i10);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.f10789l == null) {
                return;
            }
            if (this.f10747J1.f10916e == 1) {
                C();
            }
            this.f10800v.E1(i9, i10);
            this.f10747J1.f10921j = true;
            D();
            this.f10800v.H1(i9, i10);
            if (this.f10800v.K1()) {
                this.f10800v.E1(android.view.View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f10747J1.f10921j = true;
                D();
                this.f10800v.H1(i9, i10);
                return;
            }
            return;
        }
        if (this.f10762X0) {
            this.f10800v.d1(this.f10769b, this.f10747J1, i9, i10);
            return;
        }
        if (this.f10778f1) {
            p1();
            F0();
            N0();
            G0();
            androidx.recyclerview.widget.RecyclerView.y yVar = this.f10747J1;
            if (yVar.f10923l) {
                yVar.f10919h = true;
            } else {
                this.f10773d.j();
                this.f10747J1.f10919h = false;
            }
            this.f10778f1 = false;
            r1(false);
        } else if (this.f10747J1.f10923l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        androidx.recyclerview.widget.RecyclerView.g gVar = this.f10789l;
        if (gVar != null) {
            this.f10747J1.f10917f = gVar.c();
        } else {
            this.f10747J1.f10917f = 0;
        }
        p1();
        this.f10800v.d1(this.f10769b, this.f10747J1, i9, i10);
        r1(false);
        this.f10747J1.f10919h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i9, android.graphics.Rect rect) {
        if (t0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i9, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(android.os.Parcelable parcelable) {
        android.os.Parcelable parcelable2;
        if (!(parcelable instanceof androidx.recyclerview.widget.RecyclerView.SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        androidx.recyclerview.widget.RecyclerView.SavedState savedState = (androidx.recyclerview.widget.RecyclerView.SavedState) parcelable;
        this.f10771c = savedState;
        super.onRestoreInstanceState(savedState.i());
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null || (parcelable2 = this.f10771c.f10835c) == null) {
            return;
        }
        oVar.g1(parcelable2);
    }

    @Override // android.view.View
    protected android.os.Parcelable onSaveInstanceState() {
        androidx.recyclerview.widget.RecyclerView.SavedState savedState = new androidx.recyclerview.widget.RecyclerView.SavedState(super.onSaveInstanceState());
        androidx.recyclerview.widget.RecyclerView.SavedState savedState2 = this.f10771c;
        if (savedState2 != null) {
            savedState.l(savedState2);
            return savedState;
        }
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            savedState.f10835c = oVar.h1();
            return savedState;
        }
        savedState.f10835c = null;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 == i11 && i10 == i12) {
            return;
        }
        r0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    boolean p(androidx.recyclerview.widget.RecyclerView.B b9) {
        androidx.recyclerview.widget.RecyclerView.l lVar = this.f10796r1;
        return lVar == null || lVar.g(b9, b9.o());
    }

    void p1() {
        int i9 = this.f10768a1 + 1;
        this.f10768a1 = i9;
        if (i9 != 1 || this.f10772c1) {
            return;
        }
        this.f10770b1 = false;
    }

    void q0(android.graphics.drawable.StateListDrawable stateListDrawable, android.graphics.drawable.Drawable drawable, android.graphics.drawable.StateListDrawable stateListDrawable2, android.graphics.drawable.Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            android.content.res.Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(B0.b.f94a), resources.getDimensionPixelSize(B0.b.f96c), resources.getDimensionPixelOffset(B0.b.f95b));
        } else {
            throw new java.lang.IllegalArgumentException("Trying to set fast scroller without both required drawables." + P());
        }
    }

    public boolean q1(int i9, int i10) {
        return getScrollingChildHelper().p(i9, i10);
    }

    void r0() {
        this.f10795q1 = null;
        this.f10793o1 = null;
        this.f10794p1 = null;
        this.f10792n1 = null;
    }

    void r1(boolean z9) {
        if (this.f10768a1 < 1) {
            this.f10768a1 = 1;
        }
        if (!z9 && !this.f10772c1) {
            this.f10770b1 = false;
        }
        if (this.f10768a1 == 1) {
            if (z9 && this.f10770b1 && !this.f10772c1 && this.f10800v != null && this.f10789l != null) {
                B();
            }
            if (!this.f10772c1) {
                this.f10770b1 = false;
            }
        }
        this.f10768a1--;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(android.view.View view, boolean z9) {
        androidx.recyclerview.widget.RecyclerView.B f02 = f0(view);
        if (f02 != null) {
            if (f02.x()) {
                f02.f();
            } else if (!f02.J()) {
                throw new java.lang.IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + f02 + P());
            }
        }
        view.clearAnimation();
        z(view);
        super.removeDetachedView(view, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(android.view.View view, android.view.View view2) {
        if (!this.f10800v.f1(this, this.f10747J1, view, view2) && view2 != null) {
            Z0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(android.view.View view, android.graphics.Rect rect, boolean z9) {
        return this.f10800v.v1(this, view, rect, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z9) {
        int size = this.f10804x.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.recyclerview.widget.RecyclerView.r) this.f10804x.get(i9)).c(z9);
        }
        super.requestDisallowInterceptTouchEvent(z9);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f10768a1 != 0 || this.f10772c1) {
            this.f10770b1 = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int j9 = this.f10775e.j();
        for (int i9 = 0; i9 < j9; i9++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i9));
            if (!f02.J()) {
                f02.c();
            }
        }
        this.f10769b.d();
    }

    boolean s0() {
        android.view.accessibility.AccessibilityManager accessibilityManager = this.f10780g1;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void s1(int i9) {
        getScrollingChildHelper().r(i9);
    }

    @Override // android.view.View
    public void scrollBy(int i9, int i10) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar == null) {
            android.util.Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f10772c1) {
            return;
        }
        boolean p9 = oVar.p();
        boolean q9 = this.f10800v.q();
        if (p9 || q9) {
            if (!p9) {
                i9 = 0;
            }
            if (!q9) {
                i10 = 0;
            }
            e1(i9, i10, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i9, int i10) {
        android.util.Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        if (j1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.l lVar) {
        this.f10754Q1 = lVar;
        W.X.o0(this, lVar);
    }

    public void setAdapter(androidx.recyclerview.widget.RecyclerView.g gVar) {
        setLayoutFrozen(false);
        h1(gVar, false, true);
        O0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(androidx.recyclerview.widget.RecyclerView.j jVar) {
        if (jVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z9) {
        if (z9 != this.f10779g) {
            r0();
        }
        this.f10779g = z9;
        super.setClipToPadding(z9);
        if (this.f10766Z0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.k kVar) {
        V.g.g(kVar);
        this.f10791m1 = kVar;
        r0();
    }

    public void setHasFixedSize(boolean z9) {
        this.f10762X0 = z9;
    }

    public void setItemAnimator(androidx.recyclerview.widget.RecyclerView.l lVar) {
        androidx.recyclerview.widget.RecyclerView.l lVar2 = this.f10796r1;
        if (lVar2 != null) {
            lVar2.k();
            this.f10796r1.v(null);
        }
        this.f10796r1 = lVar;
        if (lVar != null) {
            lVar.v(this.f10752O1);
        }
    }

    public void setItemViewCacheSize(int i9) {
        this.f10769b.G(i9);
    }

    @java.lang.Deprecated
    public void setLayoutFrozen(boolean z9) {
        suppressLayout(z9);
    }

    public void setLayoutManager(androidx.recyclerview.widget.RecyclerView.o oVar) {
        if (oVar == this.f10800v) {
            return;
        }
        t1();
        if (this.f10800v != null) {
            androidx.recyclerview.widget.RecyclerView.l lVar = this.f10796r1;
            if (lVar != null) {
                lVar.k();
            }
            this.f10800v.o1(this.f10769b);
            this.f10800v.p1(this.f10769b);
            this.f10769b.c();
            if (this.f10760W0) {
                this.f10800v.F(this, this.f10769b);
            }
            this.f10800v.I1(null);
            this.f10800v = null;
        } else {
            this.f10769b.c();
        }
        this.f10775e.o();
        this.f10800v = oVar;
        if (oVar != null) {
            if (oVar.f10855b != null) {
                throw new java.lang.IllegalArgumentException("LayoutManager " + oVar + " is already attached to a RecyclerView:" + oVar.f10855b.P());
            }
            oVar.I1(this);
            if (this.f10760W0) {
                this.f10800v.E(this);
            }
        }
        this.f10769b.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @java.lang.Deprecated
    public void setLayoutTransition(android.animation.LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new java.lang.IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z9) {
        getScrollingChildHelper().m(z9);
    }

    public void setOnFlingListener(androidx.recyclerview.widget.RecyclerView.q qVar) {
        this.f10738A1 = qVar;
    }

    @java.lang.Deprecated
    public void setOnScrollListener(androidx.recyclerview.widget.RecyclerView.s sVar) {
        this.f10748K1 = sVar;
    }

    public void setPreserveFocusAfterLayout(boolean z9) {
        this.f10743F1 = z9;
    }

    public void setRecycledViewPool(androidx.recyclerview.widget.RecyclerView.t tVar) {
        this.f10769b.E(tVar);
    }

    public void setRecyclerListener(androidx.recyclerview.widget.RecyclerView.v vVar) {
    }

    void setScrollState(int i9) {
        if (i9 == this.f10797s1) {
            return;
        }
        this.f10797s1 = i9;
        if (i9 != 2) {
            u1();
        }
        H(i9);
    }

    public void setScrollingTouchSlop(int i9) {
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(getContext());
        if (i9 != 0) {
            if (i9 == 1) {
                this.f10808z1 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            android.util.Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i9 + "; using default value");
        }
        this.f10808z1 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(androidx.recyclerview.widget.RecyclerView.z zVar) {
        this.f10769b.F(zVar);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i9) {
        return getScrollingChildHelper().o(i9);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z9) {
        if (z9 != this.f10772c1) {
            o("Do not suppressLayout in layout or scroll");
            if (z9) {
                long uptimeMillis = android.os.SystemClock.uptimeMillis();
                onTouchEvent(android.view.MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f10772c1 = true;
                this.f10774d1 = true;
                t1();
                return;
            }
            this.f10772c1 = false;
            if (this.f10770b1 && this.f10800v != null && this.f10789l != null) {
                requestLayout();
            }
            this.f10770b1 = false;
        }
    }

    void t(int i9, int i10) {
        boolean z9;
        android.widget.EdgeEffect edgeEffect = this.f10792n1;
        if (edgeEffect == null || edgeEffect.isFinished() || i9 <= 0) {
            z9 = false;
        } else {
            this.f10792n1.onRelease();
            z9 = this.f10792n1.isFinished();
        }
        android.widget.EdgeEffect edgeEffect2 = this.f10794p1;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i9 < 0) {
            this.f10794p1.onRelease();
            z9 |= this.f10794p1.isFinished();
        }
        android.widget.EdgeEffect edgeEffect3 = this.f10793o1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i10 > 0) {
            this.f10793o1.onRelease();
            z9 |= this.f10793o1.isFinished();
        }
        android.widget.EdgeEffect edgeEffect4 = this.f10795q1;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i10 < 0) {
            this.f10795q1.onRelease();
            z9 |= this.f10795q1.isFinished();
        }
        if (z9) {
            W.X.f0(this);
        }
    }

    public boolean t0() {
        return this.f10788k1 > 0;
    }

    public void t1() {
        setScrollState(0);
        u1();
    }

    void u() {
        if (!this.f10766Z0 || this.f10784i1) {
            R.u.a("RV FullInvalidate");
            B();
            R.u.b();
            return;
        }
        if (this.f10773d.p()) {
            if (!this.f10773d.o(4) || this.f10773d.o(11)) {
                if (this.f10773d.p()) {
                    R.u.a("RV FullInvalidate");
                    B();
                    R.u.b();
                    return;
                }
                return;
            }
            R.u.a("RV PartialInvalidate");
            p1();
            F0();
            this.f10773d.s();
            if (!this.f10770b1) {
                if (m0()) {
                    B();
                } else {
                    this.f10773d.i();
                }
            }
            r1(true);
            G0();
            R.u.b();
        }
    }

    void v0(int i9) {
        if (this.f10800v == null) {
            return;
        }
        setScrollState(2);
        this.f10800v.B1(i9);
        awakenScrollBars();
    }

    void v1(int i9, int i10, java.lang.Object obj) {
        int i11;
        int j9 = this.f10775e.j();
        int i12 = i9 + i10;
        for (int i13 = 0; i13 < j9; i13++) {
            android.view.View i14 = this.f10775e.i(i13);
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(i14);
            if (f02 != null && !f02.J() && (i11 = f02.f10819c) >= i9 && i11 < i12) {
                f02.b(2);
                f02.a(obj);
                ((androidx.recyclerview.widget.RecyclerView.p) i14.getLayoutParams()).f10880c = true;
            }
        }
        this.f10769b.M(i9, i10);
    }

    void w(int i9, int i10) {
        setMeasuredDimension(androidx.recyclerview.widget.RecyclerView.o.s(i9, getPaddingLeft() + getPaddingRight(), W.X.E(this)), androidx.recyclerview.widget.RecyclerView.o.s(i10, getPaddingTop() + getPaddingBottom(), W.X.D(this)));
    }

    void w0() {
        int j9 = this.f10775e.j();
        for (int i9 = 0; i9 < j9; i9++) {
            ((androidx.recyclerview.widget.RecyclerView.p) this.f10775e.i(i9).getLayoutParams()).f10880c = true;
        }
        this.f10769b.s();
    }

    void x0() {
        int j9 = this.f10775e.j();
        for (int i9 = 0; i9 < j9; i9++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = f0(this.f10775e.i(i9));
            if (f02 != null && !f02.J()) {
                f02.b(6);
            }
        }
        w0();
        this.f10769b.t();
    }

    void y(android.view.View view) {
        int size;
        androidx.recyclerview.widget.RecyclerView.B f02 = f0(view);
        D0(view);
        androidx.recyclerview.widget.RecyclerView.g gVar = this.f10789l;
        if (gVar != null && f02 != null) {
            gVar.o(f02);
        }
        if (this.f10782h1 == null || r2.size() - 1 < 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f10782h1.get(size));
        throw null;
    }

    public void y0(int i9) {
        int g9 = this.f10775e.g();
        for (int i10 = 0; i10 < g9; i10++) {
            this.f10775e.f(i10).offsetLeftAndRight(i9);
        }
    }

    void z(android.view.View view) {
        int size;
        androidx.recyclerview.widget.RecyclerView.B f02 = f0(view);
        E0(view);
        androidx.recyclerview.widget.RecyclerView.g gVar = this.f10789l;
        if (gVar != null && f02 != null) {
            gVar.p(f02);
        }
        if (this.f10782h1 == null || r2.size() - 1 < 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f10782h1.get(size));
        throw null;
    }

    public void z0(int i9) {
        int g9 = this.f10775e.g();
        for (int i10 = 0; i10 < g9; i10++) {
            this.f10775e.f(i10).offsetTopAndBottom(i9);
        }
    }

    public RecyclerView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f10767a = new androidx.recyclerview.widget.RecyclerView.w();
        this.f10769b = new androidx.recyclerview.widget.RecyclerView.u();
        this.f10777f = new androidx.recyclerview.widget.q();
        this.f10781h = new androidx.recyclerview.widget.RecyclerView.RunnableC0868a();
        this.f10783i = new android.graphics.Rect();
        this.f10785j = new android.graphics.Rect();
        this.f10787k = new android.graphics.RectF();
        this.f10802w = new java.util.ArrayList();
        this.f10804x = new java.util.ArrayList();
        this.f10768a1 = 0;
        this.f10784i1 = false;
        this.f10786j1 = false;
        this.f10788k1 = 0;
        this.f10790l1 = 0;
        this.f10791m1 = new androidx.recyclerview.widget.RecyclerView.k();
        this.f10796r1 = new androidx.recyclerview.widget.c();
        this.f10797s1 = 0;
        this.f10798t1 = -1;
        this.f10741D1 = Float.MIN_VALUE;
        this.f10742E1 = Float.MIN_VALUE;
        this.f10743F1 = true;
        this.f10744G1 = new androidx.recyclerview.widget.RecyclerView.A();
        this.f10746I1 = f10733d2 ? new androidx.recyclerview.widget.e.b() : null;
        this.f10747J1 = new androidx.recyclerview.widget.RecyclerView.y();
        this.f10750M1 = false;
        this.f10751N1 = false;
        this.f10752O1 = new androidx.recyclerview.widget.RecyclerView.m();
        this.f10753P1 = false;
        this.f10755R1 = new int[2];
        this.f10757T1 = new int[2];
        this.f10758U1 = new int[2];
        this.f10759V1 = new int[2];
        this.f10761W1 = new java.util.ArrayList();
        this.f10763X1 = new androidx.recyclerview.widget.RecyclerView.RunnableC0869b();
        this.f10765Y1 = new androidx.recyclerview.widget.RecyclerView.d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(context);
        this.f10808z1 = viewConfiguration.getScaledTouchSlop();
        this.f10741D1 = W.AbstractC0661a0.f(viewConfiguration, context);
        this.f10742E1 = W.AbstractC0661a0.j(viewConfiguration, context);
        this.f10739B1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10740C1 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f10796r1.v(this.f10752O1);
        n0();
        p0();
        o0();
        if (W.X.A(this) == 0) {
            W.X.x0(this, 1);
        }
        this.f10780g1 = (android.view.accessibility.AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.l(this));
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B0.c.f102f, i9, 0);
        int i10 = android.os.Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            saveAttributeDataForStyleable(context, B0.c.f102f, attributeSet, obtainStyledAttributes, i9, 0);
        }
        java.lang.String string = obtainStyledAttributes.getString(B0.c.f111o);
        if (obtainStyledAttributes.getInt(B0.c.f105i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f10779g = obtainStyledAttributes.getBoolean(B0.c.f104h, true);
        boolean z9 = obtainStyledAttributes.getBoolean(B0.c.f106j, false);
        this.f10764Y0 = z9;
        if (z9) {
            q0((android.graphics.drawable.StateListDrawable) obtainStyledAttributes.getDrawable(B0.c.f109m), obtainStyledAttributes.getDrawable(B0.c.f110n), (android.graphics.drawable.StateListDrawable) obtainStyledAttributes.getDrawable(B0.c.f107k), obtainStyledAttributes.getDrawable(B0.c.f108l));
        }
        obtainStyledAttributes.recycle();
        v(context, string, attributeSet, i9, 0);
        int[] iArr = f10729Z1;
        android.content.res.TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        if (i10 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes2, i9, 0);
        }
        boolean z10 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z10);
    }

    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final android.os.Parcelable.Creator<androidx.recyclerview.widget.RecyclerView.SavedState> CREATOR = new androidx.recyclerview.widget.RecyclerView.SavedState.a();

        /* renamed from: c, reason: collision with root package name */
        android.os.Parcelable f10835c;

        static class a implements android.os.Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.recyclerview.widget.RecyclerView.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.recyclerview.widget.RecyclerView.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.recyclerview.widget.RecyclerView.SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
                return new androidx.recyclerview.widget.RecyclerView.SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public androidx.recyclerview.widget.RecyclerView.SavedState[] newArray(int i9) {
                return new androidx.recyclerview.widget.RecyclerView.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10835c = parcel.readParcelable(classLoader == null ? androidx.recyclerview.widget.RecyclerView.o.class.getClassLoader() : classLoader);
        }

        void l(androidx.recyclerview.widget.RecyclerView.SavedState savedState) {
            this.f10835c = savedState.f10835c;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeParcelable(this.f10835c, 0);
        }

        SavedState(android.os.Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class p extends android.view.ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.RecyclerView.B f10878a;

        /* renamed from: b, reason: collision with root package name */
        final android.graphics.Rect f10879b;

        /* renamed from: c, reason: collision with root package name */
        boolean f10880c;

        /* renamed from: d, reason: collision with root package name */
        boolean f10881d;

        public p(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10879b = new android.graphics.Rect();
            this.f10880c = true;
            this.f10881d = false;
        }

        public int a() {
            return this.f10878a.m();
        }

        public boolean b() {
            return this.f10878a.y();
        }

        public boolean c() {
            return this.f10878a.v();
        }

        public boolean d() {
            return this.f10878a.t();
        }

        public p(int i9, int i10) {
            super(i9, i10);
            this.f10879b = new android.graphics.Rect();
            this.f10880c = true;
            this.f10881d = false;
        }

        public p(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f10879b = new android.graphics.Rect();
            this.f10880c = true;
            this.f10881d = false;
        }

        public p(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f10879b = new android.graphics.Rect();
            this.f10880c = true;
            this.f10881d = false;
        }

        public p(androidx.recyclerview.widget.RecyclerView.p pVar) {
            super((android.view.ViewGroup.LayoutParams) pVar);
            this.f10879b = new android.graphics.Rect();
            this.f10880c = true;
            this.f10881d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        androidx.recyclerview.widget.RecyclerView.o oVar = this.f10800v;
        if (oVar != null) {
            return oVar.K(layoutParams);
        }
        throw new java.lang.IllegalStateException("RecyclerView has no LayoutManager" + P());
    }
}
