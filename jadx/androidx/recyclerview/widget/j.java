package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j extends o {

    /* renamed from: d, reason: collision with root package name */
    private i f8159d;

    /* renamed from: e, reason: collision with root package name */
    private i f8160e;

    class a extends g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.x
        protected void o(View view, RecyclerView.y yVar, RecyclerView.x.a aVar) {
            j jVar = j.this;
            int[] c5 = jVar.c(jVar.f8167a.getLayoutManager(), view);
            int i5 = c5[0];
            int i6 = c5[1];
            int w5 = w(Math.max(Math.abs(i5), Math.abs(i6)));
            if (w5 > 0) {
                aVar.d(i5, i6, w5, this.f8148j);
            }
        }

        @Override // androidx.recyclerview.widget.g
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.g
        protected int x(int i5) {
            return Math.min(100, super.x(i5));
        }
    }

    private int l(RecyclerView.o oVar, View view, i iVar) {
        return (iVar.g(view) + (iVar.e(view) / 2)) - (iVar.m() + (iVar.n() / 2));
    }

    private View m(RecyclerView.o oVar, i iVar) {
        int O5 = oVar.O();
        View view = null;
        if (O5 == 0) {
            return null;
        }
        int m5 = iVar.m() + (iVar.n() / 2);
        int i5 = Integer.MAX_VALUE;
        for (int i6 = 0; i6 < O5; i6++) {
            View N5 = oVar.N(i6);
            int abs = Math.abs((iVar.g(N5) + (iVar.e(N5) / 2)) - m5);
            if (abs < i5) {
                view = N5;
                i5 = abs;
            }
        }
        return view;
    }

    private i n(RecyclerView.o oVar) {
        i iVar = this.f8160e;
        if (iVar == null || iVar.f8156a != oVar) {
            this.f8160e = i.a(oVar);
        }
        return this.f8160e;
    }

    private i o(RecyclerView.o oVar) {
        if (oVar.q()) {
            return p(oVar);
        }
        if (oVar.p()) {
            return n(oVar);
        }
        return null;
    }

    private i p(RecyclerView.o oVar) {
        i iVar = this.f8159d;
        if (iVar == null || iVar.f8156a != oVar) {
            this.f8159d = i.c(oVar);
        }
        return this.f8159d;
    }

    private boolean q(RecyclerView.o oVar, int i5, int i6) {
        return oVar.p() ? i5 > 0 : i6 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean r(RecyclerView.o oVar) {
        PointF c5;
        int e5 = oVar.e();
        if (!(oVar instanceof RecyclerView.x.b) || (c5 = ((RecyclerView.x.b) oVar).c(e5 - 1)) == null) {
            return false;
        }
        return c5.x < 0.0f || c5.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.o
    public int[] c(RecyclerView.o oVar, View view) {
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
    protected g e(RecyclerView.o oVar) {
        if (oVar instanceof RecyclerView.x.b) {
            return new a(this.f8167a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public View g(RecyclerView.o oVar) {
        if (oVar.q()) {
            return m(oVar, p(oVar));
        }
        if (oVar.p()) {
            return m(oVar, n(oVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public int h(RecyclerView.o oVar, int i5, int i6) {
        i o5;
        int e5 = oVar.e();
        if (e5 == 0 || (o5 = o(oVar)) == null) {
            return -1;
        }
        int O5 = oVar.O();
        View view = null;
        View view2 = null;
        int i7 = Integer.MIN_VALUE;
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < O5; i9++) {
            View N5 = oVar.N(i9);
            if (N5 != null) {
                int l5 = l(oVar, N5, o5);
                if (l5 <= 0 && l5 > i7) {
                    view2 = N5;
                    i7 = l5;
                }
                if (l5 >= 0 && l5 < i8) {
                    view = N5;
                    i8 = l5;
                }
            }
        }
        boolean q5 = q(oVar, i5, i6);
        if (q5 && view != null) {
            return oVar.l0(view);
        }
        if (!q5 && view2 != null) {
            return oVar.l0(view2);
        }
        if (q5) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int l02 = oVar.l0(view) + (r(oVar) == q5 ? -1 : 1);
        if (l02 < 0 || l02 >= e5) {
            return -1;
        }
        return l02;
    }
}
