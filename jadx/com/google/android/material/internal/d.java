package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.I;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d extends I {

    /* renamed from: W0, reason: collision with root package name */
    private final Rect f17643W0;

    /* renamed from: X0, reason: collision with root package name */
    private final Rect f17644X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f17645Y0;

    /* renamed from: Z0, reason: collision with root package name */
    protected boolean f17646Z0;

    /* renamed from: a1, reason: collision with root package name */
    boolean f17647a1;

    /* renamed from: y, reason: collision with root package name */
    private Drawable f17648y;

    public d(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f17643W0 = new Rect();
        this.f17644X0 = new Rect();
        this.f17645Y0 = 119;
        this.f17646Z0 = true;
        this.f17647a1 = false;
        TypedArray i6 = s.i(context, attributeSet, w4.j.f23583J1, i5, 0, new int[0]);
        this.f17645Y0 = i6.getInt(w4.j.f23595L1, this.f17645Y0);
        Drawable drawable = i6.getDrawable(w4.j.f23589K1);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f17646Z0 = i6.getBoolean(w4.j.f23601M1, true);
        i6.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f17648y;
        if (drawable != null) {
            if (this.f17647a1) {
                this.f17647a1 = false;
                Rect rect = this.f17643W0;
                Rect rect2 = this.f17644X0;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f17646Z0) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f17645Y0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f5, float f6) {
        super.drawableHotspotChanged(f5, f6);
        Drawable drawable = this.f17648y;
        if (drawable != null) {
            drawable.setHotspot(f5, f6);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f17648y;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f17648y.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f17648y;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f17645Y0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f17648y;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.I, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        this.f17647a1 = z5 | this.f17647a1;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        this.f17647a1 = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f17648y;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f17648y);
            }
            this.f17648y = drawable;
            this.f17647a1 = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f17645Y0 == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i5) {
        if (this.f17645Y0 != i5) {
            if ((8388615 & i5) == 0) {
                i5 |= 8388611;
            }
            if ((i5 & 112) == 0) {
                i5 |= 48;
            }
            this.f17645Y0 = i5;
            if (i5 == 119 && this.f17648y != null) {
                this.f17648y.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f17648y;
    }
}
