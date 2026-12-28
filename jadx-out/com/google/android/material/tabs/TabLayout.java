package com.google.android.material.tabs;

@androidx.viewpager.widget.ViewPager.e
/* loaded from: /home/user/ff_apk/classes.dex */
public class TabLayout extends android.widget.HorizontalScrollView {

    /* renamed from: B1, reason: collision with root package name */
    private static final int f20847B1 = w4.i.f31425f;

    /* renamed from: C1, reason: collision with root package name */
    private static final V.d f20848C1 = new V.f(16);

    /* renamed from: A1, reason: collision with root package name */
    private final V.d f20849A1;

    /* renamed from: W0, reason: collision with root package name */
    android.graphics.PorterDuff.Mode f20850W0;

    /* renamed from: X0, reason: collision with root package name */
    float f20851X0;

    /* renamed from: Y0, reason: collision with root package name */
    float f20852Y0;

    /* renamed from: Z0, reason: collision with root package name */
    float f20853Z0;

    /* renamed from: a, reason: collision with root package name */
    int f20854a;

    /* renamed from: a1, reason: collision with root package name */
    final int f20855a1;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.ArrayList f20856b;

    /* renamed from: b1, reason: collision with root package name */
    int f20857b1;

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.material.tabs.TabLayout.f f20858c;

    /* renamed from: c1, reason: collision with root package name */
    private final int f20859c1;

    /* renamed from: d, reason: collision with root package name */
    final com.google.android.material.tabs.TabLayout.e f20860d;

    /* renamed from: d1, reason: collision with root package name */
    private final int f20861d1;

    /* renamed from: e, reason: collision with root package name */
    int f20862e;

    /* renamed from: e1, reason: collision with root package name */
    private final int f20863e1;

    /* renamed from: f, reason: collision with root package name */
    int f20864f;

    /* renamed from: f1, reason: collision with root package name */
    private int f20865f1;

    /* renamed from: g, reason: collision with root package name */
    int f20866g;

    /* renamed from: g1, reason: collision with root package name */
    int f20867g1;

    /* renamed from: h, reason: collision with root package name */
    int f20868h;

    /* renamed from: h1, reason: collision with root package name */
    int f20869h1;

    /* renamed from: i, reason: collision with root package name */
    private final int f20870i;

    /* renamed from: i1, reason: collision with root package name */
    int f20871i1;

    /* renamed from: j, reason: collision with root package name */
    private final int f20872j;

    /* renamed from: j1, reason: collision with root package name */
    int f20873j1;

    /* renamed from: k, reason: collision with root package name */
    private int f20874k;

    /* renamed from: k1, reason: collision with root package name */
    boolean f20875k1;

    /* renamed from: l, reason: collision with root package name */
    android.content.res.ColorStateList f20876l;

    /* renamed from: l1, reason: collision with root package name */
    boolean f20877l1;

    /* renamed from: m1, reason: collision with root package name */
    int f20878m1;

    /* renamed from: n1, reason: collision with root package name */
    int f20879n1;

    /* renamed from: o1, reason: collision with root package name */
    boolean f20880o1;

    /* renamed from: p1, reason: collision with root package name */
    private com.google.android.material.tabs.c f20881p1;

    /* renamed from: q1, reason: collision with root package name */
    private final android.animation.TimeInterpolator f20882q1;

    /* renamed from: r1, reason: collision with root package name */
    private com.google.android.material.tabs.TabLayout.c f20883r1;

    /* renamed from: s1, reason: collision with root package name */
    private final java.util.ArrayList f20884s1;

    /* renamed from: t1, reason: collision with root package name */
    private com.google.android.material.tabs.TabLayout.c f20885t1;

    /* renamed from: u1, reason: collision with root package name */
    private android.animation.ValueAnimator f20886u1;

    /* renamed from: v, reason: collision with root package name */
    android.content.res.ColorStateList f20887v;

    /* renamed from: v1, reason: collision with root package name */
    androidx.viewpager.widget.ViewPager f20888v1;

    /* renamed from: w, reason: collision with root package name */
    android.content.res.ColorStateList f20889w;

    /* renamed from: w1, reason: collision with root package name */
    private com.google.android.material.tabs.TabLayout.g f20890w1;

    /* renamed from: x, reason: collision with root package name */
    android.graphics.drawable.Drawable f20891x;

    /* renamed from: x1, reason: collision with root package name */
    private com.google.android.material.tabs.TabLayout.b f20892x1;

