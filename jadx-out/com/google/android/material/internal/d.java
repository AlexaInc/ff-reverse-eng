package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d extends androidx.appcompat.widget.I {

    /* renamed from: W0, reason: collision with root package name */
    private final android.graphics.Rect f20726W0;

    /* renamed from: X0, reason: collision with root package name */
    private final android.graphics.Rect f20727X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f20728Y0;

    /* renamed from: Z0, reason: collision with root package name */
    protected boolean f20729Z0;

    /* renamed from: a1, reason: collision with root package name */
    boolean f20730a1;

    /* renamed from: y, reason: collision with root package name */
    private android.graphics.drawable.Drawable f20731y;

    public d(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f20726W0 = new android.graphics.Rect();
        this.f20727X0 = new android.graphics.Rect();
        this.f20728Y0 = 119;
        this.f20729Z0 = true;
        this.f20730a1 = false;
        android.content.res.TypedArray i10 = com.google.android.material.internal.s.i(context, attributeSet, w4.j.f31521J1, i9, 0, new int[0]);
        this.f20728Y0 = i10.getInt(w4.j.f31537L1, this.f20728Y0);
        android.graphics.drawable.Drawable drawable = i10.getDrawable(w4.j.f31529K1);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f20729Z0 = i10.getBoolean(w4.j.f31545M1, true);
        i10.recycle();
    }

    @Override // android.view.View
    public void draw(android.graphics.Canvas canvas) {
        super.draw(canvas);
        android.graphics.drawable.Drawable drawable = this.f20731y;
        if (drawable != null) {
            if (this.f20730a1) {
                this.f20730a1 = false;
                android.graphics.Rect rect = this.f20726W0;
                android.graphics.Rect rect2 = this.f20727X0;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f20729Z0) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                android.view.Gravity.apply(this.f20728Y0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        android.graphics.drawable.Drawable drawable = this.f20731y;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        android.graphics.drawable.Drawable drawable = this.f20731y;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f20731y.setState(getDrawableState());
    }

    @Override // android.view.View
    public android.graphics.drawable.Drawable getForeground() {
        return this.f20731y;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f20728Y0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        android.graphics.drawable.Drawable drawable = this.f20731y;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.I, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        super.onLayout(z9, i9, i10, i11, i12);
        this.f20730a1 = z9 | this.f20730a1;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.f20730a1 = true;
    }

    @Override // android.view.View
    public void setForeground(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.f20731y;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f20731y);
            }
            this.f20731y = drawable;
            this.f20730a1 = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f20728Y0 == 119) {
                    drawable.getPadding(new android.graphics.Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i9) {
        if (this.f20728Y0 != i9) {
            if ((8388615 & i9) == 0) {
                i9 |= 8388611;
            }
            if ((i9 & 112) == 0) {
                i9 |= 48;
            }
            this.f20728Y0 = i9;
            if (i9 == 119 && this.f20731y != null) {
                this.f20731y.getPadding(new android.graphics.Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(android.graphics.drawable.Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f20731y;
    }
}
