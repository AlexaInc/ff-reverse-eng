package com.google.android.material.tabs;

import W.X;
import X.I;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.internal.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import o.AbstractC2242a;
import w4.AbstractC2443a;

@ViewPager.e
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: B1, reason: collision with root package name */
    private static final int f17764B1 = w4.i.f23513f;

    /* renamed from: C1, reason: collision with root package name */
    private static final V.d f17765C1 = new V.f(16);

    /* renamed from: A1, reason: collision with root package name */
    private final V.d f17766A1;

    /* renamed from: W0, reason: collision with root package name */
    PorterDuff.Mode f17767W0;

    /* renamed from: X0, reason: collision with root package name */
    float f17768X0;

    /* renamed from: Y0, reason: collision with root package name */
    float f17769Y0;

    /* renamed from: Z0, reason: collision with root package name */
    float f17770Z0;

    /* renamed from: a, reason: collision with root package name */
    int f17771a;

    /* renamed from: a1, reason: collision with root package name */
    final int f17772a1;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f17773b;

    /* renamed from: b1, reason: collision with root package name */
    int f17774b1;

    /* renamed from: c, reason: collision with root package name */
    private f f17775c;

    /* renamed from: c1, reason: collision with root package name */
    private final int f17776c1;

    /* renamed from: d, reason: collision with root package name */
    final e f17777d;

    /* renamed from: d1, reason: collision with root package name */
    private final int f17778d1;

    /* renamed from: e, reason: collision with root package name */
    int f17779e;

    /* renamed from: e1, reason: collision with root package name */
    private final int f17780e1;

    /* renamed from: f, reason: collision with root package name */
    int f17781f;

    /* renamed from: f1, reason: collision with root package name */
    private int f17782f1;

    /* renamed from: g, reason: collision with root package name */
    int f17783g;

    /* renamed from: g1, reason: collision with root package name */
    int f17784g1;

    /* renamed from: h, reason: collision with root package name */
    int f17785h;

    /* renamed from: h1, reason: collision with root package name */
    int f17786h1;

    /* renamed from: i, reason: collision with root package name */
    private final int f17787i;

    /* renamed from: i1, reason: collision with root package name */
    int f17788i1;

    /* renamed from: j, reason: collision with root package name */
    private final int f17789j;

    /* renamed from: j1, reason: collision with root package name */
    int f17790j1;

    /* renamed from: k, reason: collision with root package name */
    private int f17791k;

    /* renamed from: k1, reason: collision with root package name */
    boolean f17792k1;

    /* renamed from: l, reason: collision with root package name */
    ColorStateList f17793l;

    /* renamed from: l1, reason: collision with root package name */
    boolean f17794l1;

    /* renamed from: m1, reason: collision with root package name */
    int f17795m1;

    /* renamed from: n1, reason: collision with root package name */
    int f17796n1;

    /* renamed from: o1, reason: collision with root package name */
    boolean f17797o1;

    /* renamed from: p1, reason: collision with root package name */
    private com.google.android.material.tabs.c f17798p1;

    /* renamed from: q1, reason: collision with root package name */
    private final TimeInterpolator f17799q1;

    /* renamed from: r1, reason: collision with root package name */
    private c f17800r1;

    /* renamed from: s1, reason: collision with root package name */
    private final ArrayList f17801s1;

    /* renamed from: t1, reason: collision with root package name */
    private c f17802t1;

    /* renamed from: u1, reason: collision with root package name */
    private ValueAnimator f17803u1;

    /* renamed from: v, reason: collision with root package name */
    ColorStateList f17804v;

    /* renamed from: v1, reason: collision with root package name */
    ViewPager f17805v1;

    /* renamed from: w, reason: collision with root package name */
    ColorStateList f17806w;

    /* renamed from: w1, reason: collision with root package name */
    private g f17807w1;

    /* renamed from: x, reason: collision with root package name */
    Drawable f17808x;

    /* renamed from: x1, reason: collision with root package name */
    private b f17809x1;

    /* renamed from: y, reason: collision with root package name */
    private int f17810y;

    /* renamed from: y1, reason: collision with root package name */
    private boolean f17811y1;

    /* renamed from: z1, reason: collision with root package name */
    private int f17812z1;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    private class b implements ViewPager.i {

        /* renamed from: a, reason: collision with root package name */
        private boolean f17814a;

        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f17805v1 == viewPager) {
                tabLayout.x(aVar2, this.f17814a);
            }
        }

        void b(boolean z5) {
            this.f17814a = z5;
        }
    }

    public interface c {
        void a(f fVar);

        void b(f fVar);

        void c(f fVar);
    }

    public interface d extends c {
    }

    class e extends LinearLayout {

        /* renamed from: a, reason: collision with root package name */
        ValueAnimator f17816a;

        /* renamed from: b, reason: collision with root package name */
        private int f17817b;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f17819a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f17820b;

            a(View view, View view2) {
                this.f17819a = view;
                this.f17820b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.this.j(this.f17819a, this.f17820b, valueAnimator.getAnimatedFraction());
            }
        }

        e(Context context) {
            super(context);
            this.f17817b = -1;
            setWillNotDraw(false);
        }

        private void e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f17771a == -1) {
                tabLayout.f17771a = tabLayout.getSelectedTabPosition();
            }
            f(TabLayout.this.f17771a);
        }

        private void f(int i5) {
            if (TabLayout.this.f17812z1 == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i5);
                com.google.android.material.tabs.c cVar = TabLayout.this.f17798p1;
                TabLayout tabLayout = TabLayout.this;
                cVar.c(tabLayout, childAt, tabLayout.f17808x);
                TabLayout.this.f17771a = i5;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            f(TabLayout.this.getSelectedTabPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(View view, View view2, float f5) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f17808x;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f17808x.getBounds().bottom);
            } else {
                com.google.android.material.tabs.c cVar = TabLayout.this.f17798p1;
                TabLayout tabLayout = TabLayout.this;
                cVar.d(tabLayout, view, view2, f5, tabLayout.f17808x);
            }
            X.f0(this);
        }

        private void k(boolean z5, int i5, int i6) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f17771a == i5) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i5);
            if (childAt2 == null) {
                g();
                return;
            }
            TabLayout.this.f17771a = i5;
            a aVar = new a(childAt, childAt2);
            if (!z5) {
                this.f17816a.removeAllUpdateListeners();
                this.f17816a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f17816a = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.f17799q1);
            valueAnimator.setDuration(i6);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        void c(int i5, int i6) {
            ValueAnimator valueAnimator = this.f17816a;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f17771a != i5) {
                this.f17816a.cancel();
            }
            k(true, i5, i6);
        }

        boolean d() {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                if (getChildAt(i5).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int height2 = TabLayout.this.f17808x.getBounds().height();
            if (height2 < 0) {
                height2 = TabLayout.this.f17808x.getIntrinsicHeight();
            }
            int i5 = TabLayout.this.f17788i1;
            if (i5 == 0) {
                height = getHeight() - height2;
                height2 = getHeight();
            } else if (i5 != 1) {
                height = 0;
                if (i5 != 2) {
                    height2 = i5 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - height2) / 2;
                height2 = (getHeight() + height2) / 2;
            }
            if (TabLayout.this.f17808x.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f17808x.getBounds();
                TabLayout.this.f17808x.setBounds(bounds.left, height, bounds.right, height2);
                TabLayout.this.f17808x.draw(canvas);
            }
            super.draw(canvas);
        }

        void h(int i5, float f5) {
            TabLayout.this.f17771a = Math.round(i5 + f5);
            ValueAnimator valueAnimator = this.f17816a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f17816a.cancel();
            }
            j(getChildAt(i5), getChildAt(i5 + 1), f5);
        }

        void i(int i5) {
            Rect bounds = TabLayout.this.f17808x.getBounds();
            TabLayout.this.f17808x.setBounds(bounds.left, 0, bounds.right, i5);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
            super.onLayout(z5, i5, i6, i7, i8);
            ValueAnimator valueAnimator = this.f17816a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                e();
            } else {
                k(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i5, int i6) {
            super.onMeasure(i5, i6);
            if (View.MeasureSpec.getMode(i5) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z5 = true;
            if (tabLayout.f17784g1 == 1 || tabLayout.f17790j1 == 2) {
                int childCount = getChildCount();
                int i7 = 0;
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() == 0) {
                        i7 = Math.max(i7, childAt.getMeasuredWidth());
                    }
                }
                if (i7 <= 0) {
                    return;
                }
                if (i7 * childCount <= getMeasuredWidth() - (((int) v.c(getContext(), 16)) * 2)) {
                    boolean z6 = false;
                    for (int i9 = 0; i9 < childCount; i9++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i9).getLayoutParams();
                        if (layoutParams.width != i7 || layoutParams.weight != 0.0f) {
                            layoutParams.width = i7;
                            layoutParams.weight = 0.0f;
                            z6 = true;
                        }
                    }
                    z5 = z6;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f17784g1 = 0;
                    tabLayout2.F(false);
                }
                if (z5) {
                    super.onMeasure(i5, i6);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i5) {
            super.onRtlPropertiesChanged(i5);
            if (Build.VERSION.SDK_INT >= 23 || this.f17817b == i5) {
                return;
            }
            requestLayout();
            this.f17817b = i5;
        }
    }

    public static class f {

        /* renamed from: a, reason: collision with root package name */
        public TabLayout f17822a;

        public abstract Drawable a();

        public abstract int b();

        public abstract CharSequence c();

        abstract void d();

        abstract void e();
    }

    public static class g implements ViewPager.j {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f17823a;

        /* renamed from: b, reason: collision with root package name */
        private int f17824b;

        /* renamed from: c, reason: collision with root package name */
        private int f17825c;

        public g(TabLayout tabLayout) {
            this.f17823a = new WeakReference(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int i5, float f5, int i6) {
            TabLayout tabLayout = (TabLayout) this.f17823a.get();
            if (tabLayout != null) {
                int i7 = this.f17825c;
                boolean z5 = true;
                if (i7 == 2 && this.f17824b != 1) {
                    z5 = false;
                }
                boolean z6 = true;
                if (i7 == 2 && this.f17824b == 0) {
                    z6 = false;
                }
                tabLayout.A(i5, f5, z5, z6, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void b(int i5) {
            this.f17824b = this.f17825c;
            this.f17825c = i5;
            TabLayout tabLayout = (TabLayout) this.f17823a.get();
            if (tabLayout != null) {
                tabLayout.G(this.f17825c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void c(int i5) {
            TabLayout tabLayout = (TabLayout) this.f17823a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i5 || i5 >= tabLayout.getTabCount()) {
                return;
            }
            int i6 = this.f17825c;
            tabLayout.w(tabLayout.o(i5), i6 == 0 || (i6 == 2 && this.f17824b == 0));
        }

        void d() {
            this.f17825c = 0;
            this.f17824b = 0;
        }
    }

    public final class h extends LinearLayout {

        /* renamed from: a, reason: collision with root package name */
        private Drawable f17826a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TabLayout f17827b;

        /* JADX INFO: Access modifiers changed from: private */
        public void c(Canvas canvas) {
            Drawable drawable = this.f17826a;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f17826a.draw(canvas);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        public void g(Context context) {
            int i5 = this.f17827b.f17772a1;
            if (i5 != 0) {
                Drawable b5 = AbstractC2242a.b(context, i5);
                this.f17826a = b5;
                if (b5 != null && b5.isStateful()) {
                    this.f17826a.setState(getDrawableState());
                }
            } else {
                this.f17826a = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            if (this.f17827b.f17806w != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList a5 = K4.b.a(this.f17827b.f17806w);
                boolean z5 = this.f17827b.f17797o1;
                if (z5) {
                    gradientDrawable = null;
                }
                gradientDrawable = new RippleDrawable(a5, gradientDrawable, z5 ? null : gradientDrawable2);
            }
            X.s0(this, gradientDrawable);
            this.f17827b.invalidate();
        }

        abstract int d();

        abstract int e();

        abstract void f();

        abstract void h();

        abstract void i();
    }

    public static class i implements d {

        /* renamed from: a, reason: collision with root package name */
        private final ViewPager f17828a;

        public i(ViewPager viewPager) {
            this.f17828a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(f fVar) {
            this.f17828a.setCurrentItem(fVar.b());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(f fVar) {
        }
    }

    public TabLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23297T);
    }

    private void C(ViewPager viewPager, boolean z5, boolean z6) {
        ViewPager viewPager2 = this.f17805v1;
        if (viewPager2 != null) {
            g gVar = this.f17807w1;
            if (gVar != null) {
                viewPager2.C(gVar);
            }
            b bVar = this.f17809x1;
            if (bVar != null) {
                this.f17805v1.B(bVar);
            }
        }
        c cVar = this.f17802t1;
        if (cVar != null) {
            u(cVar);
            this.f17802t1 = null;
        }
        if (viewPager != null) {
            this.f17805v1 = viewPager;
            if (this.f17807w1 == null) {
                this.f17807w1 = new g(this);
            }
            this.f17807w1.d();
            viewPager.b(this.f17807w1);
            i iVar = new i(viewPager);
            this.f17802t1 = iVar;
            d(iVar);
            viewPager.getAdapter();
            if (this.f17809x1 == null) {
                this.f17809x1 = new b();
            }
            this.f17809x1.b(z5);
            viewPager.a(this.f17809x1);
            y(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f17805v1 = null;
            x(null, false);
        }
        this.f17811y1 = z6;
    }

    private void D() {
        int size = this.f17773b.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((f) this.f17773b.get(i5)).e();
        }
    }

    private void E(LinearLayout.LayoutParams layoutParams) {
        if (this.f17790j1 == 1 && this.f17784g1 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    private void e(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void f(int i5) {
        if (i5 == -1) {
            return;
        }
        if (getWindowToken() == null || !X.T(this) || this.f17777d.d()) {
            y(i5, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int i6 = i(i5, 0.0f);
        if (scrollX != i6) {
            n();
            this.f17803u1.setIntValues(scrollX, i6);
            this.f17803u1.start();
        }
        this.f17777d.c(i5, this.f17786h1);
    }

    private void g(int i5) {
        if (i5 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i5 == 1) {
            this.f17777d.setGravity(1);
            return;
        } else if (i5 != 2) {
            return;
        }
        this.f17777d.setGravity(8388611);
    }

    private int getDefaultHeight() {
        int size = this.f17773b.size();
        for (int i5 = 0; i5 < size; i5++) {
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i5 = this.f17776c1;
        if (i5 != -1) {
            return i5;
        }
        int i6 = this.f17790j1;
        if (i6 == 0 || i6 == 2) {
            return this.f17780e1;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f17777d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void h() {
        int i5 = this.f17790j1;
        X.C0(this.f17777d, (i5 == 0 || i5 == 2) ? Math.max(0, this.f17782f1 - this.f17779e) : 0, 0, 0, 0);
        int i6 = this.f17790j1;
        if (i6 == 0) {
            g(this.f17784g1);
        } else if (i6 == 1 || i6 == 2) {
            if (this.f17784g1 == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f17777d.setGravity(1);
        }
        F(true);
    }

    private int i(int i5, float f5) {
        View childAt;
        int i6 = this.f17790j1;
        if ((i6 != 0 && i6 != 2) || (childAt = this.f17777d.getChildAt(i5)) == null) {
            return 0;
        }
        int i7 = i5 + 1;
        View childAt2 = i7 < this.f17777d.getChildCount() ? this.f17777d.getChildAt(i7) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i8 = (int) ((width + width2) * 0.5f * f5);
        return X.C(this) == 0 ? left + i8 : left - i8;
    }

    private static ColorStateList j(int i5, int i6) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i6, i5});
    }

    private void k(f fVar) {
        for (int size = this.f17801s1.size() - 1; size >= 0; size--) {
            ((c) this.f17801s1.get(size)).a(fVar);
        }
    }

    private void l(f fVar) {
        for (int size = this.f17801s1.size() - 1; size >= 0; size--) {
            ((c) this.f17801s1.get(size)).b(fVar);
        }
    }

    private void m(f fVar) {
        for (int size = this.f17801s1.size() - 1; size >= 0; size--) {
            ((c) this.f17801s1.get(size)).c(fVar);
        }
    }

    private void n() {
        if (this.f17803u1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f17803u1 = valueAnimator;
            valueAnimator.setInterpolator(this.f17799q1);
            this.f17803u1.setDuration(this.f17786h1);
            this.f17803u1.addUpdateListener(new a());
        }
    }

    private boolean p() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    private void setSelectedTabView(int i5) {
        int childCount = this.f17777d.getChildCount();
        if (i5 < childCount) {
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = this.f17777d.getChildAt(i6);
                if ((i6 != i5 || childAt.isSelected()) && (i6 == i5 || !childAt.isSelected())) {
                    childAt.setSelected(i6 == i5);
                    childAt.setActivated(i6 == i5);
                } else {
                    childAt.setSelected(i6 == i5);
                    childAt.setActivated(i6 == i5);
                    if (childAt instanceof h) {
                        ((h) childAt).i();
                    }
                }
                i6++;
            }
        }
    }

    private void v(int i5) {
        this.f17777d.removeViewAt(i5);
        requestLayout();
    }

    void A(int i5, float f5, boolean z5, boolean z6, boolean z7) {
        int round = Math.round(i5 + f5);
        if (round < 0 || round >= this.f17777d.getChildCount()) {
            return;
        }
        if (z6) {
            this.f17777d.h(i5, f5);
        }
        ValueAnimator valueAnimator = this.f17803u1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f17803u1.cancel();
        }
        int i6 = i(i5, f5);
        int scrollX = getScrollX();
        boolean z8 = (i5 < getSelectedTabPosition() && i6 >= scrollX) || (i5 > getSelectedTabPosition() && i6 <= scrollX) || i5 == getSelectedTabPosition();
        if (X.C(this) == 1) {
            z8 = (i5 < getSelectedTabPosition() && i6 <= scrollX) || (i5 > getSelectedTabPosition() && i6 >= scrollX) || i5 == getSelectedTabPosition();
        }
        if (z8 || this.f17812z1 == 1 || z7) {
            if (i5 < 0) {
                i6 = 0;
            }
            scrollTo(i6, 0);
        }
        if (z5) {
            setSelectedTabView(round);
        }
    }

    public void B(ViewPager viewPager, boolean z5) {
        C(viewPager, z5, false);
    }

    void F(boolean z5) {
        for (int i5 = 0; i5 < this.f17777d.getChildCount(); i5++) {
            View childAt = this.f17777d.getChildAt(i5);
            childAt.setMinimumWidth(getTabMinWidth());
            E((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z5) {
                childAt.requestLayout();
            }
        }
    }

    void G(int i5) {
        this.f17812z1 = i5;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        e(view);
    }

    public void d(c cVar) {
        if (this.f17801s1.contains(cVar)) {
            return;
        }
        this.f17801s1.add(cVar);
    }

    public int getSelectedTabPosition() {
        return -1;
    }

    public int getTabCount() {
        return this.f17773b.size();
    }

    public int getTabGravity() {
        return this.f17784g1;
    }

    public ColorStateList getTabIconTint() {
        return this.f17804v;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f17796n1;
    }

    public int getTabIndicatorGravity() {
        return this.f17788i1;
    }

    int getTabMaxWidth() {
        return this.f17774b1;
    }

    public int getTabMode() {
        return this.f17790j1;
    }

    public ColorStateList getTabRippleColor() {
        return this.f17806w;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f17808x;
    }

    public ColorStateList getTabTextColors() {
        return this.f17793l;
    }

    public f o(int i5) {
        if (i5 < 0 || i5 >= getTabCount()) {
            return null;
        }
        return (f) this.f17773b.get(i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M4.h.e(this);
        if (this.f17805v1 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                C((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f17811y1) {
            setupWithViewPager(null);
            this.f17811y1 = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i5 = 0; i5 < this.f17777d.getChildCount(); i5++) {
            View childAt = this.f17777d.getChildAt(i5);
            if (childAt instanceof h) {
                ((h) childAt).c(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        I.K0(accessibilityNodeInfo).m0(I.e.a(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return p() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        int round = Math.round(v.c(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i6 = View.MeasureSpec.makeMeasureSpec(round + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i6) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = View.MeasureSpec.getSize(i5);
        if (View.MeasureSpec.getMode(i5) != 0) {
            int i7 = this.f17778d1;
            if (i7 <= 0) {
                i7 = (int) (size - v.c(getContext(), 56));
            }
            this.f17774b1 = i7;
        }
        super.onMeasure(i5, i6);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i8 = this.f17790j1;
            if (i8 != 0) {
                if (i8 == 1) {
                    if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                        return;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i6, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
                }
                if (i8 != 2) {
                    return;
                }
            }
            if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i6, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || p()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public boolean q() {
        return this.f17794l1;
    }

    void r() {
        t();
    }

    protected boolean s(f fVar) {
        return f17765C1.a(fVar);
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        M4.h.d(this, f5);
    }

    public void setInlineLabel(boolean z5) {
        if (this.f17792k1 != z5) {
            this.f17792k1 = z5;
            for (int i5 = 0; i5 < this.f17777d.getChildCount(); i5++) {
                View childAt = this.f17777d.getChildAt(i5);
                if (childAt instanceof h) {
                    ((h) childAt).h();
                }
            }
            h();
        }
    }

    public void setInlineLabelResource(int i5) {
        setInlineLabel(getResources().getBoolean(i5));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        n();
        this.f17803u1.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = N.a.r(drawable).mutate();
        this.f17808x = mutate;
        com.google.android.material.drawable.f.j(mutate, this.f17810y);
        int i5 = this.f17795m1;
        if (i5 == -1) {
            i5 = this.f17808x.getIntrinsicHeight();
        }
        this.f17777d.i(i5);
    }

    public void setSelectedTabIndicatorColor(int i5) {
        this.f17810y = i5;
        com.google.android.material.drawable.f.j(this.f17808x, i5);
        F(false);
    }

    public void setSelectedTabIndicatorGravity(int i5) {
        if (this.f17788i1 != i5) {
            this.f17788i1 = i5;
            X.f0(this.f17777d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i5) {
        this.f17795m1 = i5;
        this.f17777d.i(i5);
    }

    public void setTabGravity(int i5) {
        if (this.f17784g1 != i5) {
            this.f17784g1 = i5;
            h();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f17804v != colorStateList) {
            this.f17804v = colorStateList;
            D();
        }
    }

    public void setTabIconTintResource(int i5) {
        setTabIconTint(AbstractC2242a.a(getContext(), i5));
    }

    public void setTabIndicatorAnimationMode(int i5) {
        this.f17796n1 = i5;
        if (i5 == 0) {
            this.f17798p1 = new com.google.android.material.tabs.c();
            return;
        }
        if (i5 == 1) {
            this.f17798p1 = new com.google.android.material.tabs.a();
        } else {
            if (i5 == 2) {
                this.f17798p1 = new com.google.android.material.tabs.b();
                return;
            }
            throw new IllegalArgumentException(i5 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z5) {
        this.f17794l1 = z5;
        this.f17777d.g();
        X.f0(this.f17777d);
    }

    public void setTabMode(int i5) {
        if (i5 != this.f17790j1) {
            this.f17790j1 = i5;
            h();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f17806w != colorStateList) {
            this.f17806w = colorStateList;
            for (int i5 = 0; i5 < this.f17777d.getChildCount(); i5++) {
                View childAt = this.f17777d.getChildAt(i5);
                if (childAt instanceof h) {
                    ((h) childAt).g(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i5) {
        setTabRippleColor(AbstractC2242a.a(getContext(), i5));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f17793l != colorStateList) {
            this.f17793l = colorStateList;
            D();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        x(aVar, false);
    }

    public void setUnboundedRipple(boolean z5) {
        if (this.f17797o1 != z5) {
            this.f17797o1 = z5;
            for (int i5 = 0; i5 < this.f17777d.getChildCount(); i5++) {
                View childAt = this.f17777d.getChildAt(i5);
                if (childAt instanceof h) {
                    ((h) childAt).g(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i5) {
        setUnboundedRipple(getResources().getBoolean(i5));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        B(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public void t() {
        for (int childCount = this.f17777d.getChildCount() - 1; childCount >= 0; childCount--) {
            v(childCount);
        }
        Iterator it = this.f17773b.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            it.remove();
            fVar.d();
            s(fVar);
        }
        this.f17775c = null;
    }

    public void u(c cVar) {
        this.f17801s1.remove(cVar);
    }

    public void w(f fVar, boolean z5) {
        if (this.f17775c == fVar) {
            return;
        }
        if (z5) {
            f(-1);
        }
        this.f17775c = fVar;
    }

    void x(androidx.viewpager.widget.a aVar, boolean z5) {
        r();
    }

    public void y(int i5, float f5, boolean z5) {
        z(i5, f5, z5, true);
    }

    public void z(int i5, float f5, boolean z5, boolean z6) {
        A(i5, f5, z5, z6, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TabLayout(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i5) {
        e(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.f17800r1;
        if (cVar2 != null) {
            u(cVar2);
        }
        this.f17800r1 = cVar;
        if (cVar != null) {
            d(cVar);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        e(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        e(view);
    }

    public void setSelectedTabIndicator(int i5) {
        if (i5 != 0) {
            setSelectedTabIndicator(AbstractC2242a.b(getContext(), i5));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
