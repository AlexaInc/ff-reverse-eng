package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class I extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    private boolean f4881a;

    /* renamed from: b, reason: collision with root package name */
    private int f4882b;

    /* renamed from: c, reason: collision with root package name */
    private int f4883c;

    /* renamed from: d, reason: collision with root package name */
    private int f4884d;

    /* renamed from: e, reason: collision with root package name */
    private int f4885e;

    /* renamed from: f, reason: collision with root package name */
    private int f4886f;

    /* renamed from: g, reason: collision with root package name */
    private float f4887g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4888h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f4889i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f4890j;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f4891k;

    /* renamed from: l, reason: collision with root package name */
    private int f4892l;

    /* renamed from: v, reason: collision with root package name */
    private int f4893v;

    /* renamed from: w, reason: collision with root package name */
    private int f4894w;

    /* renamed from: x, reason: collision with root package name */
    private int f4895x;

    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i5, int i6) {
            super(i5, i6);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public I(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(View view, int i5, int i6, int i7, int i8) {
        view.layout(i5, i6, i7 + i5, i8 + i6);
    }

    private void k(int i5, int i6) {
        int i7;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i8 = 0;
        while (i8 < i5) {
            View s5 = s(i8);
            if (s5.getVisibility() != 8) {
                a aVar = (a) s5.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i9 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = s5.getMeasuredWidth();
                    i7 = i6;
                    measureChildWithMargins(s5, i7, 0, makeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i9;
                    i8++;
                    i6 = i7;
                }
            }
            i7 = i6;
            i8++;
            i6 = i7;
        }
    }

    private void l(int i5, int i6) {
        int i7;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i8 = 0;
        while (i8 < i5) {
            View s5 = s(i8);
            if (s5.getVisibility() != 8) {
                a aVar = (a) s5.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i9 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = s5.getMeasuredHeight();
                    i7 = i6;
                    measureChildWithMargins(s5, makeMeasureSpec, 0, i7, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i9;
                    i8++;
                    i6 = i7;
                }
            }
            i7 = i6;
            i8++;
            i6 = i7;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void g(Canvas canvas) {
        int right;
        int left;
        int i5;
        int virtualChildCount = getVirtualChildCount();
        boolean b5 = h0.b(this);
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            View s5 = s(i6);
            if (s5 != null && s5.getVisibility() != 8 && t(i6)) {
                a aVar = (a) s5.getLayoutParams();
                j(canvas, b5 ? s5.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (s5.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f4892l);
            }
        }
        if (t(virtualChildCount)) {
            View s6 = s(virtualChildCount - 1);
            if (s6 != null) {
                a aVar2 = (a) s6.getLayoutParams();
                if (b5) {
                    left = s6.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i5 = this.f4892l;
                    right = left - i5;
                } else {
                    right = s6.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (b5) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i5 = this.f4892l;
                right = left - i5;
            }
            j(canvas, right);
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i5;
        if (this.f4882b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i6 = this.f4882b;
        if (childCount <= i6) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i6);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f4882b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i7 = this.f4883c;
        if (this.f4884d == 1 && (i5 = this.f4885e & 112) != 48) {
            if (i5 == 16) {
                i7 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f4886f) / 2;
            } else if (i5 == 80) {
                i7 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f4886f;
            }
        }
        return i7 + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f4882b;
    }

    public Drawable getDividerDrawable() {
        return this.f4891k;
    }

    public int getDividerPadding() {
        return this.f4895x;
    }

    public int getDividerWidth() {
        return this.f4892l;
    }

    public int getGravity() {
        return this.f4885e;
    }

    public int getOrientation() {
        return this.f4884d;
    }

    public int getShowDividers() {
        return this.f4894w;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f4887g;
    }

    void h(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            View s5 = s(i5);
            if (s5 != null && s5.getVisibility() != 8 && t(i5)) {
                i(canvas, (s5.getTop() - ((LinearLayout.LayoutParams) ((a) s5.getLayoutParams())).topMargin) - this.f4893v);
            }
        }
        if (t(virtualChildCount)) {
            View s6 = s(virtualChildCount - 1);
            i(canvas, s6 == null ? (getHeight() - getPaddingBottom()) - this.f4893v : s6.getBottom() + ((LinearLayout.LayoutParams) ((a) s6.getLayoutParams())).bottomMargin);
        }
    }

    void i(Canvas canvas, int i5) {
        this.f4891k.setBounds(getPaddingLeft() + this.f4895x, i5, (getWidth() - getPaddingRight()) - this.f4895x, this.f4893v + i5);
        this.f4891k.draw(canvas);
    }

    void j(Canvas canvas, int i5) {
        this.f4891k.setBounds(i5, getPaddingTop() + this.f4895x, this.f4892l + i5, (getHeight() - getPaddingBottom()) - this.f4895x);
        this.f4891k.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i5 = this.f4884d;
        if (i5 == 0) {
            return new a(-2, -2);
        }
        if (i5 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a ? new a((ViewGroup.MarginLayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f4891k == null) {
            return;
        }
        if (this.f4884d == 1) {
            h(canvas);
        } else {
            g(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        if (this.f4884d == 1) {
            v(i5, i6, i7, i8);
        } else {
            u(i5, i6, i7, i8);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (this.f4884d == 1) {
            z(i5, i6);
        } else {
            x(i5, i6);
        }
    }

    int p(View view, int i5) {
        return 0;
    }

    int q(View view) {
        return 0;
    }

    int r(View view) {
        return 0;
    }

    View s(int i5) {
        return getChildAt(i5);
    }

    public void setBaselineAligned(boolean z5) {
        this.f4881a = z5;
    }

    public void setBaselineAlignedChildIndex(int i5) {
        if (i5 >= 0 && i5 < getChildCount()) {
            this.f4882b = i5;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f4891k) {
            return;
        }
        this.f4891k = drawable;
        if (drawable != null) {
            this.f4892l = drawable.getIntrinsicWidth();
            this.f4893v = drawable.getIntrinsicHeight();
        } else {
            this.f4892l = 0;
            this.f4893v = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i5) {
        this.f4895x = i5;
    }

    public void setGravity(int i5) {
        if (this.f4885e != i5) {
            if ((8388615 & i5) == 0) {
                i5 |= 8388611;
            }
            if ((i5 & 112) == 0) {
                i5 |= 48;
            }
            this.f4885e = i5;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i5) {
        int i6 = i5 & 8388615;
        int i7 = this.f4885e;
        if ((8388615 & i7) != i6) {
            this.f4885e = i6 | ((-8388616) & i7);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z5) {
        this.f4888h = z5;
    }

    public void setOrientation(int i5) {
        if (this.f4884d != i5) {
            this.f4884d = i5;
            requestLayout();
        }
    }

    public void setShowDividers(int i5) {
        if (i5 != this.f4894w) {
            requestLayout();
        }
        this.f4894w = i5;
    }

    public void setVerticalGravity(int i5) {
        int i6 = i5 & 112;
        int i7 = this.f4885e;
        if ((i7 & 112) != i6) {
            this.f4885e = i6 | (i7 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f5) {
        this.f4887g = Math.max(0.0f, f5);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected boolean t(int i5) {
        if (i5 == 0) {
            return (this.f4894w & 1) != 0;
        }
        if (i5 == getChildCount()) {
            return (this.f4894w & 4) != 0;
        }
        if ((this.f4894w & 2) != 0) {
            for (int i6 = i5 - 1; i6 >= 0; i6--) {
                if (getChildAt(i6).getVisibility() != 8) {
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
            int r2 = r11.f4885e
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
            int r13 = r11.f4886f
            int r13 = r3 - r13
            goto L41
        L35:
            int r3 = r11.getPaddingTop()
            int r15 = r15 - r13
            int r13 = r11.f4886f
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
            int r3 = W.AbstractC0387s.b(r3, r5)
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
            int r3 = r11.f4893v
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

    void w(View view, int i5, int i6, int i7, int i8, int i9) {
        measureChildWithMargins(view, i6, i7, i8, i9);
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

    int y(int i5) {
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

    public I(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f4881a = true;
        this.f4882b = -1;
        this.f4883c = 0;
        this.f4885e = 8388659;
        W v5 = W.v(context, attributeSet, n.j.f22217a1, i5, 0);
        W.X.m0(this, context, n.j.f22217a1, attributeSet, v5.r(), i5, 0);
        int k5 = v5.k(n.j.f22227c1, -1);
        if (k5 >= 0) {
            setOrientation(k5);
        }
        int k6 = v5.k(n.j.f22222b1, -1);
        if (k6 >= 0) {
            setGravity(k6);
        }
        boolean a5 = v5.a(n.j.f22232d1, true);
        if (!a5) {
            setBaselineAligned(a5);
        }
        this.f4887g = v5.i(n.j.f22242f1, -1.0f);
        this.f4882b = v5.k(n.j.f22237e1, -1);
        this.f4888h = v5.a(n.j.f22257i1, false);
        setDividerDrawable(v5.g(n.j.f22247g1));
        this.f4894w = v5.k(n.j.f22262j1, 0);
        this.f4895x = v5.f(n.j.f22252h1, 0);
        v5.x();
    }
}
