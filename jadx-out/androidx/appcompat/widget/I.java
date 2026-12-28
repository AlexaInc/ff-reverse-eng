package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class I extends android.view.ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    private boolean f7824a;

    /* renamed from: b, reason: collision with root package name */
    private int f7825b;

    /* renamed from: c, reason: collision with root package name */
    private int f7826c;

    /* renamed from: d, reason: collision with root package name */
    private int f7827d;

    /* renamed from: e, reason: collision with root package name */
    private int f7828e;

    /* renamed from: f, reason: collision with root package name */
    private int f7829f;

    /* renamed from: g, reason: collision with root package name */
    private float f7830g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7831h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f7832i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f7833j;

    /* renamed from: k, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7834k;

    /* renamed from: l, reason: collision with root package name */
    private int f7835l;

    /* renamed from: v, reason: collision with root package name */
    private int f7836v;

    /* renamed from: w, reason: collision with root package name */
    private int f7837w;

    /* renamed from: x, reason: collision with root package name */
    private int f7838x;

    public static class a extends android.widget.LinearLayout.LayoutParams {
        public a(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i9, int i10) {
            super(i9, i10);
        }

        public a(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public I(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(android.view.View view, int i9, int i10, int i11, int i12) {
        view.layout(i9, i10, i11 + i9, i12 + i10);
    }

    private void k(int i9, int i10) {
        int i11;
        int makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i12 = 0;
        while (i12 < i9) {
            android.view.View s9 = s(i12);
            if (s9.getVisibility() != 8) {
                androidx.appcompat.widget.I.a aVar = (androidx.appcompat.widget.I.a) s9.getLayoutParams();
                if (((android.widget.LinearLayout.LayoutParams) aVar).height == -1) {
                    int i13 = ((android.widget.LinearLayout.LayoutParams) aVar).width;
                    ((android.widget.LinearLayout.LayoutParams) aVar).width = s9.getMeasuredWidth();
                    i11 = i10;
                    measureChildWithMargins(s9, i11, 0, makeMeasureSpec, 0);
                    ((android.widget.LinearLayout.LayoutParams) aVar).width = i13;
                    i12++;
                    i10 = i11;
                }
            }
            i11 = i10;
            i12++;
            i10 = i11;
        }
    }

    private void l(int i9, int i10) {
        int i11;
        int makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i12 = 0;
        while (i12 < i9) {
            android.view.View s9 = s(i12);
            if (s9.getVisibility() != 8) {
                androidx.appcompat.widget.I.a aVar = (androidx.appcompat.widget.I.a) s9.getLayoutParams();
                if (((android.widget.LinearLayout.LayoutParams) aVar).width == -1) {
                    int i13 = ((android.widget.LinearLayout.LayoutParams) aVar).height;
                    ((android.widget.LinearLayout.LayoutParams) aVar).height = s9.getMeasuredHeight();
                    i11 = i10;
                    measureChildWithMargins(s9, makeMeasureSpec, 0, i11, 0);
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

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof androidx.appcompat.widget.I.a;
    }

    void g(android.graphics.Canvas canvas) {
        int right;
        int left;
        int i9;
        int virtualChildCount = getVirtualChildCount();
        boolean b9 = androidx.appcompat.widget.h0.b(this);
        for (int i10 = 0; i10 < virtualChildCount; i10++) {
            android.view.View s9 = s(i10);
            if (s9 != null && s9.getVisibility() != 8 && t(i10)) {
                androidx.appcompat.widget.I.a aVar = (androidx.appcompat.widget.I.a) s9.getLayoutParams();
                j(canvas, b9 ? s9.getRight() + ((android.widget.LinearLayout.LayoutParams) aVar).rightMargin : (s9.getLeft() - ((android.widget.LinearLayout.LayoutParams) aVar).leftMargin) - this.f7835l);
            }
        }
        if (t(virtualChildCount)) {
            android.view.View s10 = s(virtualChildCount - 1);
            if (s10 != null) {
                androidx.appcompat.widget.I.a aVar2 = (androidx.appcompat.widget.I.a) s10.getLayoutParams();
                if (b9) {
                    left = s10.getLeft() - ((android.widget.LinearLayout.LayoutParams) aVar2).leftMargin;
                    i9 = this.f7835l;
                    right = left - i9;
                } else {
                    right = s10.getRight() + ((android.widget.LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (b9) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i9 = this.f7835l;
                right = left - i9;
            }
            j(canvas, right);
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i9;
        if (this.f7825b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i10 = this.f7825b;
        if (childCount <= i10) {
            throw new java.lang.RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        android.view.View childAt = getChildAt(i10);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f7825b == 0) {
                return -1;
            }
            throw new java.lang.RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i11 = this.f7826c;
        if (this.f7827d == 1 && (i9 = this.f7828e & 112) != 48) {
            if (i9 == 16) {
                i11 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f7829f) / 2;
            } else if (i9 == 80) {
                i11 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f7829f;
            }
        }
        return i11 + ((android.widget.LinearLayout.LayoutParams) ((androidx.appcompat.widget.I.a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f7825b;
    }

    public android.graphics.drawable.Drawable getDividerDrawable() {
        return this.f7834k;
    }

    public int getDividerPadding() {
        return this.f7838x;
    }

    public int getDividerWidth() {
        return this.f7835l;
    }

    public int getGravity() {
        return this.f7828e;
    }

    public int getOrientation() {
        return this.f7827d;
    }

    public int getShowDividers() {
        return this.f7837w;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f7830g;
    }

    void h(android.graphics.Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i9 = 0; i9 < virtualChildCount; i9++) {
            android.view.View s9 = s(i9);
            if (s9 != null && s9.getVisibility() != 8 && t(i9)) {
                i(canvas, (s9.getTop() - ((android.widget.LinearLayout.LayoutParams) ((androidx.appcompat.widget.I.a) s9.getLayoutParams())).topMargin) - this.f7836v);
            }
        }
        if (t(virtualChildCount)) {
            android.view.View s10 = s(virtualChildCount - 1);
            i(canvas, s10 == null ? (getHeight() - getPaddingBottom()) - this.f7836v : s10.getBottom() + ((android.widget.LinearLayout.LayoutParams) ((androidx.appcompat.widget.I.a) s10.getLayoutParams())).bottomMargin);
        }
    }

    void i(android.graphics.Canvas canvas, int i9) {
        this.f7834k.setBounds(getPaddingLeft() + this.f7838x, i9, (getWidth() - getPaddingRight()) - this.f7838x, this.f7836v + i9);
        this.f7834k.draw(canvas);
    }

    void j(android.graphics.Canvas canvas, int i9) {
        this.f7834k.setBounds(i9, getPaddingTop() + this.f7838x, this.f7835l + i9, (getHeight() - getPaddingBottom()) - this.f7838x);
        this.f7834k.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public androidx.appcompat.widget.I.a generateDefaultLayoutParams() {
        int i9 = this.f7827d;
        if (i9 == 0) {
            return new androidx.appcompat.widget.I.a(-2, -2);
        }
        if (i9 == 1) {
            return new androidx.appcompat.widget.I.a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public androidx.appcompat.widget.I.a generateLayoutParams(android.util.AttributeSet attributeSet) {
        return new androidx.appcompat.widget.I.a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public androidx.appcompat.widget.I.a generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof androidx.appcompat.widget.I.a ? new androidx.appcompat.widget.I.a((android.view.ViewGroup.MarginLayoutParams) layoutParams) : layoutParams instanceof android.view.ViewGroup.MarginLayoutParams ? new androidx.appcompat.widget.I.a((android.view.ViewGroup.MarginLayoutParams) layoutParams) : new androidx.appcompat.widget.I.a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        if (this.f7834k == null) {
            return;
        }
        if (this.f7827d == 1) {
            h(canvas);
        } else {
            g(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        if (this.f7827d == 1) {
            v(i9, i10, i11, i12);
        } else {
            u(i9, i10, i11, i12);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        if (this.f7827d == 1) {
            z(i9, i10);
        } else {
            x(i9, i10);
        }
    }

    int p(android.view.View view, int i9) {
        return 0;
    }

    int q(android.view.View view) {
        return 0;
    }

    int r(android.view.View view) {
        return 0;
    }

    android.view.View s(int i9) {
        return getChildAt(i9);
    }

    public void setBaselineAligned(boolean z9) {
        this.f7824a = z9;
    }

    public void setBaselineAlignedChildIndex(int i9) {
        if (i9 >= 0 && i9 < getChildCount()) {
            this.f7825b = i9;
            return;
        }
        throw new java.lang.IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(android.graphics.drawable.Drawable drawable) {
        if (drawable == this.f7834k) {
            return;
        }
        this.f7834k = drawable;
        if (drawable != null) {
            this.f7835l = drawable.getIntrinsicWidth();
            this.f7836v = drawable.getIntrinsicHeight();
        } else {
            this.f7835l = 0;
            this.f7836v = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i9) {
        this.f7838x = i9;
    }

    public void setGravity(int i9) {
        if (this.f7828e != i9) {
            if ((8388615 & i9) == 0) {
                i9 |= 8388611;
            }
            if ((i9 & 112) == 0) {
                i9 |= 48;
            }
            this.f7828e = i9;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i9) {
        int i10 = i9 & 8388615;
        int i11 = this.f7828e;
        if ((8388615 & i11) != i10) {
            this.f7828e = i10 | ((-8388616) & i11);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z9) {
        this.f7831h = z9;
    }

    public void setOrientation(int i9) {
        if (this.f7827d != i9) {
            this.f7827d = i9;
            requestLayout();
        }
    }

    public void setShowDividers(int i9) {
        if (i9 != this.f7837w) {
            requestLayout();
        }
        this.f7837w = i9;
    }

    public void setVerticalGravity(int i9) {
        int i10 = i9 & 112;
        int i11 = this.f7828e;
        if ((i11 & 112) != i10) {
            this.f7828e = i10 | (i11 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f9) {
        this.f7830g = java.lang.Math.max(0.0f, f9);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected boolean t(int i9) {
        if (i9 == 0) {
            return (this.f7837w & 1) != 0;
        }
        if (i9 == getChildCount()) {
            return (this.f7837w & 4) != 0;
        }
        if ((this.f7837w & 2) != 0) {
            for (int i10 = i9 - 1; i10 >= 0; i10--) {
                if (getChildAt(i10).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void u(int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.I.u(int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void v(int r12, int r13, int r14, int r15) {
        /*
            r11 = this;
            int r0 = r11.getPaddingLeft()
            int r14 = r14 - r12
            int r12 = r11.getPaddingRight()
            int r12 = r14 - r12
            int r14 = r14 - r0
            int r1 = r11.getPaddingRight()
            int r14 = r14 - r1
            int r1 = r11.getVirtualChildCount()
            int r2 = r11.f7828e
            r3 = r2 & 112(0x70, float:1.57E-43)
            r4 = 8388615(0x800007, float:1.1754953E-38)
            r2 = r2 & r4
            r4 = 16
            if (r3 == r4) goto L35
            r4 = 80
            if (r3 == r4) goto L2a
            int r13 = r11.getPaddingTop()
            goto L41
        L2a:
            int r3 = r11.getPaddingTop()
            int r3 = r3 + r15
            int r3 = r3 - r13
            int r13 = r11.f7829f
            int r13 = r3 - r13
            goto L41
        L35:
            int r3 = r11.getPaddingTop()
            int r15 = r15 - r13
            int r13 = r11.f7829f
            int r15 = r15 - r13
            int r15 = r15 / 2
            int r13 = r3 + r15
        L41:
            r15 = 0
        L42:
            if (r15 >= r1) goto Lb9
            android.view.View r4 = r11.s(r15)
            r9 = 1
            if (r4 != 0) goto L52
            int r3 = r11.y(r15)
            int r13 = r13 + r3
        L50:
            r3 = r11
            goto Lb7
        L52:
            int r3 = r4.getVisibility()
            r5 = 8
            if (r3 == r5) goto L50
            int r7 = r4.getMeasuredWidth()
            int r8 = r4.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            r10 = r3
            androidx.appcompat.widget.I$a r10 = (androidx.appcompat.widget.I.a) r10
            int r3 = r10.gravity
            if (r3 >= 0) goto L6e
            r3 = r2
        L6e:
            int r5 = r11.getLayoutDirection()
            int r3 = W.AbstractC0695s.b(r3, r5)
            r3 = r3 & 7
            if (r3 == r9) goto L88
            r5 = 5
            if (r3 == r5) goto L82
            int r3 = r10.leftMargin
            int r3 = r3 + r0
        L80:
            r5 = r3
            goto L93
        L82:
            int r3 = r12 - r7
            int r5 = r10.rightMargin
        L86:
            int r3 = r3 - r5
            goto L80
        L88:
            int r3 = r14 - r7
            int r3 = r3 / 2
            int r3 = r3 + r0
            int r5 = r10.leftMargin
            int r3 = r3 + r5
            int r5 = r10.rightMargin
            goto L86
        L93:
            boolean r3 = r11.t(r15)
            if (r3 == 0) goto L9c
            int r3 = r11.f7836v
            int r13 = r13 + r3
        L9c:
            int r3 = r10.topMargin
            int r13 = r13 + r3
            int r3 = r11.q(r4)
            int r6 = r13 + r3
            r3 = r11
            r3.A(r4, r5, r6, r7, r8)
            int r5 = r10.bottomMargin
            int r8 = r8 + r5
            int r5 = r11.r(r4)
            int r8 = r8 + r5
            int r13 = r13 + r8
            int r4 = r11.p(r4, r15)
            int r15 = r15 + r4
        Lb7:
            int r15 = r15 + r9
            goto L42
        Lb9:
            r3 = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.I.v(int, int, int, int):void");
    }

    void w(android.view.View view, int i9, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void x(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.I.x(int, int):void");
    }

    int y(int i9) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void z(int r28, int r29) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.I.z(int, int):void");
    }

    public I(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f7824a = true;
        this.f7825b = -1;
        this.f7826c = 0;
        this.f7828e = 8388659;
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(context, attributeSet, n.j.f29225a1, i9, 0);
        W.X.m0(this, context, n.j.f29225a1, attributeSet, v9.r(), i9, 0);
        int k9 = v9.k(n.j.f29235c1, -1);
        if (k9 >= 0) {
            setOrientation(k9);
        }
        int k10 = v9.k(n.j.f29230b1, -1);
        if (k10 >= 0) {
            setGravity(k10);
        }
        boolean a9 = v9.a(n.j.f29240d1, true);
        if (!a9) {
            setBaselineAligned(a9);
        }
        this.f7830g = v9.i(n.j.f29250f1, -1.0f);
        this.f7825b = v9.k(n.j.f29245e1, -1);
        this.f7831h = v9.a(n.j.f29265i1, false);
        setDividerDrawable(v9.g(n.j.f29255g1));
        this.f7837w = v9.k(n.j.f29270j1, 0);
        this.f7838x = v9.f(n.j.f29260h1, 0);
        v9.x();
    }
}
