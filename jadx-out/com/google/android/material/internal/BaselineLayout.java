package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class BaselineLayout extends android.view.ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    private int f20627a;

    public BaselineLayout(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20627a = -1;
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.f20627a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = ((i11 - i9) - getPaddingRight()) - paddingLeft;
        int paddingTop = getPaddingTop();
        for (int i13 = 0; i13 < childCount; i13++) {
            android.view.View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = ((paddingRight - measuredWidth) / 2) + paddingLeft;
                int baseline = (this.f20627a == -1 || childAt.getBaseline() == -1) ? paddingTop : (this.f20627a + paddingTop) - childAt.getBaseline();
                childAt.layout(i14, baseline, measuredWidth + i14, measuredHeight + baseline);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = -1;
        int i15 = -1;
        for (int i16 = 0; i16 < childCount; i16++) {
            android.view.View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i9, i10);
                int baseline = childAt.getBaseline();
                if (baseline != -1) {
                    i14 = java.lang.Math.max(i14, baseline);
                    i15 = java.lang.Math.max(i15, childAt.getMeasuredHeight() - baseline);
                }
                i12 = java.lang.Math.max(i12, childAt.getMeasuredWidth());
                i11 = java.lang.Math.max(i11, childAt.getMeasuredHeight());
                i13 = android.view.View.combineMeasuredStates(i13, childAt.getMeasuredState());
            }
        }
        if (i14 != -1) {
            i11 = java.lang.Math.max(i11, java.lang.Math.max(i15, getPaddingBottom()) + i14);
            this.f20627a = i14;
        }
        setMeasuredDimension(android.view.View.resolveSizeAndState(java.lang.Math.max(i12, getSuggestedMinimumWidth()), i9, i13), android.view.View.resolveSizeAndState(java.lang.Math.max(i11, getSuggestedMinimumHeight()), i10, i13 << 16));
    }
}
