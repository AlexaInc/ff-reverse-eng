package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class o extends RecyclerView.q {

    /* renamed from: a, reason: collision with root package name */
    RecyclerView f8167a;

    /* renamed from: b, reason: collision with root package name */
    private Scroller f8168b;

    /* renamed from: c, reason: collision with root package name */
    private final RecyclerView.s f8169c = new a();

    class a extends RecyclerView.s {

        /* renamed from: a, reason: collision with root package name */
        boolean f8170a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, int i5) {
            super.a(recyclerView, i5);
            if (i5 == 0 && this.f8170a) {
                this.f8170a = false;
                o.this.k();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(RecyclerView recyclerView, int i5, int i6) {
            if (i5 == 0 && i6 == 0) {
                return;
            }
            this.f8170a = true;
        }
    }

    private void f() {
        this.f8167a.X0(this.f8169c);
        this.f8167a.setOnFlingListener(null);
    }

    private void i() {
        if (this.f8167a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f8167a.k(this.f8169c);
        this.f8167a.setOnFlingListener(this);
    }

    private boolean j(RecyclerView.o oVar, int i5, int i6) {
        RecyclerView.x d5;
        int h5;
        if (!(oVar instanceof RecyclerView.x.b) || (d5 = d(oVar)) == null || (h5 = h(oVar, i5, i6)) == -1) {
            return false;
        }
        d5.p(h5);
        oVar.N1(d5);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean a(int i5, int i6) {
        RecyclerView.o layoutManager = this.f8167a.getLayoutManager();
        if (layoutManager == null || this.f8167a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f8167a.getMinFlingVelocity();
        return (Math.abs(i6) > minFlingVelocity || Math.abs(i5) > minFlingVelocity) && j(layoutManager, i5, i6);
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f8167a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            f();
        }
        this.f8167a = recyclerView;
        if (recyclerView != null) {
            i();
            this.f8168b = new Scroller(this.f8167a.getContext(), new DecelerateInterpolator());
            k();
        }
    }

    public abstract int[] c(RecyclerView.o oVar, View view);

    protected RecyclerView.x d(RecyclerView.o oVar) {
        return e(oVar);
    }

    protected abstract g e(RecyclerView.o oVar);

    public abstract View g(RecyclerView.o oVar);

    public abstract int h(RecyclerView.o oVar, int i5, int i6);

    void k() {
        RecyclerView.o layoutManager;
        View g5;
        RecyclerView recyclerView = this.f8167a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (g5 = g(layoutManager)) == null) {
            return;
        }
        int[] c5 = c(layoutManager, g5);
        int i5 = c5[0];
        if (i5 == 0 && c5[1] == 0) {
            return;
        }
        this.f8167a.k1(i5, c5[1]);
    }
}
