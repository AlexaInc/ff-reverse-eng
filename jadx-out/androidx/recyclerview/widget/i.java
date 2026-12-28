package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    protected final androidx.recyclerview.widget.RecyclerView.o f11122a;

    /* renamed from: b, reason: collision with root package name */
    private int f11123b;

    /* renamed from: c, reason: collision with root package name */
    final android.graphics.Rect f11124c;

    static class a extends androidx.recyclerview.widget.i {
        a(androidx.recyclerview.widget.RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(android.view.View view) {
            return this.f11122a.Y(view) + ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            return this.f11122a.X(view) + ((android.view.ViewGroup.MarginLayoutParams) pVar).leftMargin + ((android.view.ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            return this.f11122a.W(view) + ((android.view.ViewGroup.MarginLayoutParams) pVar).topMargin + ((android.view.ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(android.view.View view) {
            return this.f11122a.V(view) - ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f11122a.s0();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f11122a.s0() - this.f11122a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f11122a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f11122a.t0();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f11122a.c0();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f11122a.i0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f11122a.s0() - this.f11122a.i0()) - this.f11122a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(android.view.View view) {
            this.f11122a.r0(view, true, this.f11124c);
            return this.f11124c.right;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(android.view.View view) {
            this.f11122a.r0(view, true, this.f11124c);
            return this.f11124c.left;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i9) {
            this.f11122a.G0(i9);
        }
    }

    static class b extends androidx.recyclerview.widget.i {
        b(androidx.recyclerview.widget.RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(android.view.View view) {
            return this.f11122a.T(view) + ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            return this.f11122a.W(view) + ((android.view.ViewGroup.MarginLayoutParams) pVar).topMargin + ((android.view.ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(android.view.View view) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            return this.f11122a.X(view) + ((android.view.ViewGroup.MarginLayoutParams) pVar).leftMargin + ((android.view.ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(android.view.View view) {
            return this.f11122a.Z(view) - ((android.view.ViewGroup.MarginLayoutParams) ((androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f11122a.b0();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f11122a.b0() - this.f11122a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f11122a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f11122a.c0();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f11122a.t0();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f11122a.k0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f11122a.b0() - this.f11122a.k0()) - this.f11122a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(android.view.View view) {
            this.f11122a.r0(view, true, this.f11124c);
            return this.f11124c.bottom;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(android.view.View view) {
            this.f11122a.r0(view, true, this.f11124c);
            return this.f11124c.top;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i9) {
            this.f11122a.H0(i9);
        }
    }

    /* synthetic */ i(androidx.recyclerview.widget.RecyclerView.o oVar, androidx.recyclerview.widget.i.a aVar) {
        this(oVar);
    }

    public static androidx.recyclerview.widget.i a(androidx.recyclerview.widget.RecyclerView.o oVar) {
        return new androidx.recyclerview.widget.i.a(oVar);
    }

    public static androidx.recyclerview.widget.i b(androidx.recyclerview.widget.RecyclerView.o oVar, int i9) {
        if (i9 == 0) {
            return a(oVar);
        }
        if (i9 == 1) {
            return c(oVar);
        }
        throw new java.lang.IllegalArgumentException("invalid orientation");
    }

    public static androidx.recyclerview.widget.i c(androidx.recyclerview.widget.RecyclerView.o oVar) {
        return new androidx.recyclerview.widget.i.b(oVar);
    }

    public abstract int d(android.view.View view);

    public abstract int e(android.view.View view);

    public abstract int f(android.view.View view);

    public abstract int g(android.view.View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f11123b) {
            return 0;
        }
        return n() - this.f11123b;
    }

    public abstract int p(android.view.View view);

    public abstract int q(android.view.View view);

    public abstract void r(int i9);

    public void s() {
        this.f11123b = n();
    }

    private i(androidx.recyclerview.widget.RecyclerView.o oVar) {
        this.f11123b = Integer.MIN_VALUE;
        this.f11124c = new android.graphics.Rect();
        this.f11122a = oVar;
    }
}
