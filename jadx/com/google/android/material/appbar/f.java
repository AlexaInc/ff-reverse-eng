package com.google.android.material.appbar;

import W.AbstractC0387s;
import W.C0398x0;
import W.X;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class f extends g {

    /* renamed from: d, reason: collision with root package name */
    final Rect f16925d;

    /* renamed from: e, reason: collision with root package name */
    final Rect f16926e;

    /* renamed from: f, reason: collision with root package name */
    private int f16927f;

    /* renamed from: g, reason: collision with root package name */
    private int f16928g;

    public f() {
        this.f16925d = new Rect();
        this.f16926e = new Rect();
        this.f16927f = 0;
    }

    private static int N(int i5) {
        if (i5 == 0) {
            return 8388659;
        }
        return i5;
    }

    @Override // com.google.android.material.appbar.g
    protected void F(CoordinatorLayout coordinatorLayout, View view, int i5) {
        View H5 = H(coordinatorLayout.r(view));
        if (H5 == null) {
            super.F(coordinatorLayout, view, i5);
            this.f16927f = 0;
            return;
        }
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        Rect rect = this.f16925d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, H5.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((coordinatorLayout.getHeight() + H5.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        C0398x0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && X.z(coordinatorLayout) && !X.z(view)) {
            rect.left += lastWindowInsets.i();
            rect.right -= lastWindowInsets.j();
        }
        Rect rect2 = this.f16926e;
        AbstractC0387s.a(N(fVar.f6063c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i5);
        int I5 = I(H5);
        view.layout(rect2.left, rect2.top - I5, rect2.right, rect2.bottom - I5);
        this.f16927f = rect2.top - H5.getBottom();
    }

    abstract View H(List list);

    final int I(View view) {
        if (this.f16928g == 0) {
            return 0;
        }
        float J5 = J(view);
        int i5 = this.f16928g;
        return P.a.b((int) (J5 * i5), 0, i5);
    }

    abstract float J(View view);

    public final int K() {
        return this.f16928g;
    }

    int L(View view) {
        return view.getMeasuredHeight();
    }

    final int M() {
        return this.f16927f;
    }

    public final void O(int i5) {
        this.f16928g = i5;
    }

    protected boolean P() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int i8) {
        View H5;
        C0398x0 lastWindowInsets;
        int i9 = view.getLayoutParams().height;
        if ((i9 != -1 && i9 != -2) || (H5 = H(coordinatorLayout.r(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i7);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (X.z(H5) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.k() + lastWindowInsets.h();
        }
        int L5 = size + L(H5);
        int measuredHeight = H5.getMeasuredHeight();
        if (P()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            L5 -= measuredHeight;
        }
        coordinatorLayout.J(view, i5, i6, View.MeasureSpec.makeMeasureSpec(L5, i9 == -1 ? 1073741824 : Integer.MIN_VALUE), i8);
        return true;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16925d = new Rect();
        this.f16926e = new Rect();
        this.f16927f = 0;
    }
}
