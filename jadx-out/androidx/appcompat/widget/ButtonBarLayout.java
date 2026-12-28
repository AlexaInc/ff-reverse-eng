package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ButtonBarLayout extends android.widget.LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private boolean f7771a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7772b;

    /* renamed from: c, reason: collision with root package name */
    private int f7773c;

    public ButtonBarLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7773c = -1;
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f29165N0);
        W.X.m0(this, context, n.j.f29165N0, attributeSet, obtainStyledAttributes, 0, 0);
        this.f7771a = obtainStyledAttributes.getBoolean(n.j.f29170O0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f7771a);
        }
    }

    private int a(int i9) {
        int childCount = getChildCount();
        while (i9 < childCount) {
            if (getChildAt(i9).getVisibility() == 0) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    private boolean b() {
        return this.f7772b;
    }

    private void setStacked(boolean z9) {
        if (this.f7772b != z9) {
            if (!z9 || this.f7771a) {
                this.f7772b = z9;
                setOrientation(z9 ? 1 : 0);
                setGravity(z9 ? 8388613 : 80);
                android.view.View findViewById = findViewById(n.AbstractC2965f.f29025G);
                if (findViewById != null) {
                    findViewById.setVisibility(z9 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i9, int i10) {
        int i11;
        boolean z9;
        int size = android.view.View.MeasureSpec.getSize(i9);
        int i12 = 0;
        if (this.f7771a) {
            if (size > this.f7773c && b()) {
                setStacked(false);
            }
            this.f7773c = size;
        }
        if (b() || android.view.View.MeasureSpec.getMode(i9) != 1073741824) {
            i11 = i9;
            z9 = false;
        } else {
            i11 = android.view.View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z9 = true;
        }
        super.onMeasure(i11, i10);
        if (this.f7771a && !b() && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z9 = true;
        }
        if (z9) {
            super.onMeasure(i9, i10);
        }
        int a9 = a(0);
        if (a9 >= 0) {
            android.view.View childAt = getChildAt(a9);
            android.widget.LinearLayout.LayoutParams layoutParams = (android.widget.LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (b()) {
                int a10 = a(a9 + 1);
                if (a10 >= 0) {
                    paddingTop += getChildAt(a10).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                i12 = paddingTop;
            } else {
                i12 = paddingTop + getPaddingBottom();
            }
        }
        if (W.X.D(this) != i12) {
            setMinimumHeight(i12);
            if (i10 == 0) {
                super.onMeasure(i9, i10);
            }
        }
    }

    public void setAllowStacking(boolean z9) {
        if (this.f7771a != z9) {
            this.f7771a = z9;
            if (!z9 && b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
