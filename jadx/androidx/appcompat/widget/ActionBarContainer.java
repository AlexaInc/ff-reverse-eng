package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import n.AbstractC2191f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private boolean f4644a;

    /* renamed from: b, reason: collision with root package name */
    private View f4645b;

    /* renamed from: c, reason: collision with root package name */
    private View f4646c;

    /* renamed from: d, reason: collision with root package name */
    private View f4647d;

    /* renamed from: e, reason: collision with root package name */
    Drawable f4648e;

    /* renamed from: f, reason: collision with root package name */
    Drawable f4649f;

    /* renamed from: g, reason: collision with root package name */
    Drawable f4650g;

    /* renamed from: h, reason: collision with root package name */
    boolean f4651h;

    /* renamed from: i, reason: collision with root package name */
    boolean f4652i;

    /* renamed from: j, reason: collision with root package name */
    private int f4653j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0446b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f22215a);
        this.f4648e = obtainStyledAttributes.getDrawable(n.j.f22220b);
        this.f4649f = obtainStyledAttributes.getDrawable(n.j.f22230d);
        this.f4653j = obtainStyledAttributes.getDimensionPixelSize(n.j.f22260j, -1);
        boolean z5 = true;
        if (getId() == AbstractC2191f.f22018H) {
            this.f4651h = true;
            this.f4650g = obtainStyledAttributes.getDrawable(n.j.f22225c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f4651h ? this.f4648e != null || this.f4649f != null : this.f4650g != null) {
            z5 = false;
        }
        setWillNotDraw(z5);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4648e;
        if (drawable != null && drawable.isStateful()) {
            this.f4648e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f4649f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f4649f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f4650g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f4650g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f4645b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f4648e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f4649f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f4650g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f4646c = findViewById(AbstractC2191f.f22027a);
        this.f4647d = findViewById(AbstractC2191f.f22032f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f4644a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        Drawable drawable;
        super.onLayout(z5, i5, i6, i7, i8);
        View view = this.f4645b;
        boolean z6 = true;
        boolean z7 = false;
        boolean z8 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i9 = layoutParams.bottomMargin;
            view.layout(i5, measuredHeight2 - i9, i7, measuredHeight - i9);
        }
        if (this.f4651h) {
            Drawable drawable2 = this.f4650g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = false;
            }
        } else {
            if (this.f4648e != null) {
                if (this.f4646c.getVisibility() == 0) {
                    this.f4648e.setBounds(this.f4646c.getLeft(), this.f4646c.getTop(), this.f4646c.getRight(), this.f4646c.getBottom());
                } else {
                    View view2 = this.f4647d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f4648e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f4648e.setBounds(this.f4647d.getLeft(), this.f4647d.getTop(), this.f4647d.getRight(), this.f4647d.getBottom());
                    }
                }
                z7 = true;
            }
            this.f4652i = z8;
            if (!z8 || (drawable = this.f4649f) == null) {
                z6 = z7;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i5, int i6) {
        int i7;
        if (this.f4646c == null && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE && (i7 = this.f4653j) >= 0) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i7, View.MeasureSpec.getSize(i6)), Integer.MIN_VALUE);
        }
        super.onMeasure(i5, i6);
        if (this.f4646c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        View view = this.f4645b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!b(this.f4646c) ? a(this.f4646c) : !b(this.f4647d) ? a(this.f4647d) : 0) + a(this.f4645b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i6) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f4648e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f4648e);
        }
        this.f4648e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f4646c;
            if (view != null) {
                this.f4648e.setBounds(view.getLeft(), this.f4646c.getTop(), this.f4646c.getRight(), this.f4646c.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f4651h ? !(this.f4648e != null || this.f4649f != null) : this.f4650g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f4650g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f4650g);
        }
        this.f4650g = drawable;
        boolean z5 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f4651h && (drawable2 = this.f4650g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f4651h ? !(this.f4648e != null || this.f4649f != null) : this.f4650g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f4649f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f4649f);
        }
        this.f4649f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f4652i && (drawable2 = this.f4649f) != null) {
                drawable2.setBounds(this.f4645b.getLeft(), this.f4645b.getTop(), this.f4645b.getRight(), this.f4645b.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f4651h ? !(this.f4648e != null || this.f4649f != null) : this.f4650g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(P p5) {
        View view = this.f4645b;
        if (view != null) {
            removeView(view);
        }
        this.f4645b = p5;
    }

    public void setTransitioning(boolean z5) {
        this.f4644a = z5;
        setDescendantFocusability(z5 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z5 = i5 == 0;
        Drawable drawable = this.f4648e;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
        Drawable drawable2 = this.f4649f;
        if (drawable2 != null) {
            drawable2.setVisible(z5, false);
        }
        Drawable drawable3 = this.f4650g;
        if (drawable3 != null) {
            drawable3.setVisible(z5, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f4648e && !this.f4651h) {
            return true;
        }
        if (drawable == this.f4649f && this.f4652i) {
            return true;
        }
        return (drawable == this.f4650g && this.f4651h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i5) {
        if (i5 != 0) {
            return super.startActionModeForChild(view, callback, i5);
        }
        return null;
    }
}
