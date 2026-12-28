package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class J implements s.InterfaceC3211e {

    /* renamed from: j1, reason: collision with root package name */
    private static java.lang.reflect.Method f7839j1;

    /* renamed from: k1, reason: collision with root package name */
    private static java.lang.reflect.Method f7840k1;

    /* renamed from: l1, reason: collision with root package name */
    private static java.lang.reflect.Method f7841l1;

    /* renamed from: W0, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7842W0;

    /* renamed from: X, reason: collision with root package name */
    private int f7843X;

    /* renamed from: X0, reason: collision with root package name */
    private android.widget.AdapterView.OnItemClickListener f7844X0;

    /* renamed from: Y, reason: collision with root package name */
    private android.database.DataSetObserver f7845Y;

    /* renamed from: Y0, reason: collision with root package name */
    private android.widget.AdapterView.OnItemSelectedListener f7846Y0;

    /* renamed from: Z, reason: collision with root package name */
    private android.view.View f7847Z;

    /* renamed from: Z0, reason: collision with root package name */
    final androidx.appcompat.widget.J.i f7848Z0;

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f7849a;

    /* renamed from: a1, reason: collision with root package name */
    private final androidx.appcompat.widget.J.h f7850a1;

    /* renamed from: b, reason: collision with root package name */
    private android.widget.ListAdapter f7851b;

    /* renamed from: b1, reason: collision with root package name */
    private final androidx.appcompat.widget.J.g f7852b1;

    /* renamed from: c, reason: collision with root package name */
    androidx.appcompat.widget.F f7853c;

    /* renamed from: c1, reason: collision with root package name */
    private final androidx.appcompat.widget.J.e f7854c1;

    /* renamed from: d, reason: collision with root package name */
    private int f7855d;

    /* renamed from: d1, reason: collision with root package name */
    private java.lang.Runnable f7856d1;

    /* renamed from: e, reason: collision with root package name */
    private int f7857e;

    /* renamed from: e1, reason: collision with root package name */
    final android.os.Handler f7858e1;

    /* renamed from: f, reason: collision with root package name */
    private int f7859f;

    /* renamed from: f1, reason: collision with root package name */
    private final android.graphics.Rect f7860f1;

    /* renamed from: g, reason: collision with root package name */
    private int f7861g;

    /* renamed from: g1, reason: collision with root package name */
    private android.graphics.Rect f7862g1;

    /* renamed from: h, reason: collision with root package name */
    private int f7863h;

    /* renamed from: h1, reason: collision with root package name */
    private boolean f7864h1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7865i;

    /* renamed from: i1, reason: collision with root package name */
    android.widget.PopupWindow f7866i1;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7867j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7868k;

    /* renamed from: l, reason: collision with root package name */
    private int f7869l;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7870v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7871w;

    /* renamed from: x, reason: collision with root package name */
    int f7872x;

    /* renamed from: y, reason: collision with root package name */
    private android.view.View f7873y;

    class a implements java.lang.Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            android.view.View t9 = androidx.appcompat.widget.J.this.t();
            if (t9 == null || t9.getWindowToken() == null) {
                return;
            }
            androidx.appcompat.widget.J.this.h();
        }
    }

    class b implements android.widget.AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
            androidx.appcompat.widget.F f9;
            if (i9 == -1 || (f9 = androidx.appcompat.widget.J.this.f7853c) == null) {
                return;
            }
            f9.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(android.widget.AdapterView adapterView) {
        }
    }

    static class c {
        static int a(android.widget.PopupWindow popupWindow, android.view.View view, int i9, boolean z9) {
            return popupWindow.getMaxAvailableHeight(view, i9, z9);
        }
    }

    static class d {
        static void a(android.widget.PopupWindow popupWindow, android.graphics.Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(android.widget.PopupWindow popupWindow, boolean z9) {
            popupWindow.setIsClippedToScreen(z9);
        }
    }

    private class e implements java.lang.Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.widget.J.this.r();
        }
    }

    private class f extends android.database.DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (androidx.appcompat.widget.J.this.a()) {
                androidx.appcompat.widget.J.this.h();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            androidx.appcompat.widget.J.this.dismiss();
        }
    }

    private class g implements android.widget.AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(android.widget.AbsListView absListView, int i9, int i10, int i11) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(android.widget.AbsListView absListView, int i9) {
            if (i9 != 1 || androidx.appcompat.widget.J.this.A() || androidx.appcompat.widget.J.this.f7866i1.getContentView() == null) {
                return;
            }
            androidx.appcompat.widget.J j9 = androidx.appcompat.widget.J.this;
            j9.f7858e1.removeCallbacks(j9.f7848Z0);
            androidx.appcompat.widget.J.this.f7848Z0.run();
        }
    }

    private class h implements android.view.View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
            android.widget.PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x9 = (int) motionEvent.getX();
            int y9 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = androidx.appcompat.widget.J.this.f7866i1) != null && popupWindow.isShowing() && x9 >= 0 && x9 < androidx.appcompat.widget.J.this.f7866i1.getWidth() && y9 >= 0 && y9 < androidx.appcompat.widget.J.this.f7866i1.getHeight()) {
                androidx.appcompat.widget.J j9 = androidx.appcompat.widget.J.this;
                j9.f7858e1.postDelayed(j9.f7848Z0, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            androidx.appcompat.widget.J j10 = androidx.appcompat.widget.J.this;
            j10.f7858e1.removeCallbacks(j10.f7848Z0);
            return false;
        }
    }

    private class i implements java.lang.Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.widget.F f9 = androidx.appcompat.widget.J.this.f7853c;
            if (f9 == null || !f9.isAttachedToWindow() || androidx.appcompat.widget.J.this.f7853c.getCount() <= androidx.appcompat.widget.J.this.f7853c.getChildCount()) {
                return;
            }
            int childCount = androidx.appcompat.widget.J.this.f7853c.getChildCount();
            androidx.appcompat.widget.J j9 = androidx.appcompat.widget.J.this;
            if (childCount <= j9.f7872x) {
                j9.f7866i1.setInputMethodMode(2);
                androidx.appcompat.widget.J.this.h();
            }
        }
    }

    static {
        int i9 = android.os.Build.VERSION.SDK_INT;
        java.lang.Class cls = java.lang.Boolean.TYPE;
        if (i9 <= 28) {
            try {
                f7839j1 = android.widget.PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (java.lang.NoSuchMethodException unused) {
                android.util.Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f7841l1 = android.widget.PopupWindow.class.getDeclaredMethod("setEpicenterBounds", android.graphics.Rect.class);
            } catch (java.lang.NoSuchMethodException unused2) {
                android.util.Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (android.os.Build.VERSION.SDK_INT <= 23) {
            try {
                f7840k1 = android.widget.PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", android.view.View.class, java.lang.Integer.TYPE, cls);
            } catch (java.lang.NoSuchMethodException unused3) {
                android.util.Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public J(android.content.Context context) {
        this(context, null, n.AbstractC2960a.f28915B);
    }

    private void C() {
        android.view.View view = this.f7873y;
        if (view != null) {
            android.view.ViewParent parent = view.getParent();
            if (parent instanceof android.view.ViewGroup) {
                ((android.view.ViewGroup) parent).removeView(this.f7873y);
            }
        }
    }

    private void O(boolean z9) {
        if (android.os.Build.VERSION.SDK_INT > 28) {
            androidx.appcompat.widget.J.d.b(this.f7866i1, z9);
            return;
        }
        java.lang.reflect.Method method = f7839j1;
        if (method != null) {
            try {
                method.invoke(this.f7866i1, java.lang.Boolean.valueOf(z9));
            } catch (java.lang.Exception unused) {
                android.util.Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int q() {
        int i9;
        int i10;
        int makeMeasureSpec;
        int i11;
        if (this.f7853c == null) {
            android.content.Context context = this.f7849a;
            this.f7856d1 = new androidx.appcompat.widget.J.a();
            androidx.appcompat.widget.F s9 = s(context, !this.f7864h1);
            this.f7853c = s9;
            android.graphics.drawable.Drawable drawable = this.f7842W0;
            if (drawable != null) {
                s9.setSelector(drawable);
            }
            this.f7853c.setAdapter(this.f7851b);
            this.f7853c.setOnItemClickListener(this.f7844X0);
            this.f7853c.setFocusable(true);
            this.f7853c.setFocusableInTouchMode(true);
            this.f7853c.setOnItemSelectedListener(new androidx.appcompat.widget.J.b());
            this.f7853c.setOnScrollListener(this.f7852b1);
            android.widget.AdapterView.OnItemSelectedListener onItemSelectedListener = this.f7846Y0;
            if (onItemSelectedListener != null) {
                this.f7853c.setOnItemSelectedListener(onItemSelectedListener);
            }
            android.view.View view = this.f7853c;
            android.view.View view2 = this.f7873y;
            if (view2 != null) {
                android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(context);
                linearLayout.setOrientation(1);
                android.view.ViewGroup.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f7843X;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i12 != 1) {
                    android.util.Log.e("ListPopupWindow", "Invalid hint position " + this.f7843X);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f7857e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(android.view.View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                android.widget.LinearLayout.LayoutParams layoutParams2 = (android.widget.LinearLayout.LayoutParams) view2.getLayoutParams();
                i9 = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                i9 = 0;
            }
            this.f7866i1.setContentView(view);
        } else {
            android.view.View view3 = this.f7873y;
            if (view3 != null) {
                android.widget.LinearLayout.LayoutParams layoutParams3 = (android.widget.LinearLayout.LayoutParams) view3.getLayoutParams();
                i9 = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i9 = 0;
            }
        }
        android.graphics.drawable.Drawable background = this.f7866i1.getBackground();
        if (background != null) {
            background.getPadding(this.f7860f1);
            android.graphics.Rect rect = this.f7860f1;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f7865i) {
                this.f7861g = -i14;
            }
        } else {
            this.f7860f1.setEmpty();
            i10 = 0;
        }
        int u9 = u(t(), this.f7861g, this.f7866i1.getInputMethodMode() == 2);
        if (this.f7870v || this.f7855d == -1) {
            return u9 + i10;
        }
        int i15 = this.f7857e;
        if (i15 == -2) {
            int i16 = this.f7849a.getResources().getDisplayMetrics().widthPixels;
            android.graphics.Rect rect2 = this.f7860f1;
            makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f7849a.getResources().getDisplayMetrics().widthPixels;
            android.graphics.Rect rect3 = this.f7860f1;
            makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int d9 = this.f7853c.d(makeMeasureSpec, 0, -1, u9 - i9, -1);
        if (d9 > 0) {
            i9 += i10 + this.f7853c.getPaddingTop() + this.f7853c.getPaddingBottom();
        }
        return d9 + i9;
    }

    private int u(android.view.View view, int i9, boolean z9) {
        if (android.os.Build.VERSION.SDK_INT > 23) {
            return androidx.appcompat.widget.J.c.a(this.f7866i1, view, i9, z9);
        }
        java.lang.reflect.Method method = f7840k1;
        if (method != null) {
            try {
                return ((java.lang.Integer) method.invoke(this.f7866i1, view, java.lang.Integer.valueOf(i9), java.lang.Boolean.valueOf(z9))).intValue();
            } catch (java.lang.Exception unused) {
                android.util.Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f7866i1.getMaxAvailableHeight(view, i9);
    }

    public boolean A() {
        return this.f7866i1.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.f7864h1;
    }

    public void D(android.view.View view) {
        this.f7847Z = view;
    }

    public void E(int i9) {
        this.f7866i1.setAnimationStyle(i9);
    }

    public void F(int i9) {
        android.graphics.drawable.Drawable background = this.f7866i1.getBackground();
        if (background == null) {
            R(i9);
            return;
        }
        background.getPadding(this.f7860f1);
        android.graphics.Rect rect = this.f7860f1;
        this.f7857e = rect.left + rect.right + i9;
    }

    public void G(int i9) {
        this.f7869l = i9;
    }

    public void H(android.graphics.Rect rect) {
        this.f7862g1 = rect != null ? new android.graphics.Rect(rect) : null;
    }

    public void I(int i9) {
        this.f7866i1.setInputMethodMode(i9);
    }

    public void J(boolean z9) {
        this.f7864h1 = z9;
        this.f7866i1.setFocusable(z9);
    }

    public void K(android.widget.PopupWindow.OnDismissListener onDismissListener) {
        this.f7866i1.setOnDismissListener(onDismissListener);
    }

    public void L(android.widget.AdapterView.OnItemClickListener onItemClickListener) {
        this.f7844X0 = onItemClickListener;
    }

    public void M(android.widget.AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f7846Y0 = onItemSelectedListener;
    }

    public void N(boolean z9) {
        this.f7868k = true;
        this.f7867j = z9;
    }

    public void P(int i9) {
        this.f7843X = i9;
    }

    public void Q(int i9) {
        androidx.appcompat.widget.F f9 = this.f7853c;
        if (!a() || f9 == null) {
            return;
        }
        f9.setListSelectionHidden(false);
        f9.setSelection(i9);
        if (f9.getChoiceMode() != 0) {
            f9.setItemChecked(i9, true);
        }
    }

    public void R(int i9) {
        this.f7857e = i9;
    }

    @Override // s.InterfaceC3211e
    public boolean a() {
        return this.f7866i1.isShowing();
    }

    public int b() {
        return this.f7859f;
    }

    public void d(int i9) {
        this.f7859f = i9;
    }

    @Override // s.InterfaceC3211e
    public void dismiss() {
        this.f7866i1.dismiss();
        C();
        this.f7866i1.setContentView(null);
        this.f7853c = null;
        this.f7858e1.removeCallbacks(this.f7848Z0);
    }

    public android.graphics.drawable.Drawable g() {
        return this.f7866i1.getBackground();
    }

    @Override // s.InterfaceC3211e
    public void h() {
        int q9 = q();
        boolean A9 = A();
        androidx.core.widget.g.b(this.f7866i1, this.f7863h);
        if (this.f7866i1.isShowing()) {
            if (t().isAttachedToWindow()) {
                int i9 = this.f7857e;
                if (i9 == -1) {
                    i9 = -1;
                } else if (i9 == -2) {
                    i9 = t().getWidth();
                }
                int i10 = this.f7855d;
                if (i10 == -1) {
                    if (!A9) {
                        q9 = -1;
                    }
                    if (A9) {
                        this.f7866i1.setWidth(this.f7857e == -1 ? -1 : 0);
                        this.f7866i1.setHeight(0);
                    } else {
                        this.f7866i1.setWidth(this.f7857e == -1 ? -1 : 0);
                        this.f7866i1.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    q9 = i10;
                }
                this.f7866i1.setOutsideTouchable((this.f7871w || this.f7870v) ? false : true);
                this.f7866i1.update(t(), this.f7859f, this.f7861g, i9 < 0 ? -1 : i9, q9 < 0 ? -1 : q9);
                return;
            }
            return;
        }
        int i11 = this.f7857e;
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = t().getWidth();
        }
        int i12 = this.f7855d;
        if (i12 == -1) {
            q9 = -1;
        } else if (i12 != -2) {
            q9 = i12;
        }
        this.f7866i1.setWidth(i11);
        this.f7866i1.setHeight(q9);
        O(true);
        this.f7866i1.setOutsideTouchable((this.f7871w || this.f7870v) ? false : true);
        this.f7866i1.setTouchInterceptor(this.f7850a1);
        if (this.f7868k) {
            androidx.core.widget.g.a(this.f7866i1, this.f7867j);
        }
        if (android.os.Build.VERSION.SDK_INT <= 28) {
            java.lang.reflect.Method method = f7841l1;
            if (method != null) {
                try {
                    method.invoke(this.f7866i1, this.f7862g1);
                } catch (java.lang.Exception e9) {
                    android.util.Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e9);
                }
            }
        } else {
            androidx.appcompat.widget.J.d.a(this.f7866i1, this.f7862g1);
        }
        androidx.core.widget.g.c(this.f7866i1, t(), this.f7859f, this.f7861g, this.f7869l);
        this.f7853c.setSelection(-1);
        if (!this.f7864h1 || this.f7853c.isInTouchMode()) {
            r();
        }
        if (this.f7864h1) {
            return;
        }
        this.f7858e1.post(this.f7854c1);
    }

    @Override // s.InterfaceC3211e
    public android.widget.ListView j() {
        return this.f7853c;
    }

    public void k(android.graphics.drawable.Drawable drawable) {
        this.f7866i1.setBackgroundDrawable(drawable);
    }

    public void l(int i9) {
        this.f7861g = i9;
        this.f7865i = true;
    }

    public int o() {
        if (this.f7865i) {
            return this.f7861g;
        }
        return 0;
    }

    public void p(android.widget.ListAdapter listAdapter) {
        android.database.DataSetObserver dataSetObserver = this.f7845Y;
        if (dataSetObserver == null) {
            this.f7845Y = new androidx.appcompat.widget.J.f();
        } else {
            android.widget.ListAdapter listAdapter2 = this.f7851b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f7851b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f7845Y);
        }
        androidx.appcompat.widget.F f9 = this.f7853c;
        if (f9 != null) {
            f9.setAdapter(this.f7851b);
        }
    }

    public void r() {
        androidx.appcompat.widget.F f9 = this.f7853c;
        if (f9 != null) {
            f9.setListSelectionHidden(true);
            f9.requestLayout();
        }
    }

    androidx.appcompat.widget.F s(android.content.Context context, boolean z9) {
        return new androidx.appcompat.widget.F(context, z9);
    }

    public android.view.View t() {
        return this.f7847Z;
    }

    public java.lang.Object v() {
        if (a()) {
            return this.f7853c.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f7853c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f7853c.getSelectedItemPosition();
        }
        return -1;
    }

    public android.view.View y() {
        if (a()) {
            return this.f7853c.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f7857e;
    }

    public J(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public J(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        this.f7855d = -2;
        this.f7857e = -2;
        this.f7863h = 1002;
        this.f7869l = 0;
        this.f7870v = false;
        this.f7871w = false;
        this.f7872x = com.google.protobuf.Reader.READ_DONE;
        this.f7843X = 0;
        this.f7848Z0 = new androidx.appcompat.widget.J.i();
        this.f7850a1 = new androidx.appcompat.widget.J.h();
        this.f7852b1 = new androidx.appcompat.widget.J.g();
        this.f7854c1 = new androidx.appcompat.widget.J.e();
        this.f7860f1 = new android.graphics.Rect();
        this.f7849a = context;
        this.f7858e1 = new android.os.Handler(context.getMainLooper());
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f29280l1, i9, i10);
        this.f7859f = obtainStyledAttributes.getDimensionPixelOffset(n.j.f29285m1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(n.j.f29290n1, 0);
        this.f7861g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f7865i = true;
        }
        obtainStyledAttributes.recycle();
        androidx.appcompat.widget.C0797o c0797o = new androidx.appcompat.widget.C0797o(context, attributeSet, i9, i10);
        this.f7866i1 = c0797o;
        c0797o.setInputMethodMode(1);
    }
}
