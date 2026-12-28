package com.google.android.material.appbar;

import W.B;
import W.C0352a;
import W.C0398x0;
import W.G;
import W.X;
import X.I;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import o.AbstractC2242a;
import w4.AbstractC2443a;
import w4.j;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* renamed from: f1, reason: collision with root package name */
    private static final int f16853f1 = w4.i.f23511d;

    /* renamed from: W0, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f16854W0;

    /* renamed from: X0, reason: collision with root package name */
    private final List f16855X0;

    /* renamed from: Y0, reason: collision with root package name */
    private final long f16856Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final TimeInterpolator f16857Z0;

    /* renamed from: a, reason: collision with root package name */
    private int f16858a;

    /* renamed from: a1, reason: collision with root package name */
    private int[] f16859a1;

    /* renamed from: b, reason: collision with root package name */
    private int f16860b;

    /* renamed from: b1, reason: collision with root package name */
    private Drawable f16861b1;

    /* renamed from: c, reason: collision with root package name */
    private int f16862c;

    /* renamed from: c1, reason: collision with root package name */
    private Integer f16863c1;

    /* renamed from: d, reason: collision with root package name */
    private int f16864d;

    /* renamed from: d1, reason: collision with root package name */
    private final float f16865d1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f16866e;

    /* renamed from: e1, reason: collision with root package name */
    private Behavior f16867e1;

    /* renamed from: f, reason: collision with root package name */
    private int f16868f;

    /* renamed from: g, reason: collision with root package name */
    private C0398x0 f16869g;

    /* renamed from: h, reason: collision with root package name */
    private List f16870h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f16871i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f16872j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f16873k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f16874l;

    /* renamed from: v, reason: collision with root package name */
    private int f16875v;

    /* renamed from: w, reason: collision with root package name */
    private WeakReference f16876w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f16877x;

    /* renamed from: y, reason: collision with root package name */
    private ValueAnimator f16878y;

    protected static class BaseBehavior<T extends AppBarLayout> extends e {

        /* renamed from: k, reason: collision with root package name */
        private int f16879k;

        /* renamed from: l, reason: collision with root package name */
        private int f16880l;

        /* renamed from: m, reason: collision with root package name */
        private ValueAnimator f16881m;

        /* renamed from: n, reason: collision with root package name */
        private SavedState f16882n;

        /* renamed from: o, reason: collision with root package name */
        private WeakReference f16883o;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f16889a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f16890b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f16889a = coordinatorLayout;
                this.f16890b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.P(this.f16889a, this.f16890b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        class b extends C0352a {

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f16892d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f16893e;

            b(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f16892d = appBarLayout;
                this.f16893e = coordinatorLayout;
            }

            @Override // W.C0352a
            public void g(View view, I i5) {
                View f02;
                super.g(view, i5);
                i5.k0(ScrollView.class.getName());
                if (this.f16892d.getTotalScrollRange() == 0 || (f02 = BaseBehavior.this.f0(this.f16893e)) == null || !BaseBehavior.this.b0(this.f16892d)) {
                    return;
                }
                if (BaseBehavior.this.M() != (-this.f16892d.getTotalScrollRange())) {
                    i5.b(I.a.f3361q);
                    i5.C0(true);
                }
                if (BaseBehavior.this.M() != 0) {
                    if (!f02.canScrollVertically(-1)) {
                        i5.b(I.a.f3362r);
                        i5.C0(true);
                    } else if ((-this.f16892d.getDownNestedPreScrollRange()) != 0) {
                        i5.b(I.a.f3362r);
                        i5.C0(true);
                    }
                }
            }

            @Override // W.C0352a
            public boolean j(View view, int i5, Bundle bundle) {
                if (i5 == 4096) {
                    this.f16892d.setExpanded(false);
                    return true;
                }
                if (i5 != 8192) {
                    return super.j(view, i5, bundle);
                }
                if (BaseBehavior.this.M() != 0) {
                    View f02 = BaseBehavior.this.f0(this.f16893e);
                    if (!f02.canScrollVertically(-1)) {
                        this.f16892d.setExpanded(true);
                        return true;
                    }
                    int i6 = -this.f16892d.getDownNestedPreScrollRange();
                    if (i6 != 0) {
                        BaseBehavior.this.q(this.f16893e, this.f16892d, f02, 0, i6, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        public BaseBehavior() {
        }

        private void U(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            if (X.O(coordinatorLayout)) {
                return;
            }
            X.o0(coordinatorLayout, new b(appBarLayout, coordinatorLayout));
        }

        private void V(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5, float f5) {
            int abs = Math.abs(M() - i5);
            float abs2 = Math.abs(f5);
            W(coordinatorLayout, appBarLayout, i5, abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / appBarLayout.getHeight()) + 1.0f) * 150.0f));
        }

        private void W(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5, int i6) {
            int M5 = M();
            if (M5 == i5) {
                ValueAnimator valueAnimator = this.f16881m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f16881m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f16881m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f16881m = valueAnimator3;
                valueAnimator3.setInterpolator(AbstractC2500a.f24013e);
                this.f16881m.addUpdateListener(new a(coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f16881m.setDuration(Math.min(i6, 600));
            this.f16881m.setIntValues(M5, i5);
            this.f16881m.start();
        }

        private int X(int i5, int i6, int i7) {
            return i5 < (i6 + i7) / 2 ? i6 : i7;
        }

        private boolean Z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            return appBarLayout.k() && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight();
        }

        private static boolean a0(int i5, int i6) {
            return (i5 & i6) == i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                if (((d) appBarLayout.getChildAt(i5).getLayoutParams()).f16898a != 0) {
                    return true;
                }
            }
            return false;
        }

        private View c0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = coordinatorLayout.getChildAt(i5);
                if ((childAt instanceof B) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View d0(AppBarLayout appBarLayout, int i5) {
            int abs = Math.abs(i5);
            int childCount = appBarLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = appBarLayout.getChildAt(i6);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int e0(AppBarLayout appBarLayout, int i5) {
            int childCount = appBarLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = appBarLayout.getChildAt(i6);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                d dVar = (d) childAt.getLayoutParams();
                if (a0(dVar.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) dVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) dVar).bottomMargin;
                }
                int i7 = -i5;
                if (top <= i7 && bottom >= i7) {
                    return i6;
                }
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public View f0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = coordinatorLayout.getChildAt(i5);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).e() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int i0(AppBarLayout appBarLayout, int i5) {
            int abs = Math.abs(i5);
            int childCount = appBarLayout.getChildCount();
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= childCount) {
                    break;
                }
                View childAt = appBarLayout.getChildAt(i7);
                d dVar = (d) childAt.getLayoutParams();
                Interpolator d5 = dVar.d();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i7++;
                } else if (d5 != null) {
                    int c5 = dVar.c();
                    if ((c5 & 1) != 0) {
                        i6 = childAt.getHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                        if ((c5 & 2) != 0) {
                            i6 -= X.D(childAt);
                        }
                    }
                    if (X.z(childAt)) {
                        i6 -= appBarLayout.getTopInset();
                    }
                    if (i6 > 0) {
                        float f5 = i6;
                        return Integer.signum(i5) * (childAt.getTop() + Math.round(f5 * d5.getInterpolation((abs - childAt.getTop()) / f5)));
                    }
                }
            }
            return i5;
        }

        private boolean v0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            List s5 = coordinatorLayout.s(appBarLayout);
            int size = s5.size();
            for (int i5 = 0; i5 < size; i5++) {
                CoordinatorLayout.c e5 = ((CoordinatorLayout.f) ((View) s5.get(i5)).getLayoutParams()).e();
                if (e5 instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) e5).K() != 0;
                }
            }
            return false;
        }

        private void w0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int topInset = appBarLayout.getTopInset() + appBarLayout.getPaddingTop();
            int M5 = M() - topInset;
            int e02 = e0(appBarLayout, M5);
            if (e02 >= 0) {
                View childAt = appBarLayout.getChildAt(e02);
                d dVar = (d) childAt.getLayoutParams();
                int c5 = dVar.c();
                if ((c5 & 17) == 17) {
                    int i5 = -childAt.getTop();
                    int i6 = -childAt.getBottom();
                    if (e02 == 0 && X.z(appBarLayout) && X.z(childAt)) {
                        i5 -= appBarLayout.getTopInset();
                    }
                    if (a0(c5, 2)) {
                        i6 += X.D(childAt);
                    } else if (a0(c5, 5)) {
                        int D5 = X.D(childAt) + i6;
                        if (M5 < D5) {
                            i5 = D5;
                        } else {
                            i6 = D5;
                        }
                    }
                    if (a0(c5, 32)) {
                        i5 += ((LinearLayout.LayoutParams) dVar).topMargin;
                        i6 -= ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    }
                    V(coordinatorLayout, appBarLayout, P.a.b(X(M5, i6, i5) + topInset, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void x0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5, int i6, boolean z5) {
            Drawable foreground;
            Drawable foreground2;
            View d02 = d0(appBarLayout, i5);
            boolean z6 = false;
            if (d02 != null) {
                int c5 = ((d) d02.getLayoutParams()).c();
                if ((c5 & 1) != 0) {
                    int D5 = X.D(d02);
                    if (i6 <= 0 || (c5 & 12) == 0 ? !((c5 & 2) == 0 || (-i5) < (d02.getBottom() - D5) - appBarLayout.getTopInset()) : (-i5) >= (d02.getBottom() - D5) - appBarLayout.getTopInset()) {
                        z6 = true;
                    }
                }
            }
            if (appBarLayout.o()) {
                z6 = appBarLayout.z(c0(coordinatorLayout));
            }
            boolean w5 = appBarLayout.w(z6);
            if (z5 || (w5 && v0(coordinatorLayout, appBarLayout))) {
                if (appBarLayout.getBackground() != null) {
                    appBarLayout.getBackground().jumpToCurrentState();
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    foreground = appBarLayout.getForeground();
                    if (foreground != null) {
                        foreground2 = appBarLayout.getForeground();
                        foreground2.jumpToCurrentState();
                    }
                }
                if (appBarLayout.getStateListAnimator() != null) {
                    appBarLayout.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        @Override // com.google.android.material.appbar.e
        int M() {
            return E() + this.f16879k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public boolean H(AppBarLayout appBarLayout) {
            WeakReference weakReference = this.f16883o;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: g0, reason: merged with bridge method [inline-methods] */
        public int K(AppBarLayout appBarLayout) {
            return (-appBarLayout.getDownNestedScrollRange()) + appBarLayout.getTopInset();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: h0, reason: merged with bridge method [inline-methods] */
        public int L(AppBarLayout appBarLayout) {
            return appBarLayout.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: j0, reason: merged with bridge method [inline-methods] */
        public void N(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            w0(coordinatorLayout, appBarLayout);
            if (appBarLayout.o()) {
                appBarLayout.w(appBarLayout.z(c0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.g, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: k0, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5) {
            boolean l5 = super.l(coordinatorLayout, appBarLayout, i5);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.f16882n;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z5 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i6 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z5) {
                            V(coordinatorLayout, appBarLayout, i6, 0.0f);
                        } else {
                            P(coordinatorLayout, appBarLayout, i6);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z5) {
                            V(coordinatorLayout, appBarLayout, 0, 0.0f);
                        } else {
                            P(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (savedState.f16884c) {
                P(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (savedState.f16885d) {
                P(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(savedState.f16886e);
                P(coordinatorLayout, appBarLayout, (-childAt.getBottom()) + (this.f16882n.f16888g ? X.D(childAt) + appBarLayout.getTopInset() : Math.round(childAt.getHeight() * this.f16882n.f16887f)));
            }
            appBarLayout.s();
            this.f16882n = null;
            G(P.a.b(E(), -appBarLayout.getTotalScrollRange(), 0));
            x0(coordinatorLayout, appBarLayout, E(), 0, true);
            appBarLayout.q(E());
            U(coordinatorLayout, appBarLayout);
            return l5;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: l0, reason: merged with bridge method [inline-methods] */
        public boolean m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5, int i6, int i7, int i8) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return super.m(coordinatorLayout, appBarLayout, i5, i6, i7, i8);
            }
            coordinatorLayout.J(appBarLayout, i5, i6, View.MeasureSpec.makeMeasureSpec(0, 0), i8);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: m0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void q(androidx.coordinatorlayout.widget.CoordinatorLayout r7, com.google.android.material.appbar.AppBarLayout r8, android.view.View r9, int r10, int r11, int[] r12, int r13) {
            /*
                r6 = this;
                if (r11 == 0) goto L27
                if (r11 >= 0) goto L11
                int r10 = r8.getTotalScrollRange()
                int r10 = -r10
                int r13 = r8.getDownNestedPreScrollRange()
                int r13 = r13 + r10
                r5 = r13
            Lf:
                r4 = r10
                goto L19
            L11:
                int r10 = r8.getUpNestedPreScrollRange()
                int r10 = -r10
                r13 = 0
                r5 = 0
                goto Lf
            L19:
                if (r4 == r5) goto L27
                r10 = 1
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r11
                int r7 = r0.O(r1, r2, r3, r4, r5)
                r12[r10] = r7
                goto L28
            L27:
                r2 = r8
            L28:
                boolean r7 = r2.o()
                if (r7 == 0) goto L35
                boolean r7 = r2.z(r9)
                r2.w(r7)
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.q(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int, int[], int):void");
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int i10;
            if (i8 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i10 = i8;
                iArr[1] = O(coordinatorLayout2, appBarLayout2, i10, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i10 = i8;
            }
            if (i10 == 0) {
                U(coordinatorLayout2, appBarLayout2);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: o0, reason: merged with bridge method [inline-methods] */
        public void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                s0((SavedState) parcelable, true);
                super.x(coordinatorLayout, appBarLayout, this.f16882n.i());
            } else {
                super.x(coordinatorLayout, appBarLayout, parcelable);
                this.f16882n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: p0, reason: merged with bridge method [inline-methods] */
        public Parcelable y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable y5 = super.y(coordinatorLayout, appBarLayout);
            SavedState t02 = t0(y5, appBarLayout);
            return t02 == null ? y5 : t02;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: q0, reason: merged with bridge method [inline-methods] */
        public boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i5, int i6) {
            ValueAnimator valueAnimator;
            boolean z5 = (i5 & 2) != 0 && (appBarLayout.o() || Z(coordinatorLayout, appBarLayout, view));
            if (z5 && (valueAnimator = this.f16881m) != null) {
                valueAnimator.cancel();
            }
            this.f16883o = null;
            this.f16880l = i6;
            return z5;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i5) {
            if (this.f16880l == 0 || i5 == 1) {
                w0(coordinatorLayout, appBarLayout);
                if (appBarLayout.o()) {
                    appBarLayout.w(appBarLayout.z(view));
                }
            }
            this.f16883o = new WeakReference(view);
        }

        void s0(SavedState savedState, boolean z5) {
            if (this.f16882n == null || z5) {
                this.f16882n = savedState;
            }
        }

        SavedState t0(Parcelable parcelable, AppBarLayout appBarLayout) {
            int E5 = E();
            int childCount = appBarLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = appBarLayout.getChildAt(i5);
                int bottom = childAt.getBottom() + E5;
                if (childAt.getTop() + E5 <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f6353b;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z5 = E5 == 0;
                    savedState.f16885d = z5;
                    savedState.f16884c = !z5 && (-E5) >= appBarLayout.getTotalScrollRange();
                    savedState.f16886e = i5;
                    savedState.f16888g = bottom == X.D(childAt) + appBarLayout.getTopInset();
                    savedState.f16887f = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public int Q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5, int i6, int i7) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int M5 = M();
            int i8 = 0;
            if (i6 == 0 || M5 < i6 || M5 > i7) {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                this.f16879k = 0;
            } else {
                int b5 = P.a.b(i5, i6, i7);
                if (M5 != b5) {
                    int i02 = appBarLayout.i() ? i0(appBarLayout, b5) : b5;
                    boolean G5 = G(i02);
                    int i9 = M5 - b5;
                    this.f16879k = b5 - i02;
                    if (G5) {
                        while (i8 < appBarLayout.getChildCount()) {
                            d dVar = (d) appBarLayout.getChildAt(i8).getLayoutParams();
                            b b6 = dVar.b();
                            if (b6 != null && (dVar.c() & 1) != 0) {
                                b6.a(appBarLayout, appBarLayout.getChildAt(i8), E());
                            }
                            i8++;
                        }
                    }
                    if (!G5 && appBarLayout.i()) {
                        coordinatorLayout.f(appBarLayout);
                    }
                    appBarLayout.q(E());
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                    x0(coordinatorLayout2, appBarLayout2, b5, b5 < M5 ? -1 : 1, false);
                    i8 = i9;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                }
            }
            U(coordinatorLayout2, appBarLayout2);
            return i8;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        protected static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* renamed from: c, reason: collision with root package name */
            boolean f16884c;

            /* renamed from: d, reason: collision with root package name */
            boolean f16885d;

            /* renamed from: e, reason: collision with root package name */
            int f16886e;

            /* renamed from: f, reason: collision with root package name */
            float f16887f;

            /* renamed from: g, reason: collision with root package name */
            boolean f16888g;

            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return new SavedState(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i5) {
                    return new SavedState[i5];
                }
            }

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f16884c = parcel.readByte() != 0;
                this.f16885d = parcel.readByte() != 0;
                this.f16886e = parcel.readInt();
                this.f16887f = parcel.readFloat();
                this.f16888g = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i5) {
                super.writeToParcel(parcel, i5);
                parcel.writeByte(this.f16884c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f16885d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f16886e);
                parcel.writeFloat(this.f16887f);
                parcel.writeByte(this.f16888g ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ int E() {
            return super.E();
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean G(int i5) {
            return super.G(i5);
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: k0 */
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5) {
            return super.l(coordinatorLayout, appBarLayout, i5);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: l0 */
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5, int i6, int i7, int i8) {
            return super.m(coordinatorLayout, appBarLayout, i5, i6, i7, i8);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: m0 */
        public /* bridge */ /* synthetic */ void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i5, int i6, int[] iArr, int i7) {
            super.q(coordinatorLayout, appBarLayout, view, i5, i6, iArr, i7);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: n0 */
        public /* bridge */ /* synthetic */ void t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
            super.t(coordinatorLayout, appBarLayout, view, i5, i6, i7, i8, i9, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: o0 */
        public /* bridge */ /* synthetic */ void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: p0 */
        public /* bridge */ /* synthetic */ Parcelable y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: q0 */
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i5, int i6) {
            return super.A(coordinatorLayout, appBarLayout, view, view2, i5, i6);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: r0 */
        public /* bridge */ /* synthetic */ void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i5) {
            super.C(coordinatorLayout, appBarLayout, view, i5);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends f {
        public ScrollingViewBehavior() {
        }

        private static int R(AppBarLayout appBarLayout) {
            CoordinatorLayout.c e5 = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).e();
            if (e5 instanceof BaseBehavior) {
                return ((BaseBehavior) e5).M();
            }
            return 0;
        }

        private void S(View view, View view2) {
            CoordinatorLayout.c e5 = ((CoordinatorLayout.f) view2.getLayoutParams()).e();
            if (e5 instanceof BaseBehavior) {
                X.Z(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) e5).f16879k) + M()) - I(view2));
            }
        }

        private void T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.o()) {
                    appBarLayout.w(appBarLayout.z(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.f
        float J(View view) {
            int i5;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int R5 = R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + R5 > downNestedPreScrollRange) && (i5 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (R5 / i5) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.f
        int L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.L(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.f
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public AppBarLayout H(List list) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                View view = (View) list.get(i5);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            S(view, view2);
            T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                X.o0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.g, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
            return super.l(coordinatorLayout, view, i5);
        }

        @Override // com.google.android.material.appbar.f, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int i8) {
            return super.m(coordinatorLayout, view, i5, i6, i7, i8);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z5) {
            AppBarLayout H5 = H(coordinatorLayout.r(view));
            if (H5 != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f16925d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    H5.t(false, !z5);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23789r4);
            O(obtainStyledAttributes.getDimensionPixelSize(j.f23795s4, 0));
            obtainStyledAttributes.recycle();
        }
    }

    class a implements G {
        a() {
        }

        @Override // W.G
        public C0398x0 a(View view, C0398x0 c0398x0) {
            return AppBarLayout.this.r(c0398x0);
        }
    }

    public static abstract class b {
        public abstract void a(AppBarLayout appBarLayout, View view, float f5);
    }

    public static class c extends b {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f16896a = new Rect();

        /* renamed from: b, reason: collision with root package name */
        private final Rect f16897b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, View view, float f5) {
            b(this.f16896a, appBarLayout, view);
            float abs = this.f16896a.top - Math.abs(f5);
            if (abs > 0.0f) {
                X.v0(view, null);
                view.setTranslationY(0.0f);
                view.setVisibility(0);
                return;
            }
            float a5 = 1.0f - P.a.a(Math.abs(abs / this.f16896a.height()), 0.0f, 1.0f);
            float height = (-abs) - ((this.f16896a.height() * 0.3f) * (1.0f - (a5 * a5)));
            view.setTranslationY(height);
            view.getDrawingRect(this.f16897b);
            this.f16897b.offset(0, (int) (-height));
            if (height >= this.f16897b.height()) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
            X.v0(view, this.f16897b);
        }
    }

    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23304a);
    }

    private boolean A() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !X.z(childAt)) {
                return true;
            }
        }
        return false;
    }

    private void B(float f5, float f6) {
        ValueAnimator valueAnimator = this.f16878y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f6);
        this.f16878y = ofFloat;
        ofFloat.setDuration(this.f16856Y0);
        this.f16878y.setInterpolator(this.f16857Z0);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f16854W0;
        if (animatorUpdateListener != null) {
            this.f16878y.addUpdateListener(animatorUpdateListener);
        }
        this.f16878y.start();
    }

    private void C() {
        setWillNotDraw(!y());
    }

    public static /* synthetic */ void a(AppBarLayout appBarLayout, M4.g gVar, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        gVar.T(floatValue);
        Drawable drawable = appBarLayout.f16861b1;
        if (drawable instanceof M4.g) {
            ((M4.g) drawable).T(floatValue);
        }
        Iterator it = appBarLayout.f16855X0.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            gVar.y();
            throw null;
        }
    }

    public static /* synthetic */ void b(AppBarLayout appBarLayout, ColorStateList colorStateList, ColorStateList colorStateList2, M4.g gVar, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        appBarLayout.getClass();
        int k5 = C4.a.k(colorStateList.getDefaultColor(), colorStateList2.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        gVar.U(ColorStateList.valueOf(k5));
        if (appBarLayout.f16861b1 != null && (num2 = appBarLayout.f16863c1) != null && num2.equals(num)) {
            N.a.n(appBarLayout.f16861b1, k5);
        }
        if (appBarLayout.f16855X0.isEmpty()) {
            return;
        }
        Iterator it = appBarLayout.f16855X0.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            if (gVar.v() != null) {
                throw null;
            }
        }
    }

    private void c() {
        WeakReference weakReference = this.f16876w;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f16876w = null;
    }

    private Integer d() {
        Drawable drawable = this.f16861b1;
        if (drawable instanceof M4.g) {
            return Integer.valueOf(((M4.g) drawable).y());
        }
        ColorStateList f5 = com.google.android.material.drawable.f.f(drawable);
        if (f5 != null) {
            return Integer.valueOf(f5.getDefaultColor());
        }
        return null;
    }

    private View e(View view) {
        int i5;
        if (this.f16876w == null && (i5 = this.f16875v) != -1) {
            View findViewById = view != null ? view.findViewById(i5) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f16875v);
            }
            if (findViewById != null) {
                this.f16876w = new WeakReference(findViewById);
            }
        }
        WeakReference weakReference = this.f16876w;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    private boolean j() {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            if (((d) getChildAt(i5).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void l(final M4.g gVar, final ColorStateList colorStateList, final ColorStateList colorStateList2) {
        final Integer f5 = C4.a.f(getContext(), AbstractC2443a.f23315l);
        this.f16854W0 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.b(AppBarLayout.this, colorStateList, colorStateList2, gVar, f5, valueAnimator);
            }
        };
        X.s0(this, gVar);
    }

    private void m(Context context, final M4.g gVar) {
        gVar.K(context);
        this.f16854W0 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.a(AppBarLayout.this, gVar, valueAnimator);
            }
        };
        X.s0(this, gVar);
    }

    private void n() {
        Behavior behavior = this.f16867e1;
        BaseBehavior.SavedState t02 = (behavior == null || this.f16860b == -1 || this.f16868f != 0) ? null : behavior.t0(AbsSavedState.f6353b, this);
        this.f16860b = -1;
        this.f16862c = -1;
        this.f16864d = -1;
        if (t02 != null) {
            this.f16867e1.s0(t02, false);
        }
    }

    private boolean p() {
        return getBackground() instanceof M4.g;
    }

    private void u(boolean z5, boolean z6, boolean z7) {
        this.f16868f = (z5 ? 1 : 2) | (z6 ? 4 : 0) | (z7 ? 8 : 0);
        requestLayout();
    }

    private boolean v(boolean z5) {
        if (this.f16872j == z5) {
            return false;
        }
        this.f16872j = z5;
        refreshDrawableState();
        return true;
    }

    private boolean y() {
        return this.f16861b1 != null && getTopInset() > 0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (y()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f16858a);
            this.f16861b1.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f16861b1;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public d generateDefaultLayoutParams() {
        return new d(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c getBehavior() {
        Behavior behavior = new Behavior();
        this.f16867e1 = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int i5;
        int D5;
        int i6 = this.f16862c;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = dVar.f16898a;
                if ((i8 & 5) != 5) {
                    if (i7 > 0) {
                        break;
                    }
                } else {
                    int i9 = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    if ((i8 & 8) != 0) {
                        D5 = X.D(childAt);
                    } else if ((i8 & 2) != 0) {
                        D5 = measuredHeight - X.D(childAt);
                    } else {
                        i5 = i9 + measuredHeight;
                        if (childCount == 0 && X.z(childAt)) {
                            i5 = Math.min(i5, measuredHeight - getTopInset());
                        }
                        i7 += i5;
                    }
                    i5 = i9 + D5;
                    if (childCount == 0) {
                        i5 = Math.min(i5, measuredHeight - getTopInset());
                    }
                    i7 += i5;
                }
            }
        }
        int max = Math.max(0, i7);
        this.f16862c = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i5 = this.f16864d;
        if (i5 != -1) {
            return i5;
        }
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                int i8 = dVar.f16898a;
                if ((i8 & 1) == 0) {
                    break;
                }
                i7 += measuredHeight;
                if ((i8 & 2) != 0) {
                    i7 -= X.D(childAt);
                    break;
                }
            }
            i6++;
        }
        int max = Math.max(0, i7);
        this.f16864d = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f16875v;
    }

    public M4.g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof M4.g) {
            return (M4.g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int D5 = X.D(this);
        if (D5 == 0) {
            int childCount = getChildCount();
            D5 = childCount >= 1 ? X.D(getChildAt(childCount - 1)) : 0;
            if (D5 == 0) {
                return getHeight() / 3;
            }
        }
        return (D5 * 2) + topInset;
    }

    int getPendingAction() {
        return this.f16868f;
    }

    public Drawable getStatusBarForeground() {
        return this.f16861b1;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        C0398x0 c0398x0 = this.f16869g;
        if (c0398x0 != null) {
            return c0398x0.k();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i5 = this.f16860b;
        if (i5 != -1) {
            return i5;
        }
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = dVar.f16898a;
                if ((i8 & 1) == 0) {
                    break;
                }
                i7 += measuredHeight + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                if (i6 == 0 && X.z(childAt)) {
                    i7 -= getTopInset();
                }
                if ((i8 & 2) != 0) {
                    i7 -= X.D(childAt);
                    break;
                }
            }
            i6++;
        }
        int max = Math.max(0, i7);
        this.f16860b = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new d((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }

    boolean i() {
        return this.f16866e;
    }

    boolean k() {
        return getTotalScrollRange() != 0;
    }

    public boolean o() {
        return this.f16874l;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M4.h.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i5) {
        if (this.f16859a1 == null) {
            this.f16859a1 = new int[4];
        }
        int[] iArr = this.f16859a1;
        int[] onCreateDrawableState = super.onCreateDrawableState(i5 + iArr.length);
        boolean z5 = this.f16872j;
        int i6 = AbstractC2443a.f23295R;
        if (!z5) {
            i6 = -i6;
        }
        iArr[0] = i6;
        iArr[1] = (z5 && this.f16873k) ? AbstractC2443a.f23296S : -AbstractC2443a.f23296S;
        int i7 = AbstractC2443a.f23292O;
        if (!z5) {
            i7 = -i7;
        }
        iArr[2] = i7;
        iArr[3] = (z5 && this.f16873k) ? AbstractC2443a.f23291N : -AbstractC2443a.f23291N;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        boolean z6 = true;
        if (X.z(this) && A()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                X.Z(getChildAt(childCount), topInset);
            }
        }
        n();
        this.f16866e = false;
        int childCount2 = getChildCount();
        int i9 = 0;
        while (true) {
            if (i9 >= childCount2) {
                break;
            }
            if (((d) getChildAt(i9).getLayoutParams()).d() != null) {
                this.f16866e = true;
                break;
            }
            i9++;
        }
        Drawable drawable = this.f16861b1;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f16871i) {
            return;
        }
        if (!this.f16874l && !j()) {
            z6 = false;
        }
        v(z6);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != 1073741824 && X.z(this) && A()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = P.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i6));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        n();
    }

    void q(int i5) {
        this.f16858a = i5;
        if (!willNotDraw()) {
            X.f0(this);
        }
        List list = this.f16870h;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                android.support.v4.media.session.b.a(this.f16870h.get(i6));
            }
        }
    }

    C0398x0 r(C0398x0 c0398x0) {
        C0398x0 c0398x02 = X.z(this) ? c0398x0 : null;
        if (!V.b.a(this.f16869g, c0398x02)) {
            this.f16869g = c0398x02;
            C();
            requestLayout();
        }
        return c0398x0;
    }

    void s() {
        this.f16868f = 0;
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        M4.h.d(this, f5);
    }

    public void setExpanded(boolean z5) {
        t(z5, X.T(this));
    }

    public void setLiftOnScroll(boolean z5) {
        this.f16874l = z5;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f16875v = -1;
        if (view == null) {
            c();
        } else {
            this.f16876w = new WeakReference(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i5) {
        this.f16875v = i5;
        c();
    }

    public void setLiftableOverrideEnabled(boolean z5) {
        this.f16871i = z5;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i5) {
        if (i5 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i5);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f16861b1;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f16861b1 = drawable != null ? drawable.mutate() : null;
            this.f16863c1 = d();
            Drawable drawable3 = this.f16861b1;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f16861b1.setState(getDrawableState());
                }
                N.a.m(this.f16861b1, X.C(this));
                this.f16861b1.setVisible(getVisibility() == 0, false);
                this.f16861b1.setCallback(this);
            }
            C();
            X.f0(this);
        }
    }

    public void setStatusBarForegroundColor(int i5) {
        setStatusBarForeground(new ColorDrawable(i5));
    }

    public void setStatusBarForegroundResource(int i5) {
        setStatusBarForeground(AbstractC2242a.b(getContext(), i5));
    }

    @Deprecated
    public void setTargetElevation(float f5) {
        i.b(this, f5);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z5 = i5 == 0;
        Drawable drawable = this.f16861b1;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
    }

    public void t(boolean z5, boolean z6) {
        u(z5, z6, true);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f16861b1;
    }

    boolean w(boolean z5) {
        return x(z5, !this.f16871i);
    }

    boolean x(boolean z5, boolean z6) {
        if (!z6 || this.f16873k == z5) {
            return false;
        }
        this.f16873k = z5;
        refreshDrawableState();
        if (!p()) {
            return true;
        }
        if (this.f16877x) {
            B(z5 ? 0.0f : 1.0f, z5 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f16874l) {
            return true;
        }
        B(z5 ? 0.0f : this.f16865d1, z5 ? this.f16865d1 : 0.0f);
        return true;
    }

    boolean z(View view) {
        View e5 = e(view);
        if (e5 != null) {
            view = e5;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AppBarLayout(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public static class d extends LinearLayout.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        int f16898a;

        /* renamed from: b, reason: collision with root package name */
        private b f16899b;

        /* renamed from: c, reason: collision with root package name */
        Interpolator f16900c;

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16898a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23808v);
            this.f16898a = obtainStyledAttributes.getInt(j.f23820x, 0);
            f(obtainStyledAttributes.getInt(j.f23814w, 0));
            if (obtainStyledAttributes.hasValue(j.f23826y)) {
                this.f16900c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(j.f23826y, 0));
            }
            obtainStyledAttributes.recycle();
        }

        private b a(int i5) {
            if (i5 != 1) {
                return null;
            }
            return new c();
        }

        public b b() {
            return this.f16899b;
        }

        public int c() {
            return this.f16898a;
        }

        public Interpolator d() {
            return this.f16900c;
        }

        boolean e() {
            int i5 = this.f16898a;
            return (i5 & 1) == 1 && (i5 & 10) != 0;
        }

        public void f(int i5) {
            this.f16899b = a(i5);
        }

        public d(int i5, int i6) {
            super(i5, i6);
            this.f16898a = 1;
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16898a = 1;
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f16898a = 1;
        }

        public d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16898a = 1;
        }
    }
}
