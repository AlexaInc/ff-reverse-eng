package com.google.android.material.snackbar;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SnackbarContentLayout extends android.widget.LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private android.widget.TextView f20838a;

    /* renamed from: b, reason: collision with root package name */
    private android.widget.Button f20839b;

    /* renamed from: c, reason: collision with root package name */
    private final android.animation.TimeInterpolator f20840c;

    /* renamed from: d, reason: collision with root package name */
    private int f20841d;

    public SnackbarContentLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20840c = H4.d.g(context, w4.AbstractC3365a.f31196G, x4.AbstractC3444a.f32275b);
    }

    private static void a(android.view.View view, int i9, int i10) {
        if (W.X.V(view)) {
            W.X.C0(view, W.X.H(view), i9, W.X.G(view), i10);
        } else {
            view.setPadding(view.getPaddingLeft(), i9, view.getPaddingRight(), i10);
        }
    }

    private boolean b(int i9, int i10, int i11) {
        boolean z9;
        if (i9 != getOrientation()) {
            setOrientation(i9);
            z9 = true;
        } else {
            z9 = false;
        }
        if (this.f20838a.getPaddingTop() == i10 && this.f20838a.getPaddingBottom() == i11) {
            return z9;
        }
        a(this.f20838a, i10, i11);
        return true;
    }

    public android.widget.Button getActionView() {
        return this.f20839b;
    }

    public android.widget.TextView getMessageView() {
        return this.f20838a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20838a = (android.widget.TextView) findViewById(w4.e.f31322J);
        this.f20839b = (android.widget.Button) findViewById(w4.e.f31321I);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(w4.AbstractC3367c.f31281e);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(w4.AbstractC3367c.f31280d);
        android.text.Layout layout = this.f20838a.getLayout();
        boolean z9 = layout != null && layout.getLineCount() > 1;
        if (!z9 || this.f20841d <= 0 || this.f20839b.getMeasuredWidth() <= this.f20841d) {
            if (!z9) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i9, i10);
    }

    public void setMaxInlineActionWidth(int i9) {
        this.f20841d = i9;
    }
}