    /* renamed from: y, reason: collision with root package name */
    private int f20893y;

    /* renamed from: y1, reason: collision with root package name */
    private boolean f20894y1;

    /* renamed from: z1, reason: collision with root package name */
    private int f20895z1;

    class a implements android.animation.ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
            com.google.android.material.tabs.TabLayout.this.scrollTo(((java.lang.Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    private class b implements androidx.viewpager.widget.ViewPager.i {

        /* renamed from: a, reason: collision with root package name */
        private boolean f20897a;

        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(androidx.viewpager.widget.ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            com.google.android.material.tabs.TabLayout tabLayout = com.google.android.material.tabs.TabLayout.this;
            if (tabLayout.f20888v1 == viewPager) {
                tabLayout.x(aVar2, this.f20897a);
            }
        }

        void b(boolean z9) {
            this.f20897a = z9;
        }
    }

    public interface c {
        void a(com.google.android.material.tabs.TabLayout.f fVar);

        void b(com.google.android.material.tabs.TabLayout.f fVar);

        void c(com.google.android.material.tabs.TabLayout.f fVar);
    }

    public interface d extends com.google.android.material.tabs.TabLayout.c {
    }

    class e extends android.widget.LinearLayout {

        /* renamed from: a, reason: collision with root package name */
        android.animation.ValueAnimator f20899a;

        /* renamed from: b, reason: collision with root package name */
        private int f20900b;

        class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ android.view.View f20902a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.view.View f20903b;

            a(android.view.View view, android.view.View view2) {
                this.f20902a = view;
                this.f20903b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.google.android.material.tabs.TabLayout.e.this.j(this.f20902a, this.f20903b, valueAnimator.getAnimatedFraction());
            }
        }

        e(android.content.Context context) {
            super(context);
            this.f20900b = -1;
            setWillNotDraw(false);
        }

        private void e() {
            com.google.android.material.tabs.TabLayout tabLayout = com.google.android.material.tabs.TabLayout.this;
            if (tabLayout.f20854a == -1) {
                tabLayout.f20854a = tabLayout.getSelectedTabPosition();
            }
            f(com.google.android.material.tabs.TabLayout.this.f20854a);
        }

        private void f(int i9) {
            if (com.google.android.material.tabs.TabLayout.this.f20895z1 == 0 || (com.google.android.material.tabs.TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && com.google.android.material.tabs.TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                android.view.View childAt = getChildAt(i9);
                com.google.android.material.tabs.c cVar = com.google.android.material.tabs.TabLayout.this.f20881p1;
                com.google.android.material.tabs.TabLayout tabLayout = com.google.android.material.tabs.TabLayout.this;
                cVar.c(tabLayout, childAt, tabLayout.f20891x);
                com.google.android.material.tabs.TabLayout.this.f20854a = i9;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            f(com.google.android.material.tabs.TabLayout.this.getSelectedTabPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(android.view.View view, android.view.View view2, float f9) {
            if (view == null || view.getWidth() <= 0) {
                android.graphics.drawable.Drawable drawable = com.google.android.material.tabs.TabLayout.this.f20891x;
                drawable.setBounds(-1, drawable.getBounds().top, -1, com.google.android.material.tabs.TabLayout.this.f20891x.getBounds().bottom);
            } else {
                com.google.android.material.tabs.c cVar = com.google.android.material.tabs.TabLayout.this.f20881p1;
                com.google.android.material.tabs.TabLayout tabLayout = com.google.android.material.tabs.TabLayout.this;
                cVar.d(tabLayout, view, view2, f9, tabLayout.f20891x);
            }
            W.X.f0(this);
        }

        private void k(boolean z9, int i9, int i10) {
            com.google.android.material.tabs.TabLayout tabLayout = com.google.android.material.tabs.TabLayout.this;
            if (tabLayout.f20854a == i9) {
                return;
            }
            android.view.View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            android.view.View childAt2 = getChildAt(i9);
            if (childAt2 == null) {
                g();
                return;
            }
            com.google.android.material.tabs.TabLayout.this.f20854a = i9;
            com.google.android.material.tabs.TabLayout.e.a aVar = new com.google.android.material.tabs.TabLayout.e.a(childAt, childAt2);
            if (!z9) {
                this.f20899a.removeAllUpdateListeners();
                this.f20899a.addUpdateListener(aVar);
                return;
            }
            android.animation.ValueAnimator valueAnimator = new android.animation.ValueAnimator();
            this.f20899a = valueAnimator;
            valueAnimator.setInterpolator(com.google.android.material.tabs.TabLayout.this.f20882q1);
            valueAnimator.setDuration(i10);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        void c(int i9, int i10) {
            android.animation.ValueAnimator valueAnimator = this.f20899a;
            if (valueAnimator != null && valueAnimator.isRunning() && com.google.android.material.tabs.TabLayout.this.f20854a != i9) {
                this.f20899a.cancel();
            }
            k(true, i9, i10);
        }

        boolean d() {
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                if (getChildAt(i9).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(android.graphics.Canvas canvas) {
            int height;
            int height2 = com.google.android.material.tabs.TabLayout.this.f20891x.getBounds().height();
            if (height2 < 0) {
                height2 = com.google.android.material.tabs.TabLayout.this.f20891x.getIntrinsicHeight();
            }
            int i9 = com.google.android.material.tabs.TabLayout.this.f20871i1;
            if (i9 == 0) {
                height = getHeight() - height2;
                height2 = getHeight();
            } else if (i9 != 1) {
                height = 0;
                if (i9 != 2) {
                    height2 = i9 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - height2) / 2;
                height2 = (getHeight() + height2) / 2;
            }
            if (com.google.android.material.tabs.TabLayout.this.f20891x.getBounds().width() > 0) {
                android.graphics.Rect bounds = com.google.android.material.tabs.TabLayout.this.f20891x.getBounds();
                com.google.android.material.tabs.TabLayout.this.f20891x.setBounds(bounds.left, height, bounds.right, height2);
                com.google.android.material.tabs.TabLayout.this.f20891x.draw(canvas);
            }
            super.draw(canvas);
        }

        void h(int i9, float f9) {
            com.google.android.material.tabs.TabLayout.this.f20854a = java.lang.Math.round(i9 + f9);
            android.animation.ValueAnimator valueAnimator = this.f20899a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f20899a.cancel();
            }
            j(getChildAt(i9), getChildAt(i9 + 1), f9);
        }

        void i(int i9) {
            android.graphics.Rect bounds = com.google.android.material.tabs.TabLayout.this.f20891x.getBounds();
            com.google.android.material.tabs.TabLayout.this.f20891x.setBounds(bounds.left, 0, bounds.right, i9);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
            super.onLayout(z9, i9, i10, i11, i12);
            android.animation.ValueAnimator valueAnimator = this.f20899a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                e();
            } else {
                k(false, com.google.android.material.tabs.TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i9, int i10) {
            super.onMeasure(i9, i10);
            if (android.view.View.MeasureSpec.getMode(i9) != 1073741824) {
                return;
            }
            com.google.android.material.tabs.TabLayout tabLayout = com.google.android.material.tabs.TabLayout.this;
            boolean z9 = true;
            if (tabLayout.f20867g1 == 1 || tabLayout.f20873j1 == 2) {
                int childCount = getChildCount();
                int i11 = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    android.view.View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        i11 = java.lang.Math.max(i11, childAt.getMeasuredWidth());
                    }
                }
                if (i11 <= 0) {
                    return;
                }
                if (i11 * childCount <= getMeasuredWidth() - (((int) com.google.android.material.internal.v.c(getContext(), 16)) * 2)) {
                    boolean z10 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        android.widget.LinearLayout.LayoutParams layoutParams = (android.widget.LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != i11 || layoutParams.weight != 0.0f) {
                            layoutParams.width = i11;
                            layoutParams.weight = 0.0f;
                            z10 = true;
                        }
                    }
                    z9 = z10;
                } else {
                    com.google.android.material.tabs.TabLayout tabLayout2 = com.google.android.material.tabs.TabLayout.this;
                    tabLayout2.f20867g1 = 0;
                    tabLayout2.F(false);
                }
                if (z9) {
                    super.onMeasure(i9, i10);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i9) {
            super.onRtlPropertiesChanged(i9);
            if (android.os.Build.VERSION.SDK_INT >= 23 || this.f20900b == i9) {
                return;
            }
            requestLayout();
            this.f20900b = i9;
        }
    }

    public static class f {

        /* renamed from: a, reason: collision with root package name */
        public com.google.android.material.tabs.TabLayout f20905a;

        public abstract android.graphics.drawable.Drawable a();

        public abstract int b();

        public abstract java.lang.CharSequence c();

        abstract void d();

        abstract void e();
    }

    public static class g implements androidx.viewpager.widget.ViewPager.j {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.ref.WeakReference f20906a;

        /* renamed from: b, reason: collision with root package name */
        private int f20907b;

        /* renamed from: c, reason: collision with root package name */
        private int f20908c;

        public g(com.google.android.material.tabs.TabLayout tabLayout) {
            this.f20906a = new java.lang.ref.WeakReference(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int i9, float f9, int i10) {
            com.google.android.material.tabs.TabLayout tabLayout = (com.google.android.material.tabs.TabLayout) this.f20906a.get();
            if (tabLayout != null) {
                int i11 = this.f20908c;
                boolean z9 = true;
                if (i11 == 2 && this.f20907b != 1) {
                    z9 = false;
                }
                boolean z10 = true;
                if (i11 == 2 && this.f20907b == 0) {
                    z10 = false;
                }
                tabLayout.A(i9, f9, z9, z10, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void b(int i9) {
            this.f20907b = this.f20908c;
            this.f20908c = i9;
            com.google.android.material.tabs.TabLayout tabLayout = (com.google.android.material.tabs.TabLayout) this.f20906a.get();
            if (tabLayout != null) {
                tabLayout.G(this.f20908c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void c(int i9) {
            com.google.android.material.tabs.TabLayout tabLayout = (com.google.android.material.tabs.TabLayout) this.f20906a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i9 || i9 >= tabLayout.getTabCount()) {
                return;
            }
            int i10 = this.f20908c;
            tabLayout.w(tabLayout.o(i9), i10 == 0 || (i10 == 2 && this.f20907b == 0));
        }

        void d() {
            this.f20908c = 0;
            this.f20907b = 0;
        }
    }

    public final class h extends android.widget.LinearLayout {

        /* renamed from: a, reason: collision with root package name */
        private android.graphics.drawable.Drawable f20909a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.tabs.TabLayout f20910b;

        /* JADX INFO: Access modifiers changed from: private */
        public void c(android.graphics.Canvas canvas) {
            android.graphics.drawable.Drawable drawable = this.f20909a;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f20909a.draw(canvas);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        public void g(android.content.Context context) {
            int i9 = this.f20910b.f20855a1;
            if (i9 != 0) {
                android.graphics.drawable.Drawable b9 = o.AbstractC3024a.b(context, i9);
                this.f20909a = b9;
                if (b9 != null && b9.isStateful()) {
                    this.f20909a.setState(getDrawableState());
                }
            } else {
                this.f20909a = null;
            }
            android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
            gradientDrawable.setColor(0);
            if (this.f20910b.f20889w != null) {
                android.graphics.drawable.GradientDrawable gradientDrawable2 = new android.graphics.drawable.GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                android.content.res.ColorStateList a9 = K4.b.a(this.f20910b.f20889w);
                boolean z9 = this.f20910b.f20880o1;
                if (z9) {
                    gradientDrawable = null;
                }
                gradientDrawable = new android.graphics.drawable.RippleDrawable(a9, gradientDrawable, z9 ? null : gradientDrawable2);
            }
            W.X.s0(this, gradientDrawable);
            this.f20910b.invalidate();
        }

        abstract int d();

        abstract int e();

        abstract void f();

        abstract void h();

        abstract void i();
    }

    public static class i implements com.google.android.material.tabs.TabLayout.d {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.viewpager.widget.ViewPager f20911a;

        public i(androidx.viewpager.widget.ViewPager viewPager) {
            this.f20911a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(com.google.android.material.tabs.TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(com.google.android.material.tabs.TabLayout.f fVar) {
            this.f20911a.setCurrentItem(fVar.b());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(com.google.android.material.tabs.TabLayout.f fVar) {
        }
    }

    public TabLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, w4.AbstractC3365a.f31209T);
    }

    private void C(androidx.viewpager.widget.ViewPager viewPager, boolean z9, boolean z10) {
        androidx.viewpager.widget.ViewPager viewPager2 = this.f20888v1;
        if (viewPager2 != null) {
            com.google.android.material.tabs.TabLayout.g gVar = this.f20890w1;
            if (gVar != null) {
                viewPager2.C(gVar);
            }
            com.google.android.material.tabs.TabLayout.b bVar = this.f20892x1;
            if (bVar != null) {
                this.f20888v1.B(bVar);
            }
        }
        com.google.android.material.tabs.TabLayout.c cVar = this.f20885t1;
        if (cVar != null) {
            u(cVar);
            this.f20885t1 = null;
        }
        if (viewPager != null) {
            this.f20888v1 = viewPager;
            if (this.f20890w1 == null) {
                this.f20890w1 = new com.google.android.material.tabs.TabLayout.g(this);
            }
            this.f20890w1.d();
            viewPager.b(this.f20890w1);
            com.google.android.material.tabs.TabLayout.i iVar = new com.google.android.material.tabs.TabLayout.i(viewPager);
            this.f20885t1 = iVar;
            d(iVar);
            viewPager.getAdapter();
            if (this.f20892x1 == null) {
                this.f20892x1 = new com.google.android.material.tabs.TabLayout.b();
            }
            this.f20892x1.b(z9);
            viewPager.a(this.f20892x1);
            y(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f20888v1 = null;
            x(null, false);
        }
        this.f20894y1 = z10;
    }

    private void D() {
        int size = this.f20856b.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((com.google.android.material.tabs.TabLayout.f) this.f20856b.get(i9)).e();
        }
    }

    private void E(android.widget.LinearLayout.LayoutParams layoutParams) {
        if (this.f20873j1 == 1 && this.f20867g1 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    private void e(android.view.View view) {
        throw new java.lang.IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void f(int i9) {
        if (i9 == -1) {
            return;
        }
        if (getWindowToken() == null || !W.X.T(this) || this.f20860d.d()) {
            y(i9, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int i10 = i(i9, 0.0f);
        if (scrollX != i10) {
            n();
            this.f20886u1.setIntValues(scrollX, i10);
            this.f20886u1.start();
        }
        this.f20860d.c(i9, this.f20869h1);
    }

    private void g(int i9) {
        if (i9 == 0) {
            android.util.Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i9 == 1) {
            this.f20860d.setGravity(1);
            return;
        } else if (i9 != 2) {
            return;
        }
        this.f20860d.setGravity(8388611);
    }

    private int getDefaultHeight() {
        int size = this.f20856b.size();
        for (int i9 = 0; i9 < size; i9++) {
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i9 = this.f20859c1;
        if (i9 != -1) {
            return i9;
        }
        int i10 = this.f20873j1;
        if (i10 == 0 || i10 == 2) {
            return this.f20863e1;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return java.lang.Math.max(0, ((this.f20860d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void h() {
        int i9 = this.f20873j1;
        W.X.C0(this.f20860d, (i9 == 0 || i9 == 2) ? java.lang.Math.max(0, this.f20865f1 - this.f20862e) : 0, 0, 0, 0);
        int i10 = this.f20873j1;
        if (i10 == 0) {
            g(this.f20867g1);
        } else if (i10 == 1 || i10 == 2) {
            if (this.f20867g1 == 2) {
                android.util.Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f20860d.setGravity(1);
        }
        F(true);
    }

    private int i(int i9, float f9) {
        android.view.View childAt;
        int i10 = this.f20873j1;
        if ((i10 != 0 && i10 != 2) || (childAt = this.f20860d.getChildAt(i9)) == null) {
            return 0;
        }
        int i11 = i9 + 1;
        android.view.View childAt2 = i11 < this.f20860d.getChildCount() ? this.f20860d.getChildAt(i11) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i12 = (int) ((width + width2) * 0.5f * f9);
        return W.X.C(this) == 0 ? left + i12 : left - i12;
    }

    private static android.content.res.ColorStateList j(int i9, int i10) {
        return new android.content.res.ColorStateList(new int[][]{android.widget.HorizontalScrollView.SELECTED_STATE_SET, android.widget.HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i10, i9});
    }

    private void k(com.google.android.material.tabs.TabLayout.f fVar) {
        for (int size = this.f20884s1.size() - 1; size >= 0; size--) {
            ((com.google.android.material.tabs.TabLayout.c) this.f20884s1.get(size)).a(fVar);
        }
    }

    private void l(com.google.android.material.tabs.TabLayout.f fVar) {
        for (int size = this.f20884s1.size() - 1; size >= 0; size--) {
            ((com.google.android.material.tabs.TabLayout.c) this.f20884s1.get(size)).b(fVar);
        }
    }

    private void m(com.google.android.material.tabs.TabLayout.f fVar) {
        for (int size = this.f20884s1.size() - 1; size >= 0; size--) {
            ((com.google.android.material.tabs.TabLayout.c) this.f20884s1.get(size)).c(fVar);
        }
    }

    private void n() {
        if (this.f20886u1 == null) {
            android.animation.ValueAnimator valueAnimator = new android.animation.ValueAnimator();
            this.f20886u1 = valueAnimator;
            valueAnimator.setInterpolator(this.f20882q1);
            this.f20886u1.setDuration(this.f20869h1);
            this.f20886u1.addUpdateListener(new com.google.android.material.tabs.TabLayout.a());
        }
    }

    private boolean p() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    private void setSelectedTabView(int i9) {
        int childCount = this.f20860d.getChildCount();
        if (i9 < childCount) {
            int i10 = 0;
            while (i10 < childCount) {
                android.view.View childAt = this.f20860d.getChildAt(i10);
                if ((i10 != i9 || childAt.isSelected()) && (i10 == i9 || !childAt.isSelected())) {
                    childAt.setSelected(i10 == i9);
                    childAt.setActivated(i10 == i9);
                } else {
                    childAt.setSelected(i10 == i9);
                    childAt.setActivated(i10 == i9);
                    if (childAt instanceof com.google.android.material.tabs.TabLayout.h) {
                        ((com.google.android.material.tabs.TabLayout.h) childAt).i();
                    }
                }
                i10++;
            }
        }
    }

    private void v(int i9) {
        this.f20860d.removeViewAt(i9);
        requestLayout();
    }

    void A(int i9, float f9, boolean z9, boolean z10, boolean z11) {
        int round = java.lang.Math.round(i9 + f9);
        if (round < 0 || round >= this.f20860d.getChildCount()) {
            return;
        }
        if (z10) {
            this.f20860d.h(i9, f9);
        }
        android.animation.ValueAnimator valueAnimator = this.f20886u1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f20886u1.cancel();
        }
        int i10 = i(i9, f9);
        int scrollX = getScrollX();
        boolean z12 = (i9 < getSelectedTabPosition() && i10 >= scrollX) || (i9 > getSelectedTabPosition() && i10 <= scrollX) || i9 == getSelectedTabPosition();
        if (W.X.C(this) == 1) {
            z12 = (i9 < getSelectedTabPosition() && i10 <= scrollX) || (i9 > getSelectedTabPosition() && i10 >= scrollX) || i9 == getSelectedTabPosition();
        }
        if (z12 || this.f20895z1 == 1 || z11) {
            if (i9 < 0) {
                i10 = 0;
            }
            scrollTo(i10, 0);
        }
        if (z9) {
            setSelectedTabView(round);
        }
    }

    public void B(androidx.viewpager.widget.ViewPager viewPager, boolean z9) {
        C(viewPager, z9, false);
    }

    void F(boolean z9) {
        for (int i9 = 0; i9 < this.f20860d.getChildCount(); i9++) {
            android.view.View childAt = this.f20860d.getChildAt(i9);
            childAt.setMinimumWidth(getTabMinWidth());
            E((android.widget.LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z9) {
                childAt.requestLayout();
            }
        }
    }

    void G(int i9) {
        this.f20895z1 = i9;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(android.view.View view) {
        e(view);
    }

    public void d(com.google.android.material.tabs.TabLayout.c cVar) {
        if (this.f20884s1.contains(cVar)) {
            return;
        }
        this.f20884s1.add(cVar);
    }

    public int getSelectedTabPosition() {
        return -1;
    }

    public int getTabCount() {
        return this.f20856b.size();
    }

    public int getTabGravity() {
        return this.f20867g1;
    }

    public android.content.res.ColorStateList getTabIconTint() {
        return this.f20887v;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f20879n1;
    }

    public int getTabIndicatorGravity() {
        return this.f20871i1;
    }

    int getTabMaxWidth() {
        return this.f20857b1;
    }

    public int getTabMode() {
        return this.f20873j1;
    }

    public android.content.res.ColorStateList getTabRippleColor() {
        return this.f20889w;
    }

    @androidx.annotation.NonNull
    public android.graphics.drawable.Drawable getTabSelectedIndicator() {
        return this.f20891x;
    }

    public android.content.res.ColorStateList getTabTextColors() {
        return this.f20876l;
    }

    public com.google.android.material.tabs.TabLayout.f o(int i9) {
        if (i9 < 0 || i9 >= getTabCount()) {
            return null;
        }
        return (com.google.android.material.tabs.TabLayout.f) this.f20856b.get(i9);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M4.h.e(this);
        if (this.f20888v1 == null) {
            android.view.ViewParent parent = getParent();
            if (parent instanceof androidx.viewpager.widget.ViewPager) {
                C((androidx.viewpager.widget.ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f20894y1) {
            setupWithViewPager(null);
            this.f20894y1 = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        for (int i9 = 0; i9 < this.f20860d.getChildCount(); i9++) {
            android.view.View childAt = this.f20860d.getChildAt(i9);
            if (childAt instanceof com.google.android.material.tabs.TabLayout.h) {
                ((com.google.android.material.tabs.TabLayout.h) childAt).c(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        X.I.K0(accessibilityNodeInfo).m0(X.I.e.a(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent motionEvent) {
        return p() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i9, int i10) {
        int round = java.lang.Math.round(com.google.android.material.internal.v.c(getContext(), getDefaultHeight()));
        int mode = android.view.View.MeasureSpec.getMode(i10);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i10 = android.view.View.MeasureSpec.makeMeasureSpec(round + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && android.view.View.MeasureSpec.getSize(i10) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = android.view.View.MeasureSpec.getSize(i9);
        if (android.view.View.MeasureSpec.getMode(i9) != 0) {
            int i11 = this.f20861d1;
            if (i11 <= 0) {
                i11 = (int) (size - com.google.android.material.internal.v.c(getContext(), 56));
            }
            this.f20857b1 = i11;
        }
        super.onMeasure(i9, i10);
        if (getChildCount() == 1) {
            android.view.View childAt = getChildAt(0);
            int i12 = this.f20873j1;
            if (i12 != 0) {
                if (i12 == 1) {
                    if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                        return;
                    }
                    childAt.measure(android.view.View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), android.view.ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
                }
                if (i12 != 2) {
                    return;
                }
            }
            if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(android.view.View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), android.view.ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || p()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public boolean q() {
        return this.f20877l1;
    }

    void r() {
        t();
    }

    protected boolean s(com.google.android.material.tabs.TabLayout.f fVar) {
        return f20848C1.a(fVar);
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        M4.h.d(this, f9);
    }

    public void setInlineLabel(boolean z9) {
        if (this.f20875k1 != z9) {
            this.f20875k1 = z9;
            for (int i9 = 0; i9 < this.f20860d.getChildCount(); i9++) {
                android.view.View childAt = this.f20860d.getChildAt(i9);
                if (childAt instanceof com.google.android.material.tabs.TabLayout.h) {
                    ((com.google.android.material.tabs.TabLayout.h) childAt).h();
                }
            }
            h();
        }
    }

    public void setInlineLabelResource(int i9) {
        setInlineLabel(getResources().getBoolean(i9));
    }

    @java.lang.Deprecated
    public void setOnTabSelectedListener(com.google.android.material.tabs.TabLayout.d dVar) {
        setOnTabSelectedListener((com.google.android.material.tabs.TabLayout.c) dVar);
    }

    void setScrollAnimatorListener(android.animation.Animator.AnimatorListener animatorListener) {
        n();
        this.f20886u1.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(android.graphics.drawable.Drawable drawable) {
        if (drawable == null) {
            drawable = new android.graphics.drawable.GradientDrawable();
        }
        android.graphics.drawable.Drawable mutate = N.a.r(drawable).mutate();
        this.f20891x = mutate;
        com.google.android.material.drawable.f.j(mutate, this.f20893y);
        int i9 = this.f20878m1;
        if (i9 == -1) {
            i9 = this.f20891x.getIntrinsicHeight();
        }
        this.f20860d.i(i9);
    }

    public void setSelectedTabIndicatorColor(int i9) {
        this.f20893y = i9;
        com.google.android.material.drawable.f.j(this.f20891x, i9);
        F(false);
    }

    public void setSelectedTabIndicatorGravity(int i9) {
        if (this.f20871i1 != i9) {
            this.f20871i1 = i9;
            W.X.f0(this.f20860d);
        }
    }

    @java.lang.Deprecated
    public void setSelectedTabIndicatorHeight(int i9) {
        this.f20878m1 = i9;
        this.f20860d.i(i9);
    }

    public void setTabGravity(int i9) {
        if (this.f20867g1 != i9) {
            this.f20867g1 = i9;
            h();
        }
    }

    public void setTabIconTint(android.content.res.ColorStateList colorStateList) {
        if (this.f20887v != colorStateList) {
            this.f20887v = colorStateList;
            D();
        }
    }

    public void setTabIconTintResource(int i9) {
        setTabIconTint(o.AbstractC3024a.a(getContext(), i9));
    }

    public void setTabIndicatorAnimationMode(int i9) {
        this.f20879n1 = i9;
        if (i9 == 0) {
            this.f20881p1 = new com.google.android.material.tabs.c();
            return;
        }
        if (i9 == 1) {
            this.f20881p1 = new com.google.android.material.tabs.a();
        } else {
            if (i9 == 2) {
                this.f20881p1 = new com.google.android.material.tabs.b();
                return;
            }
            throw new java.lang.IllegalArgumentException(i9 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z9) {
        this.f20877l1 = z9;
        this.f20860d.g();
        W.X.f0(this.f20860d);
    }

    public void setTabMode(int i9) {
        if (i9 != this.f20873j1) {
            this.f20873j1 = i9;
            h();
        }
    }

    public void setTabRippleColor(android.content.res.ColorStateList colorStateList) {
        if (this.f20889w != colorStateList) {
            this.f20889w = colorStateList;
            for (int i9 = 0; i9 < this.f20860d.getChildCount(); i9++) {
                android.view.View childAt = this.f20860d.getChildAt(i9);
                if (childAt instanceof com.google.android.material.tabs.TabLayout.h) {
                    ((com.google.android.material.tabs.TabLayout.h) childAt).g(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i9) {
        setTabRippleColor(o.AbstractC3024a.a(getContext(), i9));
    }

    public void setTabTextColors(android.content.res.ColorStateList colorStateList) {
        if (this.f20876l != colorStateList) {
            this.f20876l = colorStateList;
            D();
        }
    }

    @java.lang.Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        x(aVar, false);
    }

    public void setUnboundedRipple(boolean z9) {
        if (this.f20880o1 != z9) {
            this.f20880o1 = z9;
            for (int i9 = 0; i9 < this.f20860d.getChildCount(); i9++) {
                android.view.View childAt = this.f20860d.getChildAt(i9);
                if (childAt instanceof com.google.android.material.tabs.TabLayout.h) {
                    ((com.google.android.material.tabs.TabLayout.h) childAt).g(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i9) {
        setUnboundedRipple(getResources().getBoolean(i9));
    }

    public void setupWithViewPager(androidx.viewpager.widget.ViewPager viewPager) {
        B(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public void t() {
        for (int childCount = this.f20860d.getChildCount() - 1; childCount >= 0; childCount--) {
            v(childCount);
        }
        java.util.Iterator it = this.f20856b.iterator();
        while (it.hasNext()) {
            com.google.android.material.tabs.TabLayout.f fVar = (com.google.android.material.tabs.TabLayout.f) it.next();
            it.remove();
            fVar.d();
            s(fVar);
        }
        this.f20858c = null;
    }

    public void u(com.google.android.material.tabs.TabLayout.c cVar) {
        this.f20884s1.remove(cVar);
    }

    public void w(com.google.android.material.tabs.TabLayout.f fVar, boolean z9) {
        if (this.f20858c == fVar) {
            return;
        }
        if (z9) {
            f(-1);
        }
        this.f20858c = fVar;
    }

    void x(androidx.viewpager.widget.a aVar, boolean z9) {
        r();
    }

    public void y(int i9, float f9, boolean z9) {
        z(i9, f9, z9, true);
    }

    public void z(int i9, float f9, boolean z9, boolean z10) {
        A(i9, f9, z9, z10, true);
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
    public void addView(android.view.View view, int i9) {
        e(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public android.widget.FrameLayout.LayoutParams generateLayoutParams(android.util.AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @java.lang.Deprecated
    public void setOnTabSelectedListener(com.google.android.material.tabs.TabLayout.c cVar) {
        com.google.android.material.tabs.TabLayout.c cVar2 = this.f20883r1;
        if (cVar2 != null) {
            u(cVar2);
        }
        this.f20883r1 = cVar;
        if (cVar != null) {
            d(cVar);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(android.view.View view, android.view.ViewGroup.LayoutParams layoutParams) {
        e(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(android.view.View view, int i9, android.view.ViewGroup.LayoutParams layoutParams) {
        e(view);
    }

    public void setSelectedTabIndicator(int i9) {
        if (i9 != 0) {
            setSelectedTabIndicator(o.AbstractC3024a.b(getContext(), i9));
        } else {
            setSelectedTabIndicator((android.graphics.drawable.Drawable) null);
        }
    }
}
