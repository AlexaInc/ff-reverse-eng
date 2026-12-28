package com.google.android.material.behavior;

/* loaded from: /home/user/ff_apk/classes.dex */
public class HideBottomViewOnScrollBehavior<V extends android.view.View> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c {

    /* renamed from: j, reason: collision with root package name */
    private static final int f20052j = w4.AbstractC3365a.f31241z;

    /* renamed from: k, reason: collision with root package name */
    private static final int f20053k = w4.AbstractC3365a.f31191B;

    /* renamed from: l, reason: collision with root package name */
    private static final int f20054l = w4.AbstractC3365a.f31196G;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.LinkedHashSet f20055a;

    /* renamed from: b, reason: collision with root package name */
    private int f20056b;

    /* renamed from: c, reason: collision with root package name */
    private int f20057c;

    /* renamed from: d, reason: collision with root package name */
    private android.animation.TimeInterpolator f20058d;

    /* renamed from: e, reason: collision with root package name */
    private android.animation.TimeInterpolator f20059e;

    /* renamed from: f, reason: collision with root package name */
    private int f20060f;

    /* renamed from: g, reason: collision with root package name */
    private int f20061g;

    /* renamed from: h, reason: collision with root package name */
    private int f20062h;

    /* renamed from: i, reason: collision with root package name */
    private android.view.ViewPropertyAnimator f20063i;

    class a extends android.animation.AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            com.google.android.material.behavior.HideBottomViewOnScrollBehavior.this.f20063i = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f20055a = new java.util.LinkedHashSet();
        this.f20060f = 0;
        this.f20061g = 2;
        this.f20062h = 0;
    }

    private void F(android.view.View view, int i9, long j9, android.animation.TimeInterpolator timeInterpolator) {
        this.f20063i = view.animate().translationY(i9).setInterpolator(timeInterpolator).setDuration(j9).setListener(new com.google.android.material.behavior.HideBottomViewOnScrollBehavior.a());
    }

    private void M(android.view.View view, int i9) {
        this.f20061g = i9;
        java.util.Iterator it = this.f20055a.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int i9, int i10) {
        return i9 == 2;
    }

    public boolean G() {
        return this.f20061g == 1;
    }

    public boolean H() {
        return this.f20061g == 2;
    }

    public void I(android.view.View view) {
        J(view, true);
    }

    public void J(android.view.View view, boolean z9) {
        if (G()) {
            return;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = this.f20063i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 1);
        int i9 = this.f20060f + this.f20062h;
        if (z9) {
            F(view, i9, this.f20057c, this.f20059e);
        } else {
            view.setTranslationY(i9);
        }
    }

    public void K(android.view.View view) {
        L(view, true);
    }

    public void L(android.view.View view, boolean z9) {
        if (H()) {
            return;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = this.f20063i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 2);
        if (z9) {
            F(view, 0, this.f20056b, this.f20058d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9) {
        this.f20060f = view.getMeasuredHeight() + ((android.view.ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f20056b = H4.d.f(view.getContext(), f20052j, 225);
        this.f20057c = H4.d.f(view.getContext(), f20053k, 175);
        android.content.Context context = view.getContext();
        int i10 = f20054l;
        this.f20058d = H4.d.g(context, i10, x4.AbstractC3444a.f32277d);
        this.f20059e = H4.d.g(view.getContext(), i10, x4.AbstractC3444a.f32276c);
        return super.l(coordinatorLayout, view, i9);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        if (i10 > 0) {
            I(view);
        } else if (i10 < 0) {
            K(view);
        }
    }

    public HideBottomViewOnScrollBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20055a = new java.util.LinkedHashSet();
        this.f20060f = 0;
        this.f20061g = 2;
        this.f20062h = 0;
    }
}
