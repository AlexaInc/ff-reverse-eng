package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class o extends androidx.recyclerview.widget.RecyclerView.q {

    /* renamed from: a, reason: collision with root package name */
    androidx.recyclerview.widget.RecyclerView f11133a;

    /* renamed from: b, reason: collision with root package name */
    private android.widget.Scroller f11134b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.recyclerview.widget.RecyclerView.s f11135c = new androidx.recyclerview.widget.o.a();

    class a extends androidx.recyclerview.widget.RecyclerView.s {

        /* renamed from: a, reason: collision with root package name */
        boolean f11136a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(androidx.recyclerview.widget.RecyclerView recyclerView, int i9) {
            super.a(recyclerView, i9);
            if (i9 == 0 && this.f11136a) {
                this.f11136a = false;
                androidx.recyclerview.widget.o.this.k();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(androidx.recyclerview.widget.RecyclerView recyclerView, int i9, int i10) {
            if (i9 == 0 && i10 == 0) {
                return;
            }
            this.f11136a = true;
        }
    }

    private void f() {
        this.f11133a.X0(this.f11135c);
        this.f11133a.setOnFlingListener(null);
    }

    private void i() {
        if (this.f11133a.getOnFlingListener() != null) {
            throw new java.lang.IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f11133a.k(this.f11135c);
        this.f11133a.setOnFlingListener(this);
    }

    private boolean j(androidx.recyclerview.widget.RecyclerView.o oVar, int i9, int i10) {
        androidx.recyclerview.widget.RecyclerView.x d9;
        int h9;
        if (!(oVar instanceof androidx.recyclerview.widget.RecyclerView.x.b) || (d9 = d(oVar)) == null || (h9 = h(oVar, i9, i10)) == -1) {
            return false;
        }
        d9.p(h9);
        oVar.N1(d9);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean a(int i9, int i10) {
        androidx.recyclerview.widget.RecyclerView.o layoutManager = this.f11133a.getLayoutManager();
        if (layoutManager == null || this.f11133a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f11133a.getMinFlingVelocity();
        return (java.lang.Math.abs(i10) > minFlingVelocity || java.lang.Math.abs(i9) > minFlingVelocity) && j(layoutManager, i9, i10);
    }

    public void b(androidx.recyclerview.widget.RecyclerView recyclerView) {
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.f11133a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            f();
        }
        this.f11133a = recyclerView;
        if (recyclerView != null) {
            i();
            this.f11134b = new android.widget.Scroller(this.f11133a.getContext(), new android.view.animation.DecelerateInterpolator());
            k();
        }
    }

    public abstract int[] c(androidx.recyclerview.widget.RecyclerView.o oVar, android.view.View view);

    protected androidx.recyclerview.widget.RecyclerView.x d(androidx.recyclerview.widget.RecyclerView.o oVar) {
        return e(oVar);
    }

    protected abstract androidx.recyclerview.widget.g e(androidx.recyclerview.widget.RecyclerView.o oVar);

    public abstract android.view.View g(androidx.recyclerview.widget.RecyclerView.o oVar);

    public abstract int h(androidx.recyclerview.widget.RecyclerView.o oVar, int i9, int i10);

    void k() {
        androidx.recyclerview.widget.RecyclerView.o layoutManager;
        android.view.View g9;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.f11133a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (g9 = g(layoutManager)) == null) {
            return;
        }
        int[] c9 = c(layoutManager, g9);
        int i9 = c9[0];
        if (i9 == 0 && c9[1] == 0) {
            return;
        }
        this.f11133a.k1(i9, c9[1]);
    }
}
