package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Toolbar extends android.view.ViewGroup implements W.InterfaceC0703w {

    /* renamed from: W0, reason: collision with root package name */
    private int f8059W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f8060X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f8061Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private androidx.appcompat.widget.O f8062Z0;

    /* renamed from: a, reason: collision with root package name */
    androidx.appcompat.widget.ActionMenuView f8063a;

    /* renamed from: a1, reason: collision with root package name */
    private int f8064a1;

    /* renamed from: b, reason: collision with root package name */
    private android.widget.TextView f8065b;

    /* renamed from: b1, reason: collision with root package name */
    private int f8066b1;

    /* renamed from: c, reason: collision with root package name */
    private android.widget.TextView f8067c;

    /* renamed from: c1, reason: collision with root package name */
    private int f8068c1;

    /* renamed from: d, reason: collision with root package name */
    private android.widget.ImageButton f8069d;

    /* renamed from: d1, reason: collision with root package name */
    private java.lang.CharSequence f8070d1;

    /* renamed from: e, reason: collision with root package name */
    private android.widget.ImageView f8071e;

    /* renamed from: e1, reason: collision with root package name */
    private java.lang.CharSequence f8072e1;

    /* renamed from: f, reason: collision with root package name */
    private android.graphics.drawable.Drawable f8073f;

    /* renamed from: f1, reason: collision with root package name */
    private android.content.res.ColorStateList f8074f1;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.CharSequence f8075g;

    /* renamed from: g1, reason: collision with root package name */
    private android.content.res.ColorStateList f8076g1;

    /* renamed from: h, reason: collision with root package name */
    android.widget.ImageButton f8077h;

    /* renamed from: h1, reason: collision with root package name */
    private boolean f8078h1;

    /* renamed from: i, reason: collision with root package name */
    android.view.View f8079i;

    /* renamed from: i1, reason: collision with root package name */
    private boolean f8080i1;

    /* renamed from: j, reason: collision with root package name */
    private android.content.Context f8081j;

    /* renamed from: j1, reason: collision with root package name */
    private final java.util.ArrayList f8082j1;

    /* renamed from: k, reason: collision with root package name */
    private int f8083k;

    /* renamed from: k1, reason: collision with root package name */
    private final java.util.ArrayList f8084k1;

    /* renamed from: l, reason: collision with root package name */
    private int f8085l;

    /* renamed from: l1, reason: collision with root package name */
    private final int[] f8086l1;

    /* renamed from: m1, reason: collision with root package name */
    final W.C0705x f8087m1;

    /* renamed from: n1, reason: collision with root package name */
    private java.util.ArrayList f8088n1;

    /* renamed from: o1, reason: collision with root package name */
    private final androidx.appcompat.widget.ActionMenuView.e f8089o1;

    /* renamed from: p1, reason: collision with root package name */
    private androidx.appcompat.widget.a0 f8090p1;

    /* renamed from: q1, reason: collision with root package name */
    private androidx.appcompat.widget.ActionMenuPresenter f8091q1;

    /* renamed from: r1, reason: collision with root package name */
    private androidx.appcompat.widget.Toolbar.f f8092r1;

    /* renamed from: s1, reason: collision with root package name */
    private androidx.appcompat.view.menu.j.a f8093s1;

    /* renamed from: t1, reason: collision with root package name */
    androidx.appcompat.view.menu.e.a f8094t1;

    /* renamed from: u1, reason: collision with root package name */
    private boolean f8095u1;

    /* renamed from: v, reason: collision with root package name */
    private int f8096v;

    /* renamed from: v1, reason: collision with root package name */
    private android.window.OnBackInvokedCallback f8097v1;

    /* renamed from: w, reason: collision with root package name */
    int f8098w;

    /* renamed from: w1, reason: collision with root package name */
    private android.window.OnBackInvokedDispatcher f8099w1;

    /* renamed from: x, reason: collision with root package name */
    private int f8100x;

    /* renamed from: x1, reason: collision with root package name */
    private boolean f8101x1;

    /* renamed from: y, reason: collision with root package name */
    private int f8102y;

    /* renamed from: y1, reason: collision with root package name */
    private final java.lang.Runnable f8103y1;

    class a implements androidx.appcompat.widget.ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(android.view.MenuItem menuItem) {
            if (androidx.appcompat.widget.Toolbar.this.f8087m1.d(menuItem)) {
                return true;
            }
            androidx.appcompat.widget.Toolbar.this.getClass();
            return false;
        }
    }

    class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.widget.Toolbar.this.R();
        }
    }

    class c implements androidx.appcompat.view.menu.e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, android.view.MenuItem menuItem) {
            androidx.appcompat.view.menu.e.a aVar = androidx.appcompat.widget.Toolbar.this.f8094t1;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (!androidx.appcompat.widget.Toolbar.this.f8063a.J()) {
                androidx.appcompat.widget.Toolbar.this.f8087m1.e(eVar);
            }
            androidx.appcompat.view.menu.e.a aVar = androidx.appcompat.widget.Toolbar.this.f8094t1;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    class d implements android.view.View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            androidx.appcompat.widget.Toolbar.this.e();
        }
    }

    static class e {
        static android.window.OnBackInvokedDispatcher a(@androidx.annotation.NonNull android.view.View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @androidx.annotation.NonNull
        static android.window.OnBackInvokedCallback b(@androidx.annotation.NonNull final java.lang.Runnable runnable) {
            j$.util.Objects.requireNonNull(runnable);
            return new android.window.OnBackInvokedCallback() { // from class: androidx.appcompat.widget.Z
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(@androidx.annotation.NonNull java.lang.Object obj, @androidx.annotation.NonNull java.lang.Object obj2) {
            ((android.window.OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (android.window.OnBackInvokedCallback) obj2);
        }

        static void d(@androidx.annotation.NonNull java.lang.Object obj, @androidx.annotation.NonNull java.lang.Object obj2) {
            ((android.window.OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((android.window.OnBackInvokedCallback) obj2);
        }
    }

    private class f implements androidx.appcompat.view.menu.j {

        /* renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.e f8110a;

        /* renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.g f8111b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void b(androidx.appcompat.view.menu.e eVar, boolean z9) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void c(boolean z9) {
            if (this.f8111b != null) {
                androidx.appcompat.view.menu.e eVar = this.f8110a;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        if (this.f8110a.getItem(i9) == this.f8111b) {
                            return;
                        }
                    }
                }
                e(this.f8110a, this.f8111b);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            android.view.KeyEvent.Callback callback = androidx.appcompat.widget.Toolbar.this.f8079i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).f();
            }
            androidx.appcompat.widget.Toolbar toolbar = androidx.appcompat.widget.Toolbar.this;
            toolbar.removeView(toolbar.f8079i);
            androidx.appcompat.widget.Toolbar toolbar2 = androidx.appcompat.widget.Toolbar.this;
            toolbar2.removeView(toolbar2.f8077h);
            androidx.appcompat.widget.Toolbar toolbar3 = androidx.appcompat.widget.Toolbar.this;
            toolbar3.f8079i = null;
            toolbar3.a();
            this.f8111b = null;
            androidx.appcompat.widget.Toolbar.this.requestLayout();
            gVar.r(false);
            androidx.appcompat.widget.Toolbar.this.S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.widget.Toolbar.this.g();
            android.view.ViewParent parent = androidx.appcompat.widget.Toolbar.this.f8077h.getParent();
            androidx.appcompat.widget.Toolbar toolbar = androidx.appcompat.widget.Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof android.view.ViewGroup) {
                    ((android.view.ViewGroup) parent).removeView(toolbar.f8077h);
                }
                androidx.appcompat.widget.Toolbar toolbar2 = androidx.appcompat.widget.Toolbar.this;
                toolbar2.addView(toolbar2.f8077h);
            }
            androidx.appcompat.widget.Toolbar.this.f8079i = gVar.getActionView();
            this.f8111b = gVar;
            android.view.ViewParent parent2 = androidx.appcompat.widget.Toolbar.this.f8079i.getParent();
            androidx.appcompat.widget.Toolbar toolbar3 = androidx.appcompat.widget.Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof android.view.ViewGroup) {
                    ((android.view.ViewGroup) parent2).removeView(toolbar3.f8079i);
                }
                androidx.appcompat.widget.Toolbar.g generateDefaultLayoutParams = androidx.appcompat.widget.Toolbar.this.generateDefaultLayoutParams();
                androidx.appcompat.widget.Toolbar toolbar4 = androidx.appcompat.widget.Toolbar.this;
                generateDefaultLayoutParams.f7275a = (toolbar4.f8098w & 112) | 8388611;
                generateDefaultLayoutParams.f8113b = 2;
                toolbar4.f8079i.setLayoutParams(generateDefaultLayoutParams);
                androidx.appcompat.widget.Toolbar toolbar5 = androidx.appcompat.widget.Toolbar.this;
                toolbar5.addView(toolbar5.f8079i);
            }
            androidx.appcompat.widget.Toolbar.this.K();
            androidx.appcompat.widget.Toolbar.this.requestLayout();
            gVar.r(true);
            android.view.KeyEvent.Callback callback = androidx.appcompat.widget.Toolbar.this.f8079i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).c();
            }
            androidx.appcompat.widget.Toolbar.this.S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void i(android.content.Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f8110a;
            if (eVar2 != null && (gVar = this.f8111b) != null) {
                eVar2.f(gVar);
            }
            this.f8110a = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean k(androidx.appcompat.view.menu.m mVar) {
            return false;
        }
    }

    public interface h {
    }

    public Toolbar(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28925L);
    }

    private boolean B(android.view.View view) {
        return view.getParent() == this || this.f8084k1.contains(view);
    }

    private int E(android.view.View view, int i9, int[] iArr, int i10) {
        androidx.appcompat.widget.Toolbar.g gVar = (androidx.appcompat.widget.Toolbar.g) view.getLayoutParams();
        int i11 = ((android.view.ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int max = i9 + java.lang.Math.max(0, i11);
        iArr[0] = java.lang.Math.max(0, -i11);
        int r9 = r(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, r9, max + measuredWidth, view.getMeasuredHeight() + r9);
        return max + measuredWidth + ((android.view.ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int F(android.view.View view, int i9, int[] iArr, int i10) {
        androidx.appcompat.widget.Toolbar.g gVar = (androidx.appcompat.widget.Toolbar.g) view.getLayoutParams();
        int i11 = ((android.view.ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int max = i9 - java.lang.Math.max(0, i11);
        iArr[1] = java.lang.Math.max(0, -i11);
        int r9 = r(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, r9, max, view.getMeasuredHeight() + r9);
        return max - (measuredWidth + ((android.view.ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int G(android.view.View view, int i9, int i10, int i11, int i12, int[] iArr) {
        android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin - iArr[0];
        int i14 = marginLayoutParams.rightMargin - iArr[1];
        int max = java.lang.Math.max(0, i13) + java.lang.Math.max(0, i14);
        iArr[0] = java.lang.Math.max(0, -i13);
        iArr[1] = java.lang.Math.max(0, -i14);
        view.measure(android.view.ViewGroup.getChildMeasureSpec(i9, getPaddingLeft() + getPaddingRight() + max + i10, marginLayoutParams.width), android.view.ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void H(android.view.View view, int i9, int i10, int i11, int i12, int i13) {
        android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = android.view.ViewGroup.getChildMeasureSpec(i9, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = android.view.ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height);
        int mode = android.view.View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = java.lang.Math.min(android.view.View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = android.view.View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void I() {
        android.view.Menu menu = getMenu();
        java.util.ArrayList<android.view.MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f8087m1.b(menu, getMenuInflater());
        java.util.ArrayList<android.view.MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f8088n1 = currentMenuItems2;
    }

    private void J() {
        removeCallbacks(this.f8103y1);
        post(this.f8103y1);
    }

    private boolean P() {
        if (!this.f8095u1) {
            return false;
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = getChildAt(i9);
            if (Q(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean Q(android.view.View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(java.util.List list, int i9) {
        boolean z9 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int b9 = W.AbstractC0695s.b(i9, getLayoutDirection());
        list.clear();
        if (!z9) {
            for (int i10 = 0; i10 < childCount; i10++) {
                android.view.View childAt = getChildAt(i10);
                androidx.appcompat.widget.Toolbar.g gVar = (androidx.appcompat.widget.Toolbar.g) childAt.getLayoutParams();
                if (gVar.f8113b == 0 && Q(childAt) && q(gVar.f7275a) == b9) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            android.view.View childAt2 = getChildAt(i11);
            androidx.appcompat.widget.Toolbar.g gVar2 = (androidx.appcompat.widget.Toolbar.g) childAt2.getLayoutParams();
            if (gVar2.f8113b == 0 && Q(childAt2) && q(gVar2.f7275a) == b9) {
                list.add(childAt2);
            }
        }
    }

    private void c(android.view.View view, boolean z9) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.appcompat.widget.Toolbar.g generateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (androidx.appcompat.widget.Toolbar.g) layoutParams;
        generateDefaultLayoutParams.f8113b = 1;
        if (!z9 || this.f8079i == null) {
            addView(view, generateDefaultLayoutParams);
        } else {
            view.setLayoutParams(generateDefaultLayoutParams);
            this.f8084k1.add(view);
        }
    }

    private java.util.ArrayList<android.view.MenuItem> getCurrentMenuItems() {
        java.util.ArrayList<android.view.MenuItem> arrayList = new java.util.ArrayList<>();
        android.view.Menu menu = getMenu();
        for (int i9 = 0; i9 < menu.size(); i9++) {
            arrayList.add(menu.getItem(i9));
        }
        return arrayList;
    }

    private android.view.MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f8062Z0 == null) {
            this.f8062Z0 = new androidx.appcompat.widget.O();
        }
    }

    private void i() {
        if (this.f8071e == null) {
            this.f8071e = new androidx.appcompat.widget.AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f8063a.N() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f8063a.getMenu();
            if (this.f8092r1 == null) {
                this.f8092r1 = new androidx.appcompat.widget.Toolbar.f();
            }
            this.f8063a.setExpandedActionViewsExclusive(true);
            eVar.c(this.f8092r1, this.f8081j);
            S();
        }
    }

    private void k() {
        if (this.f8063a == null) {
            androidx.appcompat.widget.ActionMenuView actionMenuView = new androidx.appcompat.widget.ActionMenuView(getContext());
            this.f8063a = actionMenuView;
            actionMenuView.setPopupTheme(this.f8083k);
            this.f8063a.setOnMenuItemClickListener(this.f8089o1);
            this.f8063a.O(this.f8093s1, new androidx.appcompat.widget.Toolbar.c());
            androidx.appcompat.widget.Toolbar.g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f7275a = (this.f8098w & 112) | 8388613;
            this.f8063a.setLayoutParams(generateDefaultLayoutParams);
            c(this.f8063a, false);
        }
    }

    private void m() {
        if (this.f8069d == null) {
            this.f8069d = new androidx.appcompat.widget.C0794l(getContext(), null, n.AbstractC2960a.f28924K);
            androidx.appcompat.widget.Toolbar.g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f7275a = (this.f8098w & 112) | 8388611;
            this.f8069d.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    private int q(int i9) {
        int layoutDirection = getLayoutDirection();
        int b9 = W.AbstractC0695s.b(i9, layoutDirection) & 7;
        return (b9 == 1 || b9 == 3 || b9 == 5) ? b9 : layoutDirection == 1 ? 5 : 3;
    }

    private int r(android.view.View view, int i9) {
        androidx.appcompat.widget.Toolbar.g gVar = (androidx.appcompat.widget.Toolbar.g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i9 > 0 ? (measuredHeight - i9) / 2 : 0;
        int s9 = s(gVar.f7275a);
        if (s9 == 48) {
            return getPaddingTop() - i10;
        }
        if (s9 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((android.view.ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i10;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i11 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((android.view.ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (i11 < i12) {
            i11 = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - i11) - paddingTop;
            int i14 = ((android.view.ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i13 < i14) {
                i11 = java.lang.Math.max(0, i11 - (i14 - i13));
            }
        }
        return paddingTop + i11;
    }

    private int s(int i9) {
        int i10 = i9 & 112;
        return (i10 == 16 || i10 == 48 || i10 == 80) ? i10 : this.f8068c1 & 112;
    }

    private int t(android.view.View view) {
        android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int u(android.view.View view) {
        android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int v(java.util.List list, int[] iArr) {
        int i9 = iArr[0];
        int i10 = iArr[1];
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            android.view.View view = (android.view.View) list.get(i11);
            androidx.appcompat.widget.Toolbar.g gVar = (androidx.appcompat.widget.Toolbar.g) view.getLayoutParams();
            int i13 = ((android.view.ViewGroup.MarginLayoutParams) gVar).leftMargin - i9;
            int i14 = ((android.view.ViewGroup.MarginLayoutParams) gVar).rightMargin - i10;
            int max = java.lang.Math.max(0, i13);
            int max2 = java.lang.Math.max(0, i14);
            int max3 = java.lang.Math.max(0, -i13);
            int max4 = java.lang.Math.max(0, -i14);
            i12 += max + view.getMeasuredWidth() + max2;
            i11++;
            i10 = max4;
            i9 = max3;
        }
        return i12;
    }

    public void A() {
        java.util.ArrayList arrayList = this.f8088n1;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            getMenu().removeItem(((android.view.MenuItem) obj).getItemId());
        }
        I();
    }

    public boolean C() {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8063a;
        return actionMenuView != null && actionMenuView.I();
    }

    public boolean D() {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8063a;
        return actionMenuView != null && actionMenuView.J();
    }

    void K() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            android.view.View childAt = getChildAt(childCount);
            if (((androidx.appcompat.widget.Toolbar.g) childAt.getLayoutParams()).f8113b != 2 && childAt != this.f8063a) {
                removeViewAt(childCount);
                this.f8084k1.add(childAt);
            }
        }
    }

    public void L(int i9, int i10) {
        h();
        this.f8062Z0.g(i9, i10);
    }

    public void M(androidx.appcompat.view.menu.e eVar, androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter) {
        if (eVar == null && this.f8063a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e N9 = this.f8063a.N();
        if (N9 == eVar) {
            return;
        }
        if (N9 != null) {
            N9.P(this.f8091q1);
            N9.P(this.f8092r1);
        }
        if (this.f8092r1 == null) {
            this.f8092r1 = new androidx.appcompat.widget.Toolbar.f();
        }
        actionMenuPresenter.G(true);
        if (eVar != null) {
            eVar.c(actionMenuPresenter, this.f8081j);
            eVar.c(this.f8092r1, this.f8081j);
        } else {
            actionMenuPresenter.i(this.f8081j, null);
            this.f8092r1.i(this.f8081j, null);
            actionMenuPresenter.c(true);
            this.f8092r1.c(true);
        }
        this.f8063a.setPopupTheme(this.f8083k);
        this.f8063a.setPresenter(actionMenuPresenter);
        this.f8091q1 = actionMenuPresenter;
        S();
    }

    public void N(android.content.Context context, int i9) {
        this.f8096v = i9;
        android.widget.TextView textView = this.f8067c;
        if (textView != null) {
            textView.setTextAppearance(context, i9);
        }
    }

    public void O(android.content.Context context, int i9) {
        this.f8085l = i9;
        android.widget.TextView textView = this.f8065b;
        if (textView != null) {
            textView.setTextAppearance(context, i9);
        }
    }

    public boolean R() {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8063a;
        return actionMenuView != null && actionMenuView.P();
    }

    void S() {
        android.window.OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            android.window.OnBackInvokedDispatcher a9 = androidx.appcompat.widget.Toolbar.e.a(this);
            boolean z9 = x() && a9 != null && isAttachedToWindow() && this.f8101x1;
            if (z9 && this.f8099w1 == null) {
                if (this.f8097v1 == null) {
                    this.f8097v1 = androidx.appcompat.widget.Toolbar.e.b(new java.lang.Runnable() { // from class: androidx.appcompat.widget.X
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.appcompat.widget.Toolbar.this.e();
                        }
                    });
                }
                androidx.appcompat.widget.Toolbar.e.c(a9, this.f8097v1);
                this.f8099w1 = a9;
                return;
            }
            if (z9 || (onBackInvokedDispatcher = this.f8099w1) == null) {
                return;
            }
            androidx.appcompat.widget.Toolbar.e.d(onBackInvokedDispatcher, this.f8097v1);
            this.f8099w1 = null;
        }
    }

    void a() {
        for (int size = this.f8084k1.size() - 1; size >= 0; size--) {
            addView((android.view.View) this.f8084k1.get(size));
        }
        this.f8084k1.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof androidx.appcompat.widget.Toolbar.g);
    }

    public boolean d() {
        androidx.appcompat.widget.ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f8063a) != null && actionMenuView.K();
    }

    public void e() {
        androidx.appcompat.widget.Toolbar.f fVar = this.f8092r1;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f8111b;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8063a;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f8077h == null) {
            androidx.appcompat.widget.C0794l c0794l = new androidx.appcompat.widget.C0794l(getContext(), null, n.AbstractC2960a.f28924K);
            this.f8077h = c0794l;
            c0794l.setImageDrawable(this.f8073f);
            this.f8077h.setContentDescription(this.f8075g);
            androidx.appcompat.widget.Toolbar.g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f7275a = (this.f8098w & 112) | 8388611;
            generateDefaultLayoutParams.f8113b = 2;
            this.f8077h.setLayoutParams(generateDefaultLayoutParams);
            this.f8077h.setOnClickListener(new androidx.appcompat.widget.Toolbar.d());
        }
    }

    public java.lang.CharSequence getCollapseContentDescription() {
        android.widget.ImageButton imageButton = this.f8077h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public android.graphics.drawable.Drawable getCollapseIcon() {
        android.widget.ImageButton imageButton = this.f8077h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        androidx.appcompat.widget.O o9 = this.f8062Z0;
        if (o9 != null) {
            return o9.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i9 = this.f8066b1;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        androidx.appcompat.widget.O o9 = this.f8062Z0;
        if (o9 != null) {
            return o9.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        androidx.appcompat.widget.O o9 = this.f8062Z0;
        if (o9 != null) {
            return o9.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        androidx.appcompat.widget.O o9 = this.f8062Z0;
        if (o9 != null) {
            return o9.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i9 = this.f8064a1;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e N9;
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8063a;
        return (actionMenuView == null || (N9 = actionMenuView.N()) == null || !N9.hasVisibleItems()) ? getContentInsetEnd() : java.lang.Math.max(getContentInsetEnd(), java.lang.Math.max(this.f8066b1, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? java.lang.Math.max(getContentInsetStart(), java.lang.Math.max(this.f8064a1, 0)) : getContentInsetStart();
    }

    public android.graphics.drawable.Drawable getLogo() {
        android.widget.ImageView imageView = this.f8071e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public java.lang.CharSequence getLogoDescription() {
        android.widget.ImageView imageView = this.f8071e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public android.view.Menu getMenu() {
        j();
        return this.f8063a.getMenu();
    }

    android.view.View getNavButtonView() {
        return this.f8069d;
    }

    public java.lang.CharSequence getNavigationContentDescription() {
        android.widget.ImageButton imageButton = this.f8069d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public android.graphics.drawable.Drawable getNavigationIcon() {
        android.widget.ImageButton imageButton = this.f8069d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f8091q1;
    }

    public android.graphics.drawable.Drawable getOverflowIcon() {
        j();
        return this.f8063a.getOverflowIcon();
    }

    android.content.Context getPopupContext() {
        return this.f8081j;
    }

    public int getPopupTheme() {
        return this.f8083k;
    }

    public java.lang.CharSequence getSubtitle() {
        return this.f8072e1;
    }

    final android.widget.TextView getSubtitleTextView() {
        return this.f8067c;
    }

    public java.lang.CharSequence getTitle() {
        return this.f8070d1;
    }

    public int getTitleMarginBottom() {
        return this.f8061Y0;
    }

    public int getTitleMarginEnd() {
        return this.f8059W0;
    }

    public int getTitleMarginStart() {
        return this.f8102y;
    }

    public int getTitleMarginTop() {
        return this.f8060X0;
    }

    final android.widget.TextView getTitleTextView() {
        return this.f8065b;
    }

    public androidx.appcompat.widget.D getWrapper() {
        if (this.f8090p1 == null) {
            this.f8090p1 = new androidx.appcompat.widget.a0(this, true);
        }
        return this.f8090p1;
    }

    @Override // W.InterfaceC0703w
    public void l(W.InterfaceC0708z interfaceC0708z) {
        this.f8087m1.a(interfaceC0708z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public androidx.appcompat.widget.Toolbar.g generateDefaultLayoutParams() {
        return new androidx.appcompat.widget.Toolbar.g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public androidx.appcompat.widget.Toolbar.g generateLayoutParams(android.util.AttributeSet attributeSet) {
        return new androidx.appcompat.widget.Toolbar.g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        S();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f8103y1);
        S();
    }

    @Override // android.view.View
    public boolean onHoverEvent(android.view.MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f8080i1 = false;
        }
        if (!this.f8080i1) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f8080i1 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f8080i1 = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0298 A[LOOP:0: B:40:0x0296->B:41:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b6 A[LOOP:1: B:44:0x02b4->B:45:0x02b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02ec A[LOOP:2: B:53:0x02ea->B:54:0x02ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        int[] iArr2 = this.f8086l1;
        boolean b9 = androidx.appcompat.widget.h0.b(this);
        int i18 = !b9 ? 1 : 0;
        if (Q(this.f8069d)) {
            H(this.f8069d, i9, 0, i10, 0, this.f8100x);
            i11 = this.f8069d.getMeasuredWidth() + t(this.f8069d);
            i12 = java.lang.Math.max(0, this.f8069d.getMeasuredHeight() + u(this.f8069d));
            i13 = android.view.View.combineMeasuredStates(0, this.f8069d.getMeasuredState());
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
        }
        if (Q(this.f8077h)) {
            H(this.f8077h, i9, 0, i10, 0, this.f8100x);
            i11 = this.f8077h.getMeasuredWidth() + t(this.f8077h);
            i12 = java.lang.Math.max(i12, this.f8077h.getMeasuredHeight() + u(this.f8077h));
            i13 = android.view.View.combineMeasuredStates(i13, this.f8077h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = java.lang.Math.max(currentContentInsetStart, i11);
        iArr2[b9 ? 1 : 0] = java.lang.Math.max(0, currentContentInsetStart - i11);
        if (Q(this.f8063a)) {
            H(this.f8063a, i9, max, i10, 0, this.f8100x);
            i14 = this.f8063a.getMeasuredWidth() + t(this.f8063a);
            i12 = java.lang.Math.max(i12, this.f8063a.getMeasuredHeight() + u(this.f8063a));
            i13 = android.view.View.combineMeasuredStates(i13, this.f8063a.getMeasuredState());
        } else {
            i14 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + java.lang.Math.max(currentContentInsetEnd, i14);
        iArr2[i18] = java.lang.Math.max(0, currentContentInsetEnd - i14);
        if (Q(this.f8079i)) {
            iArr = iArr2;
            max2 += G(this.f8079i, i9, max2, i10, 0, iArr);
            i12 = java.lang.Math.max(i12, this.f8079i.getMeasuredHeight() + u(this.f8079i));
            i13 = android.view.View.combineMeasuredStates(i13, this.f8079i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (Q(this.f8071e)) {
            max2 += G(this.f8071e, i9, max2, i10, 0, iArr);
            i12 = java.lang.Math.max(i12, this.f8071e.getMeasuredHeight() + u(this.f8071e));
            i13 = android.view.View.combineMeasuredStates(i13, this.f8071e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i19 = 0; i19 < childCount; i19++) {
            android.view.View childAt = getChildAt(i19);
            if (((androidx.appcompat.widget.Toolbar.g) childAt.getLayoutParams()).f8113b == 0 && Q(childAt)) {
                max2 += G(childAt, i9, max2, i10, 0, iArr);
                int max3 = java.lang.Math.max(i12, childAt.getMeasuredHeight() + u(childAt));
                i13 = android.view.View.combineMeasuredStates(i13, childAt.getMeasuredState());
                i12 = max3;
            } else {
                max2 = max2;
            }
        }
        int i20 = max2;
        int i21 = this.f8060X0 + this.f8061Y0;
        int i22 = this.f8102y + this.f8059W0;
        if (Q(this.f8065b)) {
            G(this.f8065b, i9, i20 + i22, i10, i21, iArr);
            int measuredWidth = this.f8065b.getMeasuredWidth() + t(this.f8065b);
            int measuredHeight = this.f8065b.getMeasuredHeight() + u(this.f8065b);
            i16 = measuredWidth;
            i15 = android.view.View.combineMeasuredStates(i13, this.f8065b.getMeasuredState());
            i17 = measuredHeight;
        } else {
            i15 = i13;
            i16 = 0;
            i17 = 0;
        }
        if (Q(this.f8067c)) {
            i16 = java.lang.Math.max(i16, G(this.f8067c, i9, i20 + i22, i10, i21 + i17, iArr));
            i17 += this.f8067c.getMeasuredHeight() + u(this.f8067c);
            i15 = android.view.View.combineMeasuredStates(i15, this.f8067c.getMeasuredState());
        }
        int max4 = java.lang.Math.max(i12, i17);
        setMeasuredDimension(android.view.View.resolveSizeAndState(java.lang.Math.max(i20 + i16 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i9, (-16777216) & i15), P() ? 0 : android.view.View.resolveSizeAndState(java.lang.Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i10, i15 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(android.os.Parcelable parcelable) {
        android.view.MenuItem findItem;
        if (!(parcelable instanceof androidx.appcompat.widget.Toolbar.SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        androidx.appcompat.widget.Toolbar.SavedState savedState = (androidx.appcompat.widget.Toolbar.SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8063a;
        androidx.appcompat.view.menu.e N9 = actionMenuView != null ? actionMenuView.N() : null;
        int i9 = savedState.f8104c;
        if (i9 != 0 && this.f8092r1 != null && N9 != null && (findItem = N9.findItem(i9)) != null) {
            findItem.expandActionView();
        }
        if (savedState.f8105d) {
            J();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        h();
        this.f8062Z0.f(i9 == 1);
    }

    @Override // android.view.View
    protected android.os.Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        androidx.appcompat.widget.Toolbar.SavedState savedState = new androidx.appcompat.widget.Toolbar.SavedState(super.onSaveInstanceState());
        androidx.appcompat.widget.Toolbar.f fVar = this.f8092r1;
        if (fVar != null && (gVar = fVar.f8111b) != null) {
            savedState.f8104c = gVar.getItemId();
        }
        savedState.f8105d = D();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8078h1 = false;
        }
        if (!this.f8078h1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f8078h1 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f8078h1 = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public androidx.appcompat.widget.Toolbar.g generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof androidx.appcompat.widget.Toolbar.g ? new androidx.appcompat.widget.Toolbar.g((androidx.appcompat.widget.Toolbar.g) layoutParams) : layoutParams instanceof androidx.appcompat.app.AbstractC0778a.C0143a ? new androidx.appcompat.widget.Toolbar.g((androidx.appcompat.app.AbstractC0778a.C0143a) layoutParams) : layoutParams instanceof android.view.ViewGroup.MarginLayoutParams ? new androidx.appcompat.widget.Toolbar.g((android.view.ViewGroup.MarginLayoutParams) layoutParams) : new androidx.appcompat.widget.Toolbar.g(layoutParams);
    }

    public void setBackInvokedCallbackEnabled(boolean z9) {
        if (this.f8101x1 != z9) {
            this.f8101x1 = z9;
            S();
        }
    }

    public void setCollapseContentDescription(int i9) {
        setCollapseContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setCollapseIcon(int i9) {
        setCollapseIcon(o.AbstractC3024a.b(getContext(), i9));
    }

    public void setCollapsible(boolean z9) {
        this.f8095u1 = z9;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.f8066b1) {
            this.f8066b1 = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.f8064a1) {
            this.f8064a1 = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i9) {
        setLogo(o.AbstractC3024a.b(getContext(), i9));
    }

    public void setLogoDescription(int i9) {
        setLogoDescription(getContext().getText(i9));
    }

    public void setNavigationContentDescription(int i9) {
        setNavigationContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setNavigationIcon(int i9) {
        setNavigationIcon(o.AbstractC3024a.b(getContext(), i9));
    }

    public void setNavigationOnClickListener(android.view.View.OnClickListener onClickListener) {
        m();
        this.f8069d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(androidx.appcompat.widget.Toolbar.h hVar) {
    }

    public void setOverflowIcon(android.graphics.drawable.Drawable drawable) {
        j();
        this.f8063a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i9) {
        if (this.f8083k != i9) {
            this.f8083k = i9;
            if (i9 == 0) {
                this.f8081j = getContext();
            } else {
                this.f8081j = new android.view.ContextThemeWrapper(getContext(), i9);
            }
        }
    }

    public void setSubtitle(int i9) {
        setSubtitle(getContext().getText(i9));
    }

    public void setSubtitleTextColor(int i9) {
        setSubtitleTextColor(android.content.res.ColorStateList.valueOf(i9));
    }

    public void setTitle(int i9) {
        setTitle(getContext().getText(i9));
    }

    public void setTitleMarginBottom(int i9) {
        this.f8061Y0 = i9;
        requestLayout();
    }

    public void setTitleMarginEnd(int i9) {
        this.f8059W0 = i9;
        requestLayout();
    }

    public void setTitleMarginStart(int i9) {
        this.f8102y = i9;
        requestLayout();
    }

    public void setTitleMarginTop(int i9) {
        this.f8060X0 = i9;
        requestLayout();
    }

    public void setTitleTextColor(int i9) {
        setTitleTextColor(android.content.res.ColorStateList.valueOf(i9));
    }

    @Override // W.InterfaceC0703w
    public void w(W.InterfaceC0708z interfaceC0708z) {
        this.f8087m1.f(interfaceC0708z);
    }

    public boolean x() {
        androidx.appcompat.widget.Toolbar.f fVar = this.f8092r1;
        return (fVar == null || fVar.f8111b == null) ? false : true;
    }

    public boolean y() {
        androidx.appcompat.widget.ActionMenuView actionMenuView = this.f8063a;
        return actionMenuView != null && actionMenuView.H();
    }

    public void z(int i9) {
        getMenuInflater().inflate(i9, getMenu());
    }

    public static class g extends androidx.appcompat.app.AbstractC0778a.C0143a {

        /* renamed from: b, reason: collision with root package name */
        int f8113b;

        public g(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8113b = 0;
        }

        void a(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((android.view.ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((android.view.ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((android.view.ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((android.view.ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i9, int i10) {
            super(i9, i10);
            this.f8113b = 0;
            this.f7275a = 8388627;
        }

        public g(androidx.appcompat.widget.Toolbar.g gVar) {
            super((androidx.appcompat.app.AbstractC0778a.C0143a) gVar);
            this.f8113b = 0;
            this.f8113b = gVar.f8113b;
        }

        public g(androidx.appcompat.app.AbstractC0778a.C0143a c0143a) {
            super(c0143a);
            this.f8113b = 0;
        }

        public g(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8113b = 0;
            a(marginLayoutParams);
        }

        public g(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8113b = 0;
        }
    }

    public Toolbar(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8068c1 = 8388627;
        this.f8082j1 = new java.util.ArrayList();
        this.f8084k1 = new java.util.ArrayList();
        this.f8086l1 = new int[2];
        this.f8087m1 = new W.C0705x(new java.lang.Runnable() { // from class: androidx.appcompat.widget.Y
            @Override // java.lang.Runnable
            public final void run() {
                androidx.appcompat.widget.Toolbar.this.A();
            }
        });
        this.f8088n1 = new java.util.ArrayList();
        this.f8089o1 = new androidx.appcompat.widget.Toolbar.a();
        this.f8103y1 = new androidx.appcompat.widget.Toolbar.b();
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(getContext(), attributeSet, n.j.f29252f3, i9, 0);
        W.X.m0(this, context, n.j.f29252f3, attributeSet, v9.r(), i9, 0);
        this.f8085l = v9.n(n.j.f29138H3, 0);
        this.f8096v = v9.n(n.j.f29347y3, 0);
        this.f8068c1 = v9.l(n.j.f29257g3, this.f8068c1);
        this.f8098w = v9.l(n.j.f29262h3, 48);
        int e9 = v9.e(n.j.f29108B3, 0);
        e9 = v9.s(n.j.f29133G3) ? v9.e(n.j.f29133G3, e9) : e9;
        this.f8061Y0 = e9;
        this.f8060X0 = e9;
        this.f8059W0 = e9;
        this.f8102y = e9;
        int e10 = v9.e(n.j.f29123E3, -1);
        if (e10 >= 0) {
            this.f8102y = e10;
        }
        int e11 = v9.e(n.j.f29118D3, -1);
        if (e11 >= 0) {
            this.f8059W0 = e11;
        }
        int e12 = v9.e(n.j.f29128F3, -1);
        if (e12 >= 0) {
            this.f8060X0 = e12;
        }
        int e13 = v9.e(n.j.f29113C3, -1);
        if (e13 >= 0) {
            this.f8061Y0 = e13;
        }
        this.f8100x = v9.f(n.j.f29317s3, -1);
        int e14 = v9.e(n.j.f29297o3, Integer.MIN_VALUE);
        int e15 = v9.e(n.j.f29277k3, Integer.MIN_VALUE);
        int f9 = v9.f(n.j.f29287m3, 0);
        int f10 = v9.f(n.j.f29292n3, 0);
        h();
        this.f8062Z0.e(f9, f10);
        if (e14 != Integer.MIN_VALUE || e15 != Integer.MIN_VALUE) {
            this.f8062Z0.g(e14, e15);
        }
        this.f8064a1 = v9.e(n.j.f29302p3, Integer.MIN_VALUE);
        this.f8066b1 = v9.e(n.j.f29282l3, Integer.MIN_VALUE);
        this.f8073f = v9.g(n.j.f29272j3);
        this.f8075g = v9.p(n.j.f29267i3);
        java.lang.CharSequence p9 = v9.p(n.j.f29103A3);
        if (!android.text.TextUtils.isEmpty(p9)) {
            setTitle(p9);
        }
        java.lang.CharSequence p10 = v9.p(n.j.f29342x3);
        if (!android.text.TextUtils.isEmpty(p10)) {
            setSubtitle(p10);
        }
        this.f8081j = getContext();
        setPopupTheme(v9.n(n.j.f29337w3, 0));
        android.graphics.drawable.Drawable g9 = v9.g(n.j.f29332v3);
        if (g9 != null) {
            setNavigationIcon(g9);
        }
        java.lang.CharSequence p11 = v9.p(n.j.f29327u3);
        if (!android.text.TextUtils.isEmpty(p11)) {
            setNavigationContentDescription(p11);
        }
        android.graphics.drawable.Drawable g10 = v9.g(n.j.f29307q3);
        if (g10 != null) {
            setLogo(g10);
        }
        java.lang.CharSequence p12 = v9.p(n.j.f29312r3);
        if (!android.text.TextUtils.isEmpty(p12)) {
            setLogoDescription(p12);
        }
        if (v9.s(n.j.f29143I3)) {
            setTitleTextColor(v9.c(n.j.f29143I3));
        }
        if (v9.s(n.j.f29352z3)) {
            setSubtitleTextColor(v9.c(n.j.f29352z3));
        }
        if (v9.s(n.j.f29322t3)) {
            z(v9.n(n.j.f29322t3, 0));
        }
        v9.x();
    }

    public void setCollapseContentDescription(java.lang.CharSequence charSequence) {
        if (!android.text.TextUtils.isEmpty(charSequence)) {
            g();
        }
        android.widget.ImageButton imageButton = this.f8077h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(android.graphics.drawable.Drawable drawable) {
        if (drawable != null) {
            g();
            this.f8077h.setImageDrawable(drawable);
        } else {
            android.widget.ImageButton imageButton = this.f8077h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f8073f);
            }
        }
    }

    public void setLogo(android.graphics.drawable.Drawable drawable) {
        if (drawable != null) {
            i();
            if (!B(this.f8071e)) {
                c(this.f8071e, true);
            }
        } else {
            android.widget.ImageView imageView = this.f8071e;
            if (imageView != null && B(imageView)) {
                removeView(this.f8071e);
                this.f8084k1.remove(this.f8071e);
            }
        }
        android.widget.ImageView imageView2 = this.f8071e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(java.lang.CharSequence charSequence) {
        if (!android.text.TextUtils.isEmpty(charSequence)) {
            i();
        }
        android.widget.ImageView imageView = this.f8071e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(java.lang.CharSequence charSequence) {
        if (!android.text.TextUtils.isEmpty(charSequence)) {
            m();
        }
        android.widget.ImageButton imageButton = this.f8069d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            androidx.appcompat.widget.b0.a(this.f8069d, charSequence);
        }
    }

    public void setNavigationIcon(android.graphics.drawable.Drawable drawable) {
        if (drawable != null) {
            m();
            if (!B(this.f8069d)) {
                c(this.f8069d, true);
            }
        } else {
            android.widget.ImageButton imageButton = this.f8069d;
            if (imageButton != null && B(imageButton)) {
                removeView(this.f8069d);
                this.f8084k1.remove(this.f8069d);
            }
        }
        android.widget.ImageButton imageButton2 = this.f8069d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(java.lang.CharSequence charSequence) {
        if (android.text.TextUtils.isEmpty(charSequence)) {
            android.widget.TextView textView = this.f8067c;
            if (textView != null && B(textView)) {
                removeView(this.f8067c);
                this.f8084k1.remove(this.f8067c);
            }
        } else {
            if (this.f8067c == null) {
                android.content.Context context = getContext();
                androidx.appcompat.widget.AppCompatTextView appCompatTextView = new androidx.appcompat.widget.AppCompatTextView(context);
                this.f8067c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f8067c.setEllipsize(android.text.TextUtils.TruncateAt.END);
                int i9 = this.f8096v;
                if (i9 != 0) {
                    this.f8067c.setTextAppearance(context, i9);
                }
                android.content.res.ColorStateList colorStateList = this.f8076g1;
                if (colorStateList != null) {
                    this.f8067c.setTextColor(colorStateList);
                }
            }
            if (!B(this.f8067c)) {
                c(this.f8067c, true);
            }
        }
        android.widget.TextView textView2 = this.f8067c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f8072e1 = charSequence;
    }

    public void setSubtitleTextColor(@androidx.annotation.NonNull android.content.res.ColorStateList colorStateList) {
        this.f8076g1 = colorStateList;
        android.widget.TextView textView = this.f8067c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(java.lang.CharSequence charSequence) {
        if (android.text.TextUtils.isEmpty(charSequence)) {
            android.widget.TextView textView = this.f8065b;
            if (textView != null && B(textView)) {
                removeView(this.f8065b);
                this.f8084k1.remove(this.f8065b);
            }
        } else {
            if (this.f8065b == null) {
                android.content.Context context = getContext();
                androidx.appcompat.widget.AppCompatTextView appCompatTextView = new androidx.appcompat.widget.AppCompatTextView(context);
                this.f8065b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f8065b.setEllipsize(android.text.TextUtils.TruncateAt.END);
                int i9 = this.f8085l;
                if (i9 != 0) {
                    this.f8065b.setTextAppearance(context, i9);
                }
                android.content.res.ColorStateList colorStateList = this.f8074f1;
                if (colorStateList != null) {
                    this.f8065b.setTextColor(colorStateList);
                }
            }
            if (!B(this.f8065b)) {
                c(this.f8065b, true);
            }
        }
        android.widget.TextView textView2 = this.f8065b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f8070d1 = charSequence;
    }

    public void setTitleTextColor(@androidx.annotation.NonNull android.content.res.ColorStateList colorStateList) {
        this.f8074f1 = colorStateList;
        android.widget.TextView textView = this.f8065b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final android.os.Parcelable.Creator<androidx.appcompat.widget.Toolbar.SavedState> CREATOR = new androidx.appcompat.widget.Toolbar.SavedState.a();

        /* renamed from: c, reason: collision with root package name */
        int f8104c;

        /* renamed from: d, reason: collision with root package name */
        boolean f8105d;

        class a implements android.os.Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.appcompat.widget.Toolbar.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.appcompat.widget.Toolbar.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.appcompat.widget.Toolbar.SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
                return new androidx.appcompat.widget.Toolbar.SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public androidx.appcompat.widget.Toolbar.SavedState[] newArray(int i9) {
                return new androidx.appcompat.widget.Toolbar.SavedState[i9];
            }
        }

        public SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8104c = parcel.readInt();
            this.f8105d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f8104c);
            parcel.writeInt(this.f8105d ? 1 : 0);
        }

        public SavedState(android.os.Parcelable parcelable) {
            super(parcelable);
        }
    }
}
