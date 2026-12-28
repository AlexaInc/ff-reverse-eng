package com.google.android.material.behavior;

import H4.d;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import w4.AbstractC2443a;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c {

    /* renamed from: j, reason: collision with root package name */
    private static final int f16969j = AbstractC2443a.f23329z;

    /* renamed from: k, reason: collision with root package name */
    private static final int f16970k = AbstractC2443a.f23279B;

    /* renamed from: l, reason: collision with root package name */
    private static final int f16971l = AbstractC2443a.f23284G;

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f16972a;

    /* renamed from: b, reason: collision with root package name */
    private int f16973b;

    /* renamed from: c, reason: collision with root package name */
    private int f16974c;

    /* renamed from: d, reason: collision with root package name */
    private TimeInterpolator f16975d;

    /* renamed from: e, reason: collision with root package name */
    private TimeInterpolator f16976e;

    /* renamed from: f, reason: collision with root package name */
    private int f16977f;

    /* renamed from: g, reason: collision with root package name */
    private int f16978g;

    /* renamed from: h, reason: collision with root package name */
    private int f16979h;

    /* renamed from: i, reason: collision with root package name */
    private ViewPropertyAnimator f16980i;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f16980i = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f16972a = new LinkedHashSet();
        this.f16977f = 0;
        this.f16978g = 2;
        this.f16979h = 0;
    }

    private void F(View view, int i5, long j5, TimeInterpolator timeInterpolator) {
        this.f16980i = view.animate().translationY(i5).setInterpolator(timeInterpolator).setDuration(j5).setListener(new a());
    }

    private void M(View view, int i5) {
        this.f16978g = i5;
        Iterator it = this.f16972a.iterator();
        if (it.hasNext()) {
            b.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5, int i6) {
        return i5 == 2;
    }

    public boolean G() {
        return this.f16978g == 1;
    }

    public boolean H() {
        return this.f16978g == 2;
    }

    public void I(View view) {
        J(view, true);
    }

    public void J(View view, boolean z5) {
        if (G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f16980i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 1);
        int i5 = this.f16977f + this.f16979h;
        if (z5) {
            F(view, i5, this.f16974c, this.f16976e);
        } else {
            view.setTranslationY(i5);
        }
    }

    public void K(View view) {
        L(view, true);
    }

    public void L(View view, boolean z5) {
        if (H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f16980i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 2);
        if (z5) {
            F(view, 0, this.f16973b, this.f16975d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
        this.f16977f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f16973b = d.f(view.getContext(), f16969j, 225);
        this.f16974c = d.f(view.getContext(), f16970k, 175);
        Context context = view.getContext();
        int i6 = f16971l;
        this.f16975d = d.g(context, i6, AbstractC2500a.f24012d);
        this.f16976e = d.g(view.getContext(), i6, AbstractC2500a.f24011c);
        return super.l(coordinatorLayout, view, i5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        if (i6 > 0) {
            I(view);
        } else if (i6 < 0) {
            K(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16972a = new LinkedHashSet();
        this.f16977f = 0;
        this.f16978g = 2;
        this.f16979h = 0;
    }
}
