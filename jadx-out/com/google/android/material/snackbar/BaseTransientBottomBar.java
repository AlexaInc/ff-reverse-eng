package com.google.android.material.snackbar;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class BaseTransientBottomBar {

    /* renamed from: a, reason: collision with root package name */
    private static final android.animation.TimeInterpolator f20819a = x4.AbstractC3444a.f32275b;

    /* renamed from: b, reason: collision with root package name */
    private static final android.animation.TimeInterpolator f20820b = x4.AbstractC3444a.f32274a;

    /* renamed from: c, reason: collision with root package name */
    private static final android.animation.TimeInterpolator f20821c = x4.AbstractC3444a.f32277d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f20823e = false;

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f20824f = {w4.AbstractC3365a.f31202M};

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.String f20825g = com.google.android.material.snackbar.BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: d, reason: collision with root package name */
    static final android.os.Handler f20822d = new android.os.Handler(android.os.Looper.getMainLooper(), new com.google.android.material.snackbar.BaseTransientBottomBar.a());

    public static class Behavior extends com.google.android.material.behavior.SwipeDismissBehavior<android.view.View> {

        /* renamed from: k, reason: collision with root package name */
        private final com.google.android.material.snackbar.BaseTransientBottomBar.b f20826k = new com.google.android.material.snackbar.BaseTransientBottomBar.b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(android.view.View view) {
            return this.f20826k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
            this.f20826k.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    class a implements android.os.Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message message) {
            int i9 = message.what;
            if (i9 == 0) {
                android.support.v4.media.session.b.a(message.obj);
                throw null;
            }
            if (i9 != 1) {
                return false;
            }
            android.support.v4.media.session.b.a(message.obj);
            throw null;
        }
    }

    public static class b {
        public b(com.google.android.material.behavior.SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(android.view.View view) {
            return view instanceof com.google.android.material.snackbar.BaseTransientBottomBar.c;
        }

        public void b(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.b().e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.b().f(null);
            }
        }
    }

    protected static class c extends android.widget.FrameLayout {

        /* renamed from: k, reason: collision with root package name */
        private static final android.view.View.OnTouchListener f20827k = new com.google.android.material.snackbar.BaseTransientBottomBar.c.a();

        /* renamed from: a, reason: collision with root package name */
        M4.k f20828a;

        /* renamed from: b, reason: collision with root package name */
        private int f20829b;

        /* renamed from: c, reason: collision with root package name */
        private final float f20830c;

        /* renamed from: d, reason: collision with root package name */
        private final float f20831d;

        /* renamed from: e, reason: collision with root package name */
        private final int f20832e;

        /* renamed from: f, reason: collision with root package name */
        private final int f20833f;

        /* renamed from: g, reason: collision with root package name */
        private android.content.res.ColorStateList f20834g;

        /* renamed from: h, reason: collision with root package name */
        private android.graphics.PorterDuff.Mode f20835h;

        /* renamed from: i, reason: collision with root package name */
        private android.graphics.Rect f20836i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f20837j;

        class a implements android.view.View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return true;
            }
        }

        protected c(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(P4.a.c(context, attributeSet, 0, 0), attributeSet);
            android.content.Context context2 = getContext();
            android.content.res.TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, w4.j.f31572P4);
            if (obtainStyledAttributes.hasValue(w4.j.f31628W4)) {
                W.X.w0(this, obtainStyledAttributes.getDimensionPixelSize(w4.j.f31628W4, 0));
            }
            this.f20829b = obtainStyledAttributes.getInt(w4.j.f31596S4, 0);
            if (obtainStyledAttributes.hasValue(w4.j.f31644Y4) || obtainStyledAttributes.hasValue(w4.j.f31652Z4)) {
                this.f20828a = M4.k.e(context2, attributeSet, 0, 0).m();
            }
            this.f20830c = obtainStyledAttributes.getFloat(w4.j.f31604T4, 1.0f);
            setBackgroundTintList(J4.c.a(context2, obtainStyledAttributes, w4.j.f31612U4));
            setBackgroundTintMode(com.google.android.material.internal.v.i(obtainStyledAttributes.getInt(w4.j.f31620V4, -1), android.graphics.PorterDuff.Mode.SRC_IN));
            this.f20831d = obtainStyledAttributes.getFloat(w4.j.f31588R4, 1.0f);
            this.f20832e = obtainStyledAttributes.getDimensionPixelSize(w4.j.f31580Q4, -1);
            this.f20833f = obtainStyledAttributes.getDimensionPixelSize(w4.j.f31636X4, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f20827k);
            setFocusable(true);
            if (getBackground() == null) {
                W.X.s0(this, a());
            }
        }

        private android.graphics.drawable.Drawable a() {
            int l9 = C4.a.l(this, w4.AbstractC3365a.f31227l, w4.AbstractC3365a.f31224i, getBackgroundOverlayColorAlpha());
            M4.k kVar = this.f20828a;
            android.graphics.drawable.Drawable d9 = kVar != null ? com.google.android.material.snackbar.BaseTransientBottomBar.d(l9, kVar) : com.google.android.material.snackbar.BaseTransientBottomBar.c(l9, getResources());
            if (this.f20834g == null) {
                return N.a.r(d9);
            }
            android.graphics.drawable.Drawable r9 = N.a.r(d9);
            N.a.o(r9, this.f20834g);
            return r9;
        }

        private void b(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f20836i = new android.graphics.Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        }

        float getActionTextColorAlpha() {
            return this.f20831d;
        }

        int getAnimationMode() {
            return this.f20829b;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f20830c;
        }

        int getMaxInlineActionWidth() {
            return this.f20833f;
        }

        int getMaxWidth() {
            return this.f20832e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            W.X.l0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
            super.onLayout(z9, i9, i10, i11, i12);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i9, int i10) {
            super.onMeasure(i9, i10);
            if (this.f20832e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i11 = this.f20832e;
                if (measuredWidth > i11) {
                    super.onMeasure(android.view.View.MeasureSpec.makeMeasureSpec(i11, 1073741824), i10);
                }
            }
        }

        void setAnimationMode(int i9) {
            this.f20829b = i9;
        }

        @Override // android.view.View
        public void setBackground(android.graphics.drawable.Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
            if (drawable != null && this.f20834g != null) {
                drawable = N.a.r(drawable.mutate());
                N.a.o(drawable, this.f20834g);
                N.a.p(drawable, this.f20835h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(android.content.res.ColorStateList colorStateList) {
            this.f20834g = colorStateList;
            if (getBackground() != null) {
                android.graphics.drawable.Drawable r9 = N.a.r(getBackground().mutate());
                N.a.o(r9, colorStateList);
                N.a.p(r9, this.f20835h);
                if (r9 != getBackground()) {
                    super.setBackgroundDrawable(r9);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(android.graphics.PorterDuff.Mode mode) {
            this.f20835h = mode;
            if (getBackground() != null) {
                android.graphics.drawable.Drawable r9 = N.a.r(getBackground().mutate());
                N.a.p(r9, mode);
                if (r9 != getBackground()) {
                    super.setBackgroundDrawable(r9);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f20837j || !(layoutParams instanceof android.view.ViewGroup.MarginLayoutParams)) {
                return;
            }
            b((android.view.ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(android.view.View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f20827k);
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static android.graphics.drawable.GradientDrawable c(int i9, android.content.res.Resources resources) {
        float dimension = resources.getDimension(w4.AbstractC3367c.f31272Y);
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i9);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static M4.g d(int i9, M4.k kVar) {
        M4.g gVar = new M4.g(kVar);
        gVar.U(android.content.res.ColorStateList.valueOf(i9));
        return gVar;
    }
}
