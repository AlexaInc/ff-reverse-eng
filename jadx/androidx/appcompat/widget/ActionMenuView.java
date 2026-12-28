package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.I;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActionMenuView extends I implements e.b, androidx.appcompat.view.menu.k {

    /* renamed from: W0, reason: collision with root package name */
    private Context f4736W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f4737X0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f4738Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private ActionMenuPresenter f4739Z0;

    /* renamed from: a1, reason: collision with root package name */
    private j.a f4740a1;

    /* renamed from: b1, reason: collision with root package name */
    e.a f4741b1;

    /* renamed from: c1, reason: collision with root package name */
    private boolean f4742c1;

    /* renamed from: d1, reason: collision with root package name */
    private int f4743d1;

    /* renamed from: e1, reason: collision with root package name */
    private int f4744e1;

    /* renamed from: f1, reason: collision with root package name */
    private int f4745f1;

    /* renamed from: g1, reason: collision with root package name */
    e f4746g1;

    /* renamed from: y, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f4747y;

    public interface a {
        boolean a();

        boolean b();
    }

    private static class b implements j.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            return false;
        }
    }

    public static class c extends I.a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f4748a;

        /* renamed from: b, reason: collision with root package name */
        public int f4749b;

        /* renamed from: c, reason: collision with root package name */
        public int f4750c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f4751d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f4752e;

        /* renamed from: f, reason: collision with root package name */
        boolean f4753f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super((ViewGroup.LayoutParams) cVar);
            this.f4748a = cVar.f4748a;
        }

        public c(int i5, int i6) {
            super(i5, i6);
            this.f4748a = false;
        }
    }

    private class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e eVar2 = ActionMenuView.this.f4746g1;
            return eVar2 != null && eVar2.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            e.a aVar = ActionMenuView.this.f4741b1;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    static int L(View view, int i5, int i6, int i7, int i8) {
        int i9;
        c cVar = (c) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7) - i8, View.MeasureSpec.getMode(i7));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z5 = false;
        boolean z6 = actionMenuItemView != null && actionMenuItemView.f();
        if (i6 > 0) {
            i9 = 2;
            if (!z6 || i6 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, Integer.MIN_VALUE), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i10 = measuredWidth / i5;
                if (measuredWidth % i5 != 0) {
                    i10++;
                }
                if (!z6 || i10 >= 2) {
                    i9 = i10;
                }
                if (!cVar.f4748a && z6) {
                    z5 = true;
                }
                cVar.f4751d = z5;
                cVar.f4749b = i9;
                view.measure(View.MeasureSpec.makeMeasureSpec(i5 * i9, 1073741824), makeMeasureSpec);
                return i9;
            }
        }
        i9 = 0;
        if (!cVar.f4748a) {
            z5 = true;
        }
        cVar.f4751d = z5;
        cVar.f4749b = i9;
        view.measure(View.MeasureSpec.makeMeasureSpec(i5 * i9, 1073741824), makeMeasureSpec);
        return i9;
    }

    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v47 */
    private void M(int i5, int i6) {
        long j5;
        int i7;
        int i8;
        boolean z5;
        ?? r32;
        int i9;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i5);
        int size2 = View.MeasureSpec.getSize(i6);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, paddingTop, -2);
        int i10 = size - paddingLeft;
        int i11 = this.f4744e1;
        int i12 = i10 / i11;
        int i13 = i10 % i11;
        if (i12 == 0) {
            setMeasuredDimension(i10, 0);
            return;
        }
        int i14 = i11 + (i13 / i12);
        int childCount = getChildCount();
        int i15 = 0;
        int i16 = 0;
        boolean z6 = false;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        long j6 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            int i20 = size2;
            if (childAt.getVisibility() == 8) {
                i9 = i14;
            } else {
                boolean z7 = childAt instanceof ActionMenuItemView;
                i17++;
                if (z7) {
                    int i21 = this.f4745f1;
                    z5 = z7;
                    r32 = 0;
                    childAt.setPadding(i21, 0, i21, 0);
                } else {
                    z5 = z7;
                    r32 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f4753f = r32;
                cVar.f4750c = r32;
                cVar.f4749b = r32;
                cVar.f4751d = r32;
                ((LinearLayout.LayoutParams) cVar).leftMargin = r32;
                ((LinearLayout.LayoutParams) cVar).rightMargin = r32;
                cVar.f4752e = z5 && ((ActionMenuItemView) childAt).f();
                int L5 = L(childAt, i14, cVar.f4748a ? 1 : i12, childMeasureSpec, paddingTop);
                i18 = Math.max(i18, L5);
                i9 = i14;
                if (cVar.f4751d) {
                    i19++;
                }
                if (cVar.f4748a) {
                    z6 = true;
                }
                i12 -= L5;
                i15 = Math.max(i15, childAt.getMeasuredHeight());
                if (L5 == 1) {
                    j6 |= 1 << i16;
                }
            }
            i16++;
            size2 = i20;
            i14 = i9;
        }
        int i22 = size2;
        int i23 = i14;
        boolean z8 = z6 && i17 == 2;
        boolean z9 = false;
        while (i19 > 0 && i12 > 0) {
            int i24 = Integer.MAX_VALUE;
            long j7 = 0;
            int i25 = 0;
            int i26 = 0;
            j5 = 1;
            while (i26 < childCount) {
                c cVar2 = (c) getChildAt(i26).getLayoutParams();
                boolean z10 = z8;
                if (cVar2.f4751d) {
                    int i27 = cVar2.f4749b;
                    if (i27 < i24) {
                        j7 = 1 << i26;
                        i24 = i27;
                        i25 = 1;
                    } else if (i27 == i24) {
                        j7 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z8 = z10;
            }
            boolean z11 = z8;
            j6 |= j7;
            if (i25 > i12) {
                break;
            }
            int i28 = i24 + 1;
            int i29 = 0;
            while (i29 < childCount) {
                View childAt2 = getChildAt(i29);
                c cVar3 = (c) childAt2.getLayoutParams();
                long j8 = 1 << i29;
                if ((j7 & j8) == 0) {
                    if (cVar3.f4749b == i28) {
                        j6 |= j8;
                    }
                    i8 = i29;
                } else {
                    if (z11 && cVar3.f4752e && i12 == 1) {
                        int i30 = this.f4745f1;
                        i8 = i29;
                        childAt2.setPadding(i30 + i23, 0, i30, 0);
                    } else {
                        i8 = i29;
                    }
                    cVar3.f4749b++;
                    cVar3.f4753f = true;
                    i12--;
                }
                i29 = i8 + 1;
            }
            z8 = z11;
            z9 = true;
        }
        j5 = 1;
        boolean z12 = !z6 && i17 == 1;
        if (i12 <= 0 || j6 == 0 || (i12 >= i17 - 1 && !z12 && i18 <= 1)) {
            i7 = 0;
        } else {
            float bitCount = Long.bitCount(j6);
            if (z12) {
                i7 = 0;
            } else {
                if ((j6 & j5) != 0) {
                    i7 = 0;
                    if (!((c) getChildAt(0).getLayoutParams()).f4752e) {
                        bitCount -= 0.5f;
                    }
                } else {
                    i7 = 0;
                }
                int i31 = childCount - 1;
                if ((j6 & (1 << i31)) != 0 && !((c) getChildAt(i31).getLayoutParams()).f4752e) {
                    bitCount -= 0.5f;
                }
            }
            int i32 = bitCount > 0.0f ? (int) ((i12 * i23) / bitCount) : 0;
            for (int i33 = 0; i33 < childCount; i33++) {
                if ((j6 & (1 << i33)) != 0) {
                    View childAt3 = getChildAt(i33);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f4750c = i32;
                        cVar4.f4753f = true;
                        if (i33 == 0 && !cVar4.f4752e) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = (-i32) / 2;
                        }
                        z9 = true;
                    } else {
                        if (cVar4.f4748a) {
                            cVar4.f4750c = i32;
                            cVar4.f4753f = true;
                            ((LinearLayout.LayoutParams) cVar4).rightMargin = (-i32) / 2;
                            z9 = true;
                        } else {
                            if (i33 != 0) {
                                ((LinearLayout.LayoutParams) cVar4).leftMargin = i32 / 2;
                            }
                            if (i33 != childCount - 1) {
                                ((LinearLayout.LayoutParams) cVar4).rightMargin = i32 / 2;
                            }
                        }
                    }
                }
            }
        }
        if (z9) {
            while (i7 < childCount) {
                View childAt4 = getChildAt(i7);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f4753f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f4749b * i23) + cVar5.f4750c, 1073741824), childMeasureSpec);
                }
                i7++;
            }
        }
        setMeasuredDimension(i10, mode != 1073741824 ? i15 : i22);
    }

    public void B() {
        ActionMenuPresenter actionMenuPresenter = this.f4739Z0;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.I
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.I
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.I
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    public c F() {
        c generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.f4748a = true;
        return generateDefaultLayoutParams;
    }

    protected boolean G(int i5) {
        boolean z5 = false;
        if (i5 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i5 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i5);
        if (i5 < getChildCount() && (childAt instanceof a)) {
            z5 = ((a) childAt).a();
        }
        return (i5 <= 0 || !(childAt2 instanceof a)) ? z5 : ((a) childAt2).b() | z5;
    }

    public boolean H() {
        ActionMenuPresenter actionMenuPresenter = this.f4739Z0;
        return actionMenuPresenter != null && actionMenuPresenter.B();
    }

    public boolean I() {
        ActionMenuPresenter actionMenuPresenter = this.f4739Z0;
        return actionMenuPresenter != null && actionMenuPresenter.D();
    }

    public boolean J() {
        ActionMenuPresenter actionMenuPresenter = this.f4739Z0;
        return actionMenuPresenter != null && actionMenuPresenter.E();
    }

    public boolean K() {
        return this.f4738Y0;
    }

    public androidx.appcompat.view.menu.e N() {
        return this.f4747y;
    }

    public void O(j.a aVar, e.a aVar2) {
        this.f4740a1 = aVar;
        this.f4741b1 = aVar2;
    }

    public boolean P() {
        ActionMenuPresenter actionMenuPresenter = this.f4739Z0;
        return actionMenuPresenter != null && actionMenuPresenter.K();
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(androidx.appcompat.view.menu.g gVar) {
        return this.f4747y.M(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.f4747y = eVar;
    }

    @Override // androidx.appcompat.widget.I, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f4747y == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f4747y = eVar;
            eVar.S(new d());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f4739Z0 = actionMenuPresenter;
            actionMenuPresenter.J(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f4739Z0;
            j.a aVar = this.f4740a1;
            if (aVar == null) {
                aVar = new b();
            }
            actionMenuPresenter2.g(aVar);
            this.f4747y.c(this.f4739Z0, this.f4736W0);
            this.f4739Z0.H(this);
        }
        return this.f4747y;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f4739Z0.A();
    }

    public int getPopupTheme() {
        return this.f4737X0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f4739Z0;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.c(false);
            if (this.f4739Z0.E()) {
                this.f4739Z0.B();
                this.f4739Z0.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // androidx.appcompat.widget.I, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int width;
        int i9;
        if (!this.f4742c1) {
            super.onLayout(z5, i5, i6, i7, i8);
            return;
        }
        int childCount = getChildCount();
        int i10 = (i8 - i6) / 2;
        int dividerWidth = getDividerWidth();
        int i11 = i7 - i5;
        int paddingRight = (i11 - getPaddingRight()) - getPaddingLeft();
        boolean b5 = h0.b(this);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f4748a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (G(i14)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b5) {
                        i9 = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = i9 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        i9 = width - measuredWidth;
                    }
                    int i15 = i10 - (measuredHeight / 2);
                    childAt.layout(i9, i15, width, measuredHeight + i15);
                    paddingRight -= measuredWidth;
                    i12 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    G(i14);
                    i13++;
                }
            }
        }
        if (childCount == 1 && i12 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i16 = (i11 / 2) - (measuredWidth2 / 2);
            int i17 = i10 - (measuredHeight2 / 2);
            childAt2.layout(i16, i17, measuredWidth2 + i16, measuredHeight2 + i17);
            return;
        }
        int i18 = i13 - (i12 ^ 1);
        int max = Math.max(0, i18 > 0 ? paddingRight / i18 : 0);
        if (b5) {
            int width2 = getWidth() - getPaddingRight();
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt3 = getChildAt(i19);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f4748a) {
                    int i20 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i21 = i10 - (measuredHeight3 / 2);
                    childAt3.layout(i20 - measuredWidth3, i21, i20, measuredHeight3 + i21);
                    width2 = i20 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt4 = getChildAt(i22);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f4748a) {
                int i23 = paddingLeft + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i24 = i10 - (measuredHeight4 / 2);
                childAt4.layout(i23, i24, i23 + measuredWidth4, measuredHeight4 + i24);
                paddingLeft = i23 + measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + max;
            }
        }
    }

    @Override // androidx.appcompat.widget.I, android.view.View
    protected void onMeasure(int i5, int i6) {
        androidx.appcompat.view.menu.e eVar;
        boolean z5 = this.f4742c1;
        boolean z6 = View.MeasureSpec.getMode(i5) == 1073741824;
        this.f4742c1 = z6;
        if (z5 != z6) {
            this.f4743d1 = 0;
        }
        int size = View.MeasureSpec.getSize(i5);
        if (this.f4742c1 && (eVar = this.f4747y) != null && size != this.f4743d1) {
            this.f4743d1 = size;
            eVar.L(true);
        }
        int childCount = getChildCount();
        if (this.f4742c1 && childCount > 0) {
            M(i5, i6);
            return;
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            c cVar = (c) getChildAt(i7).getLayoutParams();
            ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i5, i6);
    }

    public void setExpandedActionViewsExclusive(boolean z5) {
        this.f4739Z0.G(z5);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f4746g1 = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f4739Z0.I(drawable);
    }

    public void setOverflowReserved(boolean z5) {
        this.f4738Y0 = z5;
    }

    public void setPopupTheme(int i5) {
        if (this.f4737X0 != i5) {
            this.f4737X0 = i5;
            if (i5 == 0) {
                this.f4736W0 = getContext();
            } else {
                this.f4736W0 = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f4739Z0 = actionMenuPresenter;
        actionMenuPresenter.H(this);
    }

    public ActionMenuView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.f4744e1 = (int) (56.0f * f5);
        this.f4745f1 = (int) (f5 * 4.0f);
        this.f4736W0 = context;
        this.f4737X0 = 0;
    }
}
