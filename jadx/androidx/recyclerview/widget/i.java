package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    protected final RecyclerView.o f8156a;

    /* renamed from: b, reason: collision with root package name */
    private int f8157b;

    /* renamed from: c, reason: collision with root package name */
    final Rect f8158c;

    static class a extends i {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.f8156a.Y(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f8156a.X(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f8156a.W(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.f8156a.V(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f8156a.s0();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f8156a.s0() - this.f8156a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f8156a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f8156a.t0();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f8156a.c0();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f8156a.i0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f8156a.s0() - this.f8156a.i0()) - this.f8156a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.f8156a.r0(view, true, this.f8158c);
            return this.f8158c.right;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.f8156a.r0(view, true, this.f8158c);
            return this.f8158c.left;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i5) {
            this.f8156a.G0(i5);
        }
    }

    static class b extends i {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.f8156a.T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f8156a.W(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f8156a.X(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.f8156a.Z(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f8156a.b0();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f8156a.b0() - this.f8156a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f8156a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f8156a.c0();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f8156a.t0();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f8156a.k0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f8156a.b0() - this.f8156a.k0()) - this.f8156a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.f8156a.r0(view, true, this.f8158c);
            return this.f8158c.bottom;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.f8156a.r0(view, true, this.f8158c);
            return this.f8158c.top;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i5) {
            this.f8156a.H0(i5);
        }
    }

    /* synthetic */ i(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }

    public static i a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static i b(RecyclerView.o oVar, int i5) {
        if (i5 == 0) {
            return a(oVar);
        }
        if (i5 == 1) {
            return c(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static i c(RecyclerView.o oVar) {
        return new b(oVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f8157b) {
            return 0;
        }
        return n() - this.f8157b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i5);

    public void s() {
        this.f8157b = n();
    }

    private i(RecyclerView.o oVar) {
        this.f8157b = Integer.MIN_VALUE;
        this.f8158c = new Rect();
        this.f8156a = oVar;
    }
}
