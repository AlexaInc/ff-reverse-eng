package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.AbstractC0783a {

    /* renamed from: W0, reason: collision with root package name */
    private int f7597W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f7598X0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f7599Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private int f7600Z0;

    /* renamed from: i, reason: collision with root package name */
    private java.lang.CharSequence f7601i;

    /* renamed from: j, reason: collision with root package name */
    private java.lang.CharSequence f7602j;

    /* renamed from: k, reason: collision with root package name */
    private android.view.View f7603k;

    /* renamed from: l, reason: collision with root package name */
    private android.view.View f7604l;

    /* renamed from: v, reason: collision with root package name */
    private android.view.View f7605v;

    /* renamed from: w, reason: collision with root package name */
    private android.widget.LinearLayout f7606w;

    /* renamed from: x, reason: collision with root package name */
    private android.widget.TextView f7607x;

    /* renamed from: y, reason: collision with root package name */
    private android.widget.TextView f7608y;

    class a implements android.view.View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f7609a;

        a(androidx.appcompat.view.b bVar) {
            this.f7609a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            this.f7609a.c();
        }
    }

    public ActionBarContextView(android.content.Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f7606w == null) {
            android.view.LayoutInflater.from(getContext()).inflate(n.AbstractC2966g.f29061a, this);
            android.widget.LinearLayout linearLayout = (android.widget.LinearLayout) getChildAt(getChildCount() - 1);
            this.f7606w = linearLayout;
            this.f7607x = (android.widget.TextView) linearLayout.findViewById(n.AbstractC2965f.f29039e);
            this.f7608y = (android.widget.TextView) this.f7606w.findViewById(n.AbstractC2965f.f29038d);
            if (this.f7597W0 != 0) {
                this.f7607x.setTextAppearance(getContext(), this.f7597W0);
            }
            if (this.f7598X0 != 0) {
                this.f7608y.setTextAppearance(getContext(), this.f7598X0);
            }
        }
        this.f7607x.setText(this.f7601i);
        this.f7608y.setText(this.f7602j);
        boolean isEmpty = android.text.TextUtils.isEmpty(this.f7601i);
        boolean isEmpty2 = android.text.TextUtils.isEmpty(this.f7602j);
        this.f7608y.setVisibility(!isEmpty2 ? 0 : 8);
        this.f7606w.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f7606w.getParent() == null) {
            addView(this.f7606w);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0783a
    public /* bridge */ /* synthetic */ W.C0671f0 f(int i9, long j9) {
        return super.f(i9, j9);
    }

    public void g() {
        if (this.f7603k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new android.view.ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet attributeSet) {
        return new android.view.ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0783a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0783a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public java.lang.CharSequence getSubtitle() {
        return this.f7602j;
    }

    public java.lang.CharSequence getTitle() {
        return this.f7601i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        android.view.View view = this.f7603k;
        if (view == null) {
            android.view.View inflate = android.view.LayoutInflater.from(getContext()).inflate(this.f7600Z0, (android.view.ViewGroup) this, false);
            this.f7603k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f7603k);
        }
        android.view.View findViewById = this.f7603k.findViewById(n.AbstractC2965f.f29043i);
        this.f7604l = findViewById;
        findViewById.setOnClickListener(new androidx.appcompat.widget.ActionBarContextView.a(bVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter = this.f8132d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.y();
        }
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter2 = new androidx.appcompat.widget.ActionMenuPresenter(getContext());
        this.f8132d = actionMenuPresenter2;
        actionMenuPresenter2.J(true);
        android.view.ViewGroup.LayoutParams layoutParams = new android.view.ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f8132d, this.f8130b);
        androidx.appcompat.widget.ActionMenuView actionMenuView = (androidx.appcompat.widget.ActionMenuView) this.f8132d.o(this);
        this.f8131c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f8131c, layoutParams);
    }

    public boolean j() {
        return this.f7599Y0;
    }

    public void k() {
        removeAllViews();
        this.f7605v = null;
        this.f8131c = null;
        this.f8132d = null;
        android.view.View view = this.f7604l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter = this.f8132d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter = this.f8132d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
            this.f8132d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0783a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(android.view.MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        boolean b9 = androidx.appcompat.widget.h0.b(this);
        int paddingRight = b9 ? (i11 - i9) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
        android.view.View view = this.f7603k;
        if (view != null && view.getVisibility() != 8) {
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) this.f7603k.getLayoutParams();
            int i13 = b9 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i14 = b9 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int d9 = androidx.appcompat.widget.AbstractC0783a.d(paddingRight, i13, b9);
            paddingRight = androidx.appcompat.widget.AbstractC0783a.d(d9 + e(this.f7603k, d9, paddingTop, paddingTop2, b9), i14, b9);
        }
        int i15 = paddingRight;
        android.widget.LinearLayout linearLayout = this.f7606w;
        if (linearLayout != null && this.f7605v == null && linearLayout.getVisibility() != 8) {
            i15 += e(this.f7606w, i15, paddingTop, paddingTop2, b9);
        }
        android.view.View view2 = this.f7605v;
        if (view2 != null) {
            e(view2, i15, paddingTop, paddingTop2, b9);
        }
        int paddingLeft = b9 ? getPaddingLeft() : (i11 - i9) - getPaddingRight();
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8131c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b9);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        if (android.view.View.MeasureSpec.getMode(i9) != 1073741824) {
            throw new java.lang.IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (android.view.View.MeasureSpec.getMode(i10) == 0) {
            throw new java.lang.IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = android.view.View.MeasureSpec.getSize(i9);
        int i11 = this.f8133e;
        if (i11 <= 0) {
            i11 = android.view.View.MeasureSpec.getSize(i10);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i12 = i11 - paddingTop;
        int makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        android.view.View view = this.f7603k;
        if (view != null) {
            int c9 = c(view, paddingLeft, makeMeasureSpec, 0);
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) this.f7603k.getLayoutParams();
            paddingLeft = c9 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8131c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f8131c, paddingLeft, makeMeasureSpec, 0);
        }
        android.widget.LinearLayout linearLayout = this.f7606w;
        if (linearLayout != null && this.f7605v == null) {
            if (this.f7599Y0) {
                this.f7606w.measure(android.view.View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f7606w.getMeasuredWidth();
                boolean z9 = measuredWidth <= paddingLeft;
                if (z9) {
                    paddingLeft -= measuredWidth;
                }
                this.f7606w.setVisibility(z9 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
            }
        }
        android.view.View view2 = this.f7605v;
        if (view2 != null) {
            android.view.ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i13 = layoutParams.width;
            int i14 = i13 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i13 >= 0) {
                paddingLeft = java.lang.Math.min(i13, paddingLeft);
            }
            int i15 = layoutParams.height;
            int i16 = i15 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i15 >= 0) {
                i12 = java.lang.Math.min(i15, i12);
            }
            this.f7605v.measure(android.view.View.MeasureSpec.makeMeasureSpec(paddingLeft, i14), android.view.View.MeasureSpec.makeMeasureSpec(i12, i16));
        }
        if (this.f8133e > 0) {
            setMeasuredDimension(size, i11);
            return;
        }
        int childCount = getChildCount();
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            int measuredHeight = getChildAt(i18).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i17) {
                i17 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i17);
    }

    @Override // androidx.appcompat.widget.AbstractC0783a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0783a
    public void setContentHeight(int i9) {
        this.f8133e = i9;
    }

    public void setCustomView(android.view.View view) {
        android.widget.LinearLayout linearLayout;
        android.view.View view2 = this.f7605v;
        if (view2 != null) {
            removeView(view2);
        }
        this.f7605v = view;
        if (view != null && (linearLayout = this.f7606w) != null) {
            removeView(linearLayout);
            this.f7606w = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(java.lang.CharSequence charSequence) {
        this.f7602j = charSequence;
        i();
    }

    public void setTitle(java.lang.CharSequence charSequence) {
        this.f7601i = charSequence;
        i();
        W.X.r0(this, charSequence);
    }

    public void setTitleOptional(boolean z9) {
        if (z9 != this.f7599Y0) {
            requestLayout();
        }
        this.f7599Y0 = z9;
    }

    @Override // androidx.appcompat.widget.AbstractC0783a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i9) {
        super.setVisibility(i9);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28932g);
    }

    public ActionBarContextView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(context, attributeSet, n.j.f29343y, i9, 0);
        setBackground(v9.g(n.j.f29348z));
        this.f7597W0 = v9.n(n.j.f29114D, 0);
        this.f7598X0 = v9.n(n.j.f29109C, 0);
        this.f8133e = v9.m(n.j.f29104B, 0);
        this.f7600Z0 = v9.n(n.j.f29099A, n.AbstractC2966g.f29064d);
        v9.x();
    }
}
