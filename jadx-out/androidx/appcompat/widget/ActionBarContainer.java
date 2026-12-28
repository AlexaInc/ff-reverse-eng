package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ActionBarContainer extends android.widget.FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private boolean f7587a;

    /* renamed from: b, reason: collision with root package name */
    private android.view.View f7588b;

    /* renamed from: c, reason: collision with root package name */
    private android.view.View f7589c;

    /* renamed from: d, reason: collision with root package name */
    private android.view.View f7590d;

    /* renamed from: e, reason: collision with root package name */
    android.graphics.drawable.Drawable f7591e;

    /* renamed from: f, reason: collision with root package name */
    android.graphics.drawable.Drawable f7592f;

    /* renamed from: g, reason: collision with root package name */
    android.graphics.drawable.Drawable f7593g;

    /* renamed from: h, reason: collision with root package name */
    boolean f7594h;

    /* renamed from: i, reason: collision with root package name */
    boolean f7595i;

    /* renamed from: j, reason: collision with root package name */
    private int f7596j;

    private static class a {
        public static void a(androidx.appcompat.widget.ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new androidx.appcompat.widget.C0784b(this));
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f29223a);
        this.f7591e = obtainStyledAttributes.getDrawable(n.j.f29228b);
        this.f7592f = obtainStyledAttributes.getDrawable(n.j.f29238d);
        this.f7596j = obtainStyledAttributes.getDimensionPixelSize(n.j.f29268j, -1);
        boolean z9 = true;
        if (getId() == n.AbstractC2965f.f29026H) {
            this.f7594h = true;
            this.f7593g = obtainStyledAttributes.getDrawable(n.j.f29233c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f7594h ? this.f7591e != null || this.f7592f != null : this.f7593g != null) {
            z9 = false;
        }
        setWillNotDraw(z9);
    }

    private int a(android.view.View view) {
        android.widget.FrameLayout.LayoutParams layoutParams = (android.widget.FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(android.view.View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        android.graphics.drawable.Drawable drawable = this.f7591e;
        if (drawable != null && drawable.isStateful()) {
            this.f7591e.setState(getDrawableState());
        }
        android.graphics.drawable.Drawable drawable2 = this.f7592f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f7592f.setState(getDrawableState());
        }
        android.graphics.drawable.Drawable drawable3 = this.f7593g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f7593g.setState(getDrawableState());
    }

    public android.view.View getTabContainer() {
        return this.f7588b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        android.graphics.drawable.Drawable drawable = this.f7591e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        android.graphics.drawable.Drawable drawable2 = this.f7592f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        android.graphics.drawable.Drawable drawable3 = this.f7593g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f7589c = findViewById(n.AbstractC2965f.f29035a);
        this.f7590d = findViewById(n.AbstractC2965f.f29040f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(android.view.MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent motionEvent) {
        return this.f7587a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        android.graphics.drawable.Drawable drawable;
        super.onLayout(z9, i9, i10, i11, i12);
        android.view.View view = this.f7588b;
        boolean z10 = true;
        boolean z11 = false;
        boolean z12 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            android.widget.FrameLayout.LayoutParams layoutParams = (android.widget.FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i13 = layoutParams.bottomMargin;
            view.layout(i9, measuredHeight2 - i13, i11, measuredHeight - i13);
        }
        if (this.f7594h) {
            android.graphics.drawable.Drawable drawable2 = this.f7593g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z10 = false;
            }
        } else {
            if (this.f7591e != null) {
                if (this.f7589c.getVisibility() == 0) {
                    this.f7591e.setBounds(this.f7589c.getLeft(), this.f7589c.getTop(), this.f7589c.getRight(), this.f7589c.getBottom());
                } else {
                    android.view.View view2 = this.f7590d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f7591e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f7591e.setBounds(this.f7590d.getLeft(), this.f7590d.getTop(), this.f7590d.getRight(), this.f7590d.getBottom());
                    }
                }
                z11 = true;
            }
            this.f7595i = z12;
            if (!z12 || (drawable = this.f7592f) == null) {
                z10 = z11;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z10) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        int i11;
        if (this.f7589c == null && android.view.View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE && (i11 = this.f7596j) >= 0) {
            i10 = android.view.View.MeasureSpec.makeMeasureSpec(java.lang.Math.min(i11, android.view.View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE);
        }
        super.onMeasure(i9, i10);
        if (this.f7589c == null) {
            return;
        }
        int mode = android.view.View.MeasureSpec.getMode(i10);
        android.view.View view = this.f7588b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), java.lang.Math.min((!b(this.f7589c) ? a(this.f7589c) : !b(this.f7590d) ? a(this.f7590d) : 0) + a(this.f7588b), mode == Integer.MIN_VALUE ? android.view.View.MeasureSpec.getSize(i10) : com.google.protobuf.Reader.READ_DONE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.f7591e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f7591e);
        }
        this.f7591e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            android.view.View view = this.f7589c;
            if (view != null) {
                this.f7591e.setBounds(view.getLeft(), this.f7589c.getTop(), this.f7589c.getRight(), this.f7589c.getBottom());
            }
        }
        boolean z9 = false;
        if (!this.f7594h ? !(this.f7591e != null || this.f7592f != null) : this.f7593g == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        androidx.appcompat.widget.ActionBarContainer.a.a(this);
    }

    public void setSplitBackground(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2;
        android.graphics.drawable.Drawable drawable3 = this.f7593g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f7593g);
        }
        this.f7593g = drawable;
        boolean z9 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7594h && (drawable2 = this.f7593g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f7594h ? !(this.f7591e != null || this.f7592f != null) : this.f7593g == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        androidx.appcompat.widget.ActionBarContainer.a.a(this);
    }

    public void setStackedBackground(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2;
        android.graphics.drawable.Drawable drawable3 = this.f7592f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f7592f);
        }
        this.f7592f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7595i && (drawable2 = this.f7592f) != null) {
                drawable2.setBounds(this.f7588b.getLeft(), this.f7588b.getTop(), this.f7588b.getRight(), this.f7588b.getBottom());
            }
        }
        boolean z9 = false;
        if (!this.f7594h ? !(this.f7591e != null || this.f7592f != null) : this.f7593g == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        androidx.appcompat.widget.ActionBarContainer.a.a(this);
    }

    public void setTabContainer(androidx.appcompat.widget.P p9) {
        android.view.View view = this.f7588b;
        if (view != null) {
            removeView(view);
        }
        this.f7588b = p9;
    }

    public void setTransitioning(boolean z9) {
        this.f7587a = z9;
        setDescendantFocusability(z9 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z9 = i9 == 0;
        android.graphics.drawable.Drawable drawable = this.f7591e;
        if (drawable != null) {
            drawable.setVisible(z9, false);
        }
        android.graphics.drawable.Drawable drawable2 = this.f7592f;
        if (drawable2 != null) {
            drawable2.setVisible(z9, false);
        }
        android.graphics.drawable.Drawable drawable3 = this.f7593g;
        if (drawable3 != null) {
            drawable3.setVisible(z9, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.ActionMode startActionModeForChild(android.view.View view, android.view.ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(android.graphics.drawable.Drawable drawable) {
        if (drawable == this.f7591e && !this.f7594h) {
            return true;
        }
        if (drawable == this.f7592f && this.f7595i) {
            return true;
        }
        return (drawable == this.f7593g && this.f7594h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.ActionMode startActionModeForChild(android.view.View view, android.view.ActionMode.Callback callback, int i9) {
        if (i9 != 0) {
            return super.startActionModeForChild(view, callback, i9);
        }
        return null;
    }
}
