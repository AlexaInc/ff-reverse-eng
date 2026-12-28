package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j extends androidx.recyclerview.widget.o {

    /* renamed from: d, reason: collision with root package name */
    private androidx.recyclerview.widget.i f11125d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.recyclerview.widget.i f11126e;

    class a extends androidx.recyclerview.widget.g {
        a(android.content.Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.x
        protected void o(android.view.View view, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.x.a aVar) {
            androidx.recyclerview.widget.j jVar = androidx.recyclerview.widget.j.this;
            int[] c9 = jVar.c(jVar.f11133a.getLayoutManager(), view);
            int i9 = c9[0];
            int i10 = c9[1];
            int w9 = w(java.lang.Math.max(java.lang.Math.abs(i9), java.lang.Math.abs(i10)));
            if (w9 > 0) {
                aVar.d(i9, i10, w9, this.f11114j);
            }
        }

        @Override // androidx.recyclerview.widget.g
        protected float v(android.util.DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.g
        protected int x(int i9) {
            return java.lang.Math.min(100, super.x(i9));
        }
    }

    private int l(androidx.recyclerview.widget.RecyclerView.o oVar, android.view.View view, androidx.recyclerview.widget.i iVar) {
        return (iVar.g(view) + (iVar.e(view) / 2)) - (iVar.m() + (iVar.n() / 2));
    }

    private android.view.View m(androidx.recyclerview.widget.RecyclerView.o oVar, androidx.recyclerview.widget.i iVar) {
        int O9 = oVar.O();
        android.view.View view = null;
        if (O9 == 0) {
            return null;
        }
        int m9 = iVar.m() + (iVar.n() / 2);
        int i9 = com.google.protobuf.Reader.READ_DONE;
        for (int i10 = 0; i10 < O9; i10++) {
            android.view.View N9 = oVar.N(i10);
            int abs = java.lang.Math.abs((iVar.g(N9) + (iVar.e(N9) / 2)) - m9);
            if (abs < i9) {
                view = N9;
                i9 = abs;
            }
        }
        return view;
    }

    private androidx.recyclerview.widget.i n(androidx.recyclerview.widget.RecyclerView.o oVar) {
        androidx.recyclerview.widget.i iVar = this.f11126e;
        if (iVar == null || iVar.f11122a != oVar) {
            this.f11126e = androidx.recyclerview.widget.i.a(oVar);
        }
        return this.f11126e;
    }

    private androidx.recyclerview.widget.i o(androidx.recyclerview.widget.RecyclerView.o oVar) {
        if (oVar.q()) {
            return p(oVar);
        }
        if (oVar.p()) {
            return n(oVar);
        }
        return null;
    }

    private androidx.recyclerview.widget.i p(androidx.recyclerview.widget.RecyclerView.o oVar) {
        androidx.recyclerview.widget.i iVar = this.f11125d;
        if (iVar == null || iVar.f11122a != oVar) {
            this.f11125d = androidx.recyclerview.widget.i.c(oVar);
        }
        return this.f11125d;
    }

    private boolean q(androidx.recyclerview.widget.RecyclerView.o oVar, int i9, int i10) {
        return oVar.p() ? i9 > 0 : i10 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean r(androidx.recyclerview.widget.RecyclerView.o oVar) {
        android.graphics.PointF c9;
        int e9 = oVar.e();
        if (!(oVar instanceof androidx.recyclerview.widget.RecyclerView.x.b) || (c9 = ((androidx.recyclerview.widget.RecyclerView.x.b) oVar).c(e9 - 1)) == null) {
            return false;
        }
        return c9.x < 0.0f || c9.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.o
    public int[] c(androidx.recyclerview.widget.RecyclerView.o oVar, android.view.View view) {
        int[] iArr = new int[2];
        if (oVar.p()) {
            iArr[0] = l(oVar, view, n(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.q()) {
            iArr[1] = l(oVar, view, p(oVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.o
    protected androidx.recyclerview.widget.g e(androidx.recyclerview.widget.RecyclerView.o oVar) {
        if (oVar instanceof androidx.recyclerview.widget.RecyclerView.x.b) {
            return new androidx.recyclerview.widget.j.a(this.f11133a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public android.view.View g(androidx.recyclerview.widget.RecyclerView.o oVar) {
        if (oVar.q()) {
            return m(oVar, p(oVar));
        }
        if (oVar.p()) {
            return m(oVar, n(oVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public int h(androidx.recyclerview.widget.RecyclerView.o oVar, int i9, int i10) {
        androidx.recyclerview.widget.i o9;
        int e9 = oVar.e();
        if (e9 == 0 || (o9 = o(oVar)) == null) {
            return -1;
        }
        int O9 = oVar.O();
        android.view.View view = null;
        android.view.View view2 = null;
        int i11 = Integer.MIN_VALUE;
        int i12 = com.google.protobuf.Reader.READ_DONE;
        for (int i13 = 0; i13 < O9; i13++) {
            android.view.View N9 = oVar.N(i13);
            if (N9 != null) {
                int l9 = l(oVar, N9, o9);
                if (l9 <= 0 && l9 > i11) {
                    view2 = N9;
                    i11 = l9;
                }
                if (l9 >= 0 && l9 < i12) {
                    view = N9;
                    i12 = l9;
                }
            }
        }
        boolean q9 = q(oVar, i9, i10);
        if (q9 && view != null) {
            return oVar.l0(view);
        }
        if (!q9 && view2 != null) {
            return oVar.l0(view2);
        }
        if (q9) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int l02 = oVar.l0(view) + (r(oVar) == q9 ? -1 : 1);
        if (l02 < 0 || l02 >= e9) {
            return -1;
        }
        return l02;
    }
}
