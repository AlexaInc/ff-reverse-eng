package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
final class e implements java.lang.Runnable {

    /* renamed from: e, reason: collision with root package name */
    static final java.lang.ThreadLocal f11089e = new java.lang.ThreadLocal();

    /* renamed from: f, reason: collision with root package name */
    static java.util.Comparator f11090f = new androidx.recyclerview.widget.e.a();

    /* renamed from: b, reason: collision with root package name */
    long f11092b;

    /* renamed from: c, reason: collision with root package name */
    long f11093c;

    /* renamed from: a, reason: collision with root package name */
    java.util.ArrayList f11091a = new java.util.ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private java.util.ArrayList f11094d = new java.util.ArrayList();

    static class a implements java.util.Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.recyclerview.widget.e.c cVar, androidx.recyclerview.widget.e.c cVar2) {
            androidx.recyclerview.widget.RecyclerView recyclerView = cVar.f11102d;
            if ((recyclerView == null) != (cVar2.f11102d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z9 = cVar.f11099a;
            if (z9 != cVar2.f11099a) {
                return z9 ? -1 : 1;
            }
            int i9 = cVar2.f11100b - cVar.f11100b;
            if (i9 != 0) {
                return i9;
            }
            int i10 = cVar.f11101c - cVar2.f11101c;
            if (i10 != 0) {
                return i10;
            }
            return 0;
        }
    }

    static class b implements androidx.recyclerview.widget.RecyclerView.o.c {

        /* renamed from: a, reason: collision with root package name */
        int f11095a;

        /* renamed from: b, reason: collision with root package name */
        int f11096b;

        /* renamed from: c, reason: collision with root package name */
        int[] f11097c;

        /* renamed from: d, reason: collision with root package name */
        int f11098d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i9, int i10) {
            if (i9 < 0) {
                throw new java.lang.IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i10 < 0) {
                throw new java.lang.IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i11 = this.f11098d;
            int i12 = i11 * 2;
            int[] iArr = this.f11097c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f11097c = iArr2;
                java.util.Arrays.fill(iArr2, -1);
            } else if (i12 >= iArr.length) {
                int[] iArr3 = new int[i11 * 4];
                this.f11097c = iArr3;
                java.lang.System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f11097c;
            iArr4[i12] = i9;
            iArr4[i12 + 1] = i10;
            this.f11098d++;
        }

        void b() {
            int[] iArr = this.f11097c;
            if (iArr != null) {
                java.util.Arrays.fill(iArr, -1);
            }
            this.f11098d = 0;
        }

        void c(androidx.recyclerview.widget.RecyclerView recyclerView, boolean z9) {
            this.f11098d = 0;
            int[] iArr = this.f11097c;
            if (iArr != null) {
                java.util.Arrays.fill(iArr, -1);
            }
            androidx.recyclerview.widget.RecyclerView.o oVar = recyclerView.f10800v;
            if (recyclerView.f10789l == null || oVar == null || !oVar.y0()) {
                return;
            }
            if (z9) {
                if (!recyclerView.f10773d.p()) {
                    oVar.u(recyclerView.f10789l.c(), this);
                }
            } else if (!recyclerView.l0()) {
                oVar.t(this.f11095a, this.f11096b, recyclerView.f10747J1, this);
            }
            int i9 = this.f11098d;
            if (i9 > oVar.f10866m) {
                oVar.f10866m = i9;
                oVar.f10867n = z9;
                recyclerView.f10769b.K();
            }
        }

        boolean d(int i9) {
            if (this.f11097c != null) {
                int i10 = this.f11098d * 2;
                for (int i11 = 0; i11 < i10; i11 += 2) {
                    if (this.f11097c[i11] == i9) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i9, int i10) {
            this.f11095a = i9;
            this.f11096b = i10;
        }
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f11099a;

        /* renamed from: b, reason: collision with root package name */
        public int f11100b;

        /* renamed from: c, reason: collision with root package name */
        public int f11101c;

        /* renamed from: d, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView f11102d;

        /* renamed from: e, reason: collision with root package name */
        public int f11103e;

        c() {
        }

        public void a() {
            this.f11099a = false;
            this.f11100b = 0;
            this.f11101c = 0;
            this.f11102d = null;
            this.f11103e = 0;
        }
    }

    e() {
    }

    private void b() {
        androidx.recyclerview.widget.e.c cVar;
        int size = this.f11091a.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) this.f11091a.get(i10);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f10746I1.c(recyclerView, false);
                i9 += recyclerView.f10746I1.f11098d;
            }
        }
        this.f11094d.ensureCapacity(i9);
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.recyclerview.widget.RecyclerView recyclerView2 = (androidx.recyclerview.widget.RecyclerView) this.f11091a.get(i12);
            if (recyclerView2.getWindowVisibility() == 0) {
                androidx.recyclerview.widget.e.b bVar = recyclerView2.f10746I1;
                int abs = java.lang.Math.abs(bVar.f11095a) + java.lang.Math.abs(bVar.f11096b);
                for (int i13 = 0; i13 < bVar.f11098d * 2; i13 += 2) {
                    if (i11 >= this.f11094d.size()) {
                        cVar = new androidx.recyclerview.widget.e.c();
                        this.f11094d.add(cVar);
                    } else {
                        cVar = (androidx.recyclerview.widget.e.c) this.f11094d.get(i11);
                    }
                    int[] iArr = bVar.f11097c;
                    int i14 = iArr[i13 + 1];
                    cVar.f11099a = i14 <= abs;
                    cVar.f11100b = abs;
                    cVar.f11101c = i14;
                    cVar.f11102d = recyclerView2;
                    cVar.f11103e = iArr[i13];
                    i11++;
                }
            }
        }
        java.util.Collections.sort(this.f11094d, f11090f);
    }

    private void c(androidx.recyclerview.widget.e.c cVar, long j9) {
        androidx.recyclerview.widget.RecyclerView.B i9 = i(cVar.f11102d, cVar.f11103e, cVar.f11099a ? Long.MAX_VALUE : j9);
        if (i9 == null || i9.f10818b == null || !i9.s() || i9.t()) {
            return;
        }
        h((androidx.recyclerview.widget.RecyclerView) i9.f10818b.get(), j9);
    }

    private void d(long j9) {
        for (int i9 = 0; i9 < this.f11094d.size(); i9++) {
            androidx.recyclerview.widget.e.c cVar = (androidx.recyclerview.widget.e.c) this.f11094d.get(i9);
            if (cVar.f11102d == null) {
                return;
            }
            c(cVar, j9);
            cVar.a();
        }
    }

    static boolean e(androidx.recyclerview.widget.RecyclerView recyclerView, int i9) {
        int j9 = recyclerView.f10775e.j();
        for (int i10 = 0; i10 < j9; i10++) {
            androidx.recyclerview.widget.RecyclerView.B f02 = androidx.recyclerview.widget.RecyclerView.f0(recyclerView.f10775e.i(i10));
            if (f02.f10819c == i9 && !f02.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(androidx.recyclerview.widget.RecyclerView recyclerView, long j9) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f10784i1 && recyclerView.f10775e.j() != 0) {
            recyclerView.T0();
        }
        androidx.recyclerview.widget.e.b bVar = recyclerView.f10746I1;
        bVar.c(recyclerView, true);
        if (bVar.f11098d != 0) {
            try {
                R.u.a("RV Nested Prefetch");
                recyclerView.f10747J1.f(recyclerView.f10789l);
                for (int i9 = 0; i9 < bVar.f11098d * 2; i9 += 2) {
                    i(recyclerView, bVar.f11097c[i9], j9);
                }
            } finally {
                R.u.b();
            }
        }
    }

    private androidx.recyclerview.widget.RecyclerView.B i(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, long j9) {
        if (e(recyclerView, i9)) {
            return null;
        }
        androidx.recyclerview.widget.RecyclerView.u uVar = recyclerView.f10769b;
        try {
            recyclerView.F0();
            androidx.recyclerview.widget.RecyclerView.B I9 = uVar.I(i9, false, j9);
            if (I9 != null) {
                if (!I9.s() || I9.t()) {
                    uVar.a(I9, false);
                } else {
                    uVar.B(I9.f10817a);
                }
            }
            recyclerView.H0(false);
            return I9;
        } catch (java.lang.Throwable th) {
            recyclerView.H0(false);
            throw th;
        }
    }

    public void a(androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.f11091a.add(recyclerView);
    }

    void f(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10) {
        if (recyclerView.isAttachedToWindow() && this.f11092b == 0) {
            this.f11092b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f10746I1.e(i9, i10);
    }

    void g(long j9) {
        b();
        d(j9);
    }

    public void j(androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.f11091a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            R.u.a("RV Prefetch");
            if (!this.f11091a.isEmpty()) {
                int size = this.f11091a.size();
                long j9 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) this.f11091a.get(i9);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j9 = java.lang.Math.max(recyclerView.getDrawingTime(), j9);
                    }
                }
                if (j9 != 0) {
                    g(java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(j9) + this.f11093c);
                }
            }
        } finally {
            this.f11092b = 0L;
            R.u.b();
        }
    }
}
