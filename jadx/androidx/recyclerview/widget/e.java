package androidx.recyclerview.widget;

import R.u;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    static final ThreadLocal f8123e = new ThreadLocal();

    /* renamed from: f, reason: collision with root package name */
    static Comparator f8124f = new a();

    /* renamed from: b, reason: collision with root package name */
    long f8126b;

    /* renamed from: c, reason: collision with root package name */
    long f8127c;

    /* renamed from: a, reason: collision with root package name */
    ArrayList f8125a = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private ArrayList f8128d = new ArrayList();

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f8136d;
            if ((recyclerView == null) != (cVar2.f8136d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z5 = cVar.f8133a;
            if (z5 != cVar2.f8133a) {
                return z5 ? -1 : 1;
            }
            int i5 = cVar2.f8134b - cVar.f8134b;
            if (i5 != 0) {
                return i5;
            }
            int i6 = cVar.f8135c - cVar2.f8135c;
            if (i6 != 0) {
                return i6;
            }
            return 0;
        }
    }

    static class b implements RecyclerView.o.c {

        /* renamed from: a, reason: collision with root package name */
        int f8129a;

        /* renamed from: b, reason: collision with root package name */
        int f8130b;

        /* renamed from: c, reason: collision with root package name */
        int[] f8131c;

        /* renamed from: d, reason: collision with root package name */
        int f8132d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i5, int i6) {
            if (i5 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i6 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i7 = this.f8132d;
            int i8 = i7 * 2;
            int[] iArr = this.f8131c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f8131c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i8 >= iArr.length) {
                int[] iArr3 = new int[i7 * 4];
                this.f8131c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f8131c;
            iArr4[i8] = i5;
            iArr4[i8 + 1] = i6;
            this.f8132d++;
        }

        void b() {
            int[] iArr = this.f8131c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f8132d = 0;
        }

        void c(RecyclerView recyclerView, boolean z5) {
            this.f8132d = 0;
            int[] iArr = this.f8131c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.f7834v;
            if (recyclerView.f7823l == null || oVar == null || !oVar.y0()) {
                return;
            }
            if (z5) {
                if (!recyclerView.f7807d.p()) {
                    oVar.u(recyclerView.f7823l.c(), this);
                }
            } else if (!recyclerView.l0()) {
                oVar.t(this.f8129a, this.f8130b, recyclerView.f7781J1, this);
            }
            int i5 = this.f8132d;
            if (i5 > oVar.f7900m) {
                oVar.f7900m = i5;
                oVar.f7901n = z5;
                recyclerView.f7803b.K();
            }
        }

        boolean d(int i5) {
            if (this.f8131c != null) {
                int i6 = this.f8132d * 2;
                for (int i7 = 0; i7 < i6; i7 += 2) {
                    if (this.f8131c[i7] == i5) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i5, int i6) {
            this.f8129a = i5;
            this.f8130b = i6;
        }
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f8133a;

        /* renamed from: b, reason: collision with root package name */
        public int f8134b;

        /* renamed from: c, reason: collision with root package name */
        public int f8135c;

        /* renamed from: d, reason: collision with root package name */
        public RecyclerView f8136d;

        /* renamed from: e, reason: collision with root package name */
        public int f8137e;

        c() {
        }

        public void a() {
            this.f8133a = false;
            this.f8134b = 0;
            this.f8135c = 0;
            this.f8136d = null;
            this.f8137e = 0;
        }
    }

    e() {
    }

    private void b() {
        c cVar;
        int size = this.f8125a.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView = (RecyclerView) this.f8125a.get(i6);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f7780I1.c(recyclerView, false);
                i5 += recyclerView.f7780I1.f8132d;
            }
        }
        this.f8128d.ensureCapacity(i5);
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f8125a.get(i8);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f7780I1;
                int abs = Math.abs(bVar.f8129a) + Math.abs(bVar.f8130b);
                for (int i9 = 0; i9 < bVar.f8132d * 2; i9 += 2) {
                    if (i7 >= this.f8128d.size()) {
                        cVar = new c();
                        this.f8128d.add(cVar);
                    } else {
                        cVar = (c) this.f8128d.get(i7);
                    }
                    int[] iArr = bVar.f8131c;
                    int i10 = iArr[i9 + 1];
                    cVar.f8133a = i10 <= abs;
                    cVar.f8134b = abs;
                    cVar.f8135c = i10;
                    cVar.f8136d = recyclerView2;
                    cVar.f8137e = iArr[i9];
                    i7++;
                }
            }
        }
        Collections.sort(this.f8128d, f8124f);
    }

    private void c(c cVar, long j5) {
        RecyclerView.B i5 = i(cVar.f8136d, cVar.f8137e, cVar.f8133a ? Long.MAX_VALUE : j5);
        if (i5 == null || i5.f7852b == null || !i5.s() || i5.t()) {
            return;
        }
        h((RecyclerView) i5.f7852b.get(), j5);
    }

    private void d(long j5) {
        for (int i5 = 0; i5 < this.f8128d.size(); i5++) {
            c cVar = (c) this.f8128d.get(i5);
            if (cVar.f8136d == null) {
                return;
            }
            c(cVar, j5);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i5) {
        int j5 = recyclerView.f7809e.j();
        for (int i6 = 0; i6 < j5; i6++) {
            RecyclerView.B f02 = RecyclerView.f0(recyclerView.f7809e.i(i6));
            if (f02.f7853c == i5 && !f02.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j5) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f7818i1 && recyclerView.f7809e.j() != 0) {
            recyclerView.T0();
        }
        b bVar = recyclerView.f7780I1;
        bVar.c(recyclerView, true);
        if (bVar.f8132d != 0) {
            try {
                u.a("RV Nested Prefetch");
                recyclerView.f7781J1.f(recyclerView.f7823l);
                for (int i5 = 0; i5 < bVar.f8132d * 2; i5 += 2) {
                    i(recyclerView, bVar.f8131c[i5], j5);
                }
            } finally {
                u.b();
            }
        }
    }

    private RecyclerView.B i(RecyclerView recyclerView, int i5, long j5) {
        if (e(recyclerView, i5)) {
            return null;
        }
        RecyclerView.u uVar = recyclerView.f7803b;
        try {
            recyclerView.F0();
            RecyclerView.B I5 = uVar.I(i5, false, j5);
            if (I5 != null) {
                if (!I5.s() || I5.t()) {
                    uVar.a(I5, false);
                } else {
                    uVar.B(I5.f7851a);
                }
            }
            recyclerView.H0(false);
            return I5;
        } catch (Throwable th) {
            recyclerView.H0(false);
            throw th;
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f8125a.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i5, int i6) {
        if (recyclerView.isAttachedToWindow() && this.f8126b == 0) {
            this.f8126b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f7780I1.e(i5, i6);
    }

    void g(long j5) {
        b();
        d(j5);
    }

    public void j(RecyclerView recyclerView) {
        this.f8125a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            u.a("RV Prefetch");
            if (!this.f8125a.isEmpty()) {
                int size = this.f8125a.size();
                long j5 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    RecyclerView recyclerView = (RecyclerView) this.f8125a.get(i5);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j5 = Math.max(recyclerView.getDrawingTime(), j5);
                    }
                }
                if (j5 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j5) + this.f8127c);
                }
            }
        } finally {
            this.f8126b = 0L;
            u.b();
        }
    }
}
