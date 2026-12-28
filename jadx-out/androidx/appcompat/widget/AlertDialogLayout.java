package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AlertDialogLayout extends androidx.appcompat.widget.I {
    public AlertDialogLayout(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void A(android.view.View view, int i9, int i10, int i11, int i12) {
        view.layout(i9, i10, i11 + i9, i12 + i10);
    }

    private static int B(android.view.View view) {
        int D9 = W.X.D(view);
        if (D9 > 0) {
            return D9;
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            if (viewGroup.getChildCount() == 1) {
                return B(viewGroup.getChildAt(0));
            }
        }
        return 0;
    }

    private boolean C(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int childCount = getChildCount();
        android.view.View view = null;
        android.view.View view2 = null;
        android.view.View view3 = null;
        for (int i15 = 0; i15 < childCount; i15++) {
            android.view.View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                int id = childAt.getId();
                if (id == n.AbstractC2965f.f29034P) {
                    view = childAt;
                } else if (id == n.AbstractC2965f.f29045k) {
                    view2 = childAt;
                } else {
                    if ((id != n.AbstractC2965f.f29047m && id != n.AbstractC2965f.f29049o) || view3 != null) {
                        return false;
                    }
                    view3 = childAt;
                }
            }
        }
        int mode = android.view.View.MeasureSpec.getMode(i10);
        int size = android.view.View.MeasureSpec.getSize(i10);
        int mode2 = android.view.View.MeasureSpec.getMode(i9);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (view != null) {
            view.measure(i9, 0);
            paddingTop += view.getMeasuredHeight();
            i11 = android.view.View.combineMeasuredStates(0, view.getMeasuredState());
        } else {
            i11 = 0;
        }
        if (view2 != null) {
            view2.measure(i9, 0);
            i12 = B(view2);
            i13 = view2.getMeasuredHeight() - i12;
            paddingTop += i12;
            i11 = android.view.View.combineMeasuredStates(i11, view2.getMeasuredState());
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (view3 != null) {
            view3.measure(i9, mode == 0 ? 0 : android.view.View.MeasureSpec.makeMeasureSpec(java.lang.Math.max(0, size - paddingTop), mode));
            i14 = view3.getMeasuredHeight();
            paddingTop += i14;
            i11 = android.view.View.combineMeasuredStates(i11, view3.getMeasuredState());
        } else {
            i14 = 0;
        }
        int i16 = size - paddingTop;
        if (view2 != null) {
            int i17 = paddingTop - i12;
            int min = java.lang.Math.min(i16, i13);
            if (min > 0) {
                i16 -= min;
                i12 += min;
            }
            view2.measure(i9, android.view.View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
            paddingTop = i17 + view2.getMeasuredHeight();
            i11 = android.view.View.combineMeasuredStates(i11, view2.getMeasuredState());
        }
        if (view3 != null && i16 > 0) {
            view3.measure(i9, android.view.View.MeasureSpec.makeMeasureSpec(i14 + i16, mode));
            paddingTop = (paddingTop - i14) + view3.getMeasuredHeight();
            i11 = android.view.View.combineMeasuredStates(i11, view3.getMeasuredState());
        }
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            android.view.View childAt2 = getChildAt(i19);
            if (childAt2.getVisibility() != 8) {
                i18 = java.lang.Math.max(i18, childAt2.getMeasuredWidth());
            }
        }
        setMeasuredDimension(android.view.View.resolveSizeAndState(i18 + getPaddingLeft() + getPaddingRight(), i9, i11), android.view.View.resolveSizeAndState(paddingTop, i10, 0));
        if (mode2 == 1073741824) {
            return true;
        }
        l(childCount, i10);
        return true;
    }

    private void l(int i9, int i10) {
        int i11;
        int makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i12 = 0;
        while (i12 < i9) {
            android.view.View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                androidx.appcompat.widget.I.a aVar = (androidx.appcompat.widget.I.a) childAt.getLayoutParams();
                if (((android.widget.LinearLayout.LayoutParams) aVar).width == -1) {
                    int i13 = ((android.widget.LinearLayout.LayoutParams) aVar).height;
                    ((android.widget.LinearLayout.LayoutParams) aVar).height = childAt.getMeasuredHeight();
                    i11 = i10;
                    measureChildWithMargins(childAt, makeMeasureSpec, 0, i11, 0);
                    ((android.widget.LinearLayout.LayoutParams) aVar).height = i13;
                    i12++;
                    i10 = i11;
                }
            }
            i11 = i10;
            i12++;
            i10 = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    @Override // androidx.appcompat.widget.I, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        /*
            r10 = this;
            int r11 = r10.getPaddingLeft()
            int r14 = r14 - r12
            int r12 = r10.getPaddingRight()
            int r12 = r14 - r12
            int r14 = r14 - r11
            int r0 = r10.getPaddingRight()
            int r14 = r14 - r0
            int r0 = r10.getMeasuredHeight()
            int r1 = r10.getChildCount()
            int r2 = r10.getGravity()
            r3 = r2 & 112(0x70, float:1.57E-43)
            r4 = 8388615(0x800007, float:1.1754953E-38)
            r2 = r2 & r4
            r4 = 16
            if (r3 == r4) goto L39
            r4 = 80
            if (r3 == r4) goto L30
            int r13 = r10.getPaddingTop()
            goto L43
        L30:
            int r3 = r10.getPaddingTop()
            int r3 = r3 + r15
            int r3 = r3 - r13
            int r13 = r3 - r0
            goto L43
        L39:
            int r3 = r10.getPaddingTop()
            int r15 = r15 - r13
            int r15 = r15 - r0
            int r15 = r15 / 2
            int r13 = r3 + r15
        L43:
            android.graphics.drawable.Drawable r15 = r10.getDividerDrawable()
            r0 = 0
            if (r15 != 0) goto L4c
            r15 = 0
            goto L50
        L4c:
            int r15 = r15.getIntrinsicHeight()
        L50:
            if (r0 >= r1) goto Lb1
            android.view.View r4 = r10.getChildAt(r0)
            if (r4 == 0) goto Lae
            int r3 = r4.getVisibility()
            r5 = 8
            if (r3 == r5) goto Lae
            int r7 = r4.getMeasuredWidth()
            int r8 = r4.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            r9 = r3
            androidx.appcompat.widget.I$a r9 = (androidx.appcompat.widget.I.a) r9
            int r3 = r9.gravity
            if (r3 >= 0) goto L74
            r3 = r2
        L74:
            int r5 = r10.getLayoutDirection()
            int r3 = W.AbstractC0695s.b(r3, r5)
            r3 = r3 & 7
            r5 = 1
            if (r3 == r5) goto L8f
            r5 = 5
            if (r3 == r5) goto L89
            int r3 = r9.leftMargin
            int r3 = r3 + r11
        L87:
            r5 = r3
            goto L9a
        L89:
            int r3 = r12 - r7
            int r5 = r9.rightMargin
        L8d:
            int r3 = r3 - r5
            goto L87
        L8f:
            int r3 = r14 - r7
            int r3 = r3 / 2
            int r3 = r3 + r11
            int r5 = r9.leftMargin
            int r3 = r3 + r5
            int r5 = r9.rightMargin
            goto L8d
        L9a:
            boolean r3 = r10.t(r0)
            if (r3 == 0) goto La1
            int r13 = r13 + r15
        La1:
            int r3 = r9.topMargin
            int r6 = r13 + r3
            r3 = r10
            r3.A(r4, r5, r6, r7, r8)
            int r13 = r9.bottomMargin
            int r8 = r8 + r13
            int r6 = r6 + r8
            r13 = r6
        Lae:
            int r0 = r0 + 1
            goto L50
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AlertDialogLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // androidx.appcompat.widget.I, android.view.View
    protected void onMeasure(int i9, int i10) {
        if (C(i9, i10)) {
            return;
        }
        super.onMeasure(i9, i10);
    }
}
