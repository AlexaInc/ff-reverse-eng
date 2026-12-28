package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class F extends android.widget.ListView {

    /* renamed from: a, reason: collision with root package name */
    private final android.graphics.Rect f7791a;

    /* renamed from: b, reason: collision with root package name */
    private int f7792b;

    /* renamed from: c, reason: collision with root package name */
    private int f7793c;

    /* renamed from: d, reason: collision with root package name */
    private int f7794d;

    /* renamed from: e, reason: collision with root package name */
    private int f7795e;

    /* renamed from: f, reason: collision with root package name */
    private int f7796f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.appcompat.widget.F.d f7797g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7798h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7799i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7800j;

    /* renamed from: k, reason: collision with root package name */
    private W.C0671f0 f7801k;

    /* renamed from: l, reason: collision with root package name */
    private androidx.core.widget.f f7802l;

    /* renamed from: v, reason: collision with root package name */
    androidx.appcompat.widget.F.f f7803v;

    static class a {
        static void a(android.view.View view, float f9, float f10) {
            view.drawableHotspotChanged(f9, f10);
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private static java.lang.reflect.Method f7804a;

        /* renamed from: b, reason: collision with root package name */
        private static java.lang.reflect.Method f7805b;

        /* renamed from: c, reason: collision with root package name */
        private static java.lang.reflect.Method f7806c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f7807d;

        static {
            try {
                java.lang.Class cls = java.lang.Integer.TYPE;
                java.lang.Class cls2 = java.lang.Float.TYPE;
                java.lang.reflect.Method declaredMethod = android.widget.AbsListView.class.getDeclaredMethod("positionSelector", cls, android.view.View.class, java.lang.Boolean.TYPE, cls2, cls2);
                f7804a = declaredMethod;
                declaredMethod.setAccessible(true);
                java.lang.reflect.Method declaredMethod2 = android.widget.AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f7805b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                java.lang.reflect.Method declaredMethod3 = android.widget.AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f7806c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f7807d = true;
            } catch (java.lang.NoSuchMethodException e9) {
                e9.printStackTrace();
            }
        }

        static boolean a() {
            return f7807d;
        }

        static void b(androidx.appcompat.widget.F f9, int i9, android.view.View view) {
            try {
                f7804a.invoke(f9, java.lang.Integer.valueOf(i9), view, java.lang.Boolean.FALSE, -1, -1);
                f7805b.invoke(f9, java.lang.Integer.valueOf(i9));
                f7806c.invoke(f9, java.lang.Integer.valueOf(i9));
            } catch (java.lang.IllegalAccessException e9) {
                e9.printStackTrace();
            } catch (java.lang.reflect.InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    static class c {
        static boolean a(android.widget.AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(android.widget.AbsListView absListView, boolean z9) {
            absListView.setSelectedChildViewEnabled(z9);
        }
    }

    private static class d extends p.c {

        /* renamed from: b, reason: collision with root package name */
        private boolean f7808b;

        d(android.graphics.drawable.Drawable drawable) {
            super(drawable);
            this.f7808b = true;
        }

        void b(boolean z9) {
            this.f7808b = z9;
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public void draw(android.graphics.Canvas canvas) {
            if (this.f7808b) {
                super.draw(canvas);
            }
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public void setHotspot(float f9, float f10) {
            if (this.f7808b) {
                super.setHotspot(f9, f10);
            }
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i9, int i10, int i11, int i12) {
            if (this.f7808b) {
                super.setHotspotBounds(i9, i10, i11, i12);
            }
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f7808b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z9, boolean z10) {
            if (this.f7808b) {
                return super.setVisible(z9, z10);
            }
            return false;
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        private static final java.lang.reflect.Field f7809a;

        static {
            java.lang.reflect.Field field = null;
            try {
                field = android.widget.AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                field.setAccessible(true);
            } catch (java.lang.NoSuchFieldException e9) {
                e9.printStackTrace();
            }
            f7809a = field;
        }

        static boolean a(android.widget.AbsListView absListView) {
            java.lang.reflect.Field field = f7809a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (java.lang.IllegalAccessException e9) {
                e9.printStackTrace();
                return false;
            }
        }

        static void b(android.widget.AbsListView absListView, boolean z9) {
            java.lang.reflect.Field field = f7809a;
            if (field != null) {
                try {
                    field.set(absListView, java.lang.Boolean.valueOf(z9));
                } catch (java.lang.IllegalAccessException e9) {
                    e9.printStackTrace();
                }
            }
        }
    }

    private class f implements java.lang.Runnable {
        f() {
        }

        public void a() {
            androidx.appcompat.widget.F f9 = androidx.appcompat.widget.F.this;
            f9.f7803v = null;
            f9.removeCallbacks(this);
        }

        public void b() {
            androidx.appcompat.widget.F.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.widget.F f9 = androidx.appcompat.widget.F.this;
            f9.f7803v = null;
            f9.drawableStateChanged();
        }
    }

    F(android.content.Context context, boolean z9) {
        super(context, null, n.AbstractC2960a.f28949x);
        this.f7791a = new android.graphics.Rect();
        this.f7792b = 0;
        this.f7793c = 0;
        this.f7794d = 0;
        this.f7795e = 0;
        this.f7799i = z9;
        setCacheColorHint(0);
    }

    private void a() {
        this.f7800j = false;
        setPressed(false);
        drawableStateChanged();
        android.view.View childAt = getChildAt(this.f7796f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        W.C0671f0 c0671f0 = this.f7801k;
        if (c0671f0 != null) {
            c0671f0.c();
            this.f7801k = null;
        }
    }

    private void b(android.view.View view, int i9) {
        performItemClick(view, i9, getItemIdAtPosition(i9));
    }

    private void c(android.graphics.Canvas canvas) {
        android.graphics.drawable.Drawable selector;
        if (this.f7791a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f7791a);
        selector.draw(canvas);
    }

    private void f(int i9, android.view.View view) {
        android.graphics.Rect rect = this.f7791a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f7792b;
        rect.top -= this.f7793c;
        rect.right += this.f7794d;
        rect.bottom += this.f7795e;
        boolean k9 = k();
        if (view.isEnabled() != k9) {
            l(!k9);
            if (i9 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i9, android.view.View view) {
        android.graphics.drawable.Drawable selector = getSelector();
        boolean z9 = (selector == null || i9 == -1) ? false : true;
        if (z9) {
            selector.setVisible(false, false);
        }
        f(i9, view);
        if (z9) {
            android.graphics.Rect rect = this.f7791a;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            N.a.k(selector, exactCenterX, exactCenterY);
        }
    }

    private void h(int i9, android.view.View view, float f9, float f10) {
        g(i9, view);
        android.graphics.drawable.Drawable selector = getSelector();
        if (selector == null || i9 == -1) {
            return;
        }
        N.a.k(selector, f9, f10);
    }

    private void i(android.view.View view, int i9, float f9, float f10) {
        android.view.View childAt;
        this.f7800j = true;
        androidx.appcompat.widget.F.a.a(this, f9, f10);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i10 = this.f7796f;
        if (i10 != -1 && (childAt = getChildAt(i10 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f7796f = i9;
        androidx.appcompat.widget.F.a.a(view, f9 - view.getLeft(), f10 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i9, view, f9, f10);
        j(false);
        refreshDrawableState();
    }

    private void j(boolean z9) {
        androidx.appcompat.widget.F.d dVar = this.f7797g;
        if (dVar != null) {
            dVar.b(z9);
        }
    }

    private boolean k() {
        return android.os.Build.VERSION.SDK_INT >= 33 ? androidx.appcompat.widget.F.c.a(this) : androidx.appcompat.widget.F.e.a(this);
    }

    private void l(boolean z9) {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            androidx.appcompat.widget.F.c.b(this, z9);
        } else {
            androidx.appcompat.widget.F.e.b(this, z9);
        }
    }

    private boolean m() {
        return this.f7800j;
    }

    private void n() {
        android.graphics.drawable.Drawable selector = getSelector();
        if (selector != null && m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public int d(int i9, int i10, int i11, int i12, int i13) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        android.graphics.drawable.Drawable divider = getDivider();
        android.widget.ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i14 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        android.view.View view = null;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i9, i18 > 0 ? android.view.View.MeasureSpec.makeMeasureSpec(i18, 1073741824) : android.view.View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                i14 += dividerHeight;
            }
            i14 += view.getMeasuredHeight();
            if (i14 >= i12) {
                return (i13 < 0 || i15 <= i13 || i17 <= 0 || i14 == i12) ? i12 : i17;
            }
            if (i13 >= 0 && i15 >= i13) {
                i17 = i14;
            }
            i15++;
        }
        return i14;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f7803v != null) {
            return;
        }
        super.drawableStateChanged();
        j(true);
        n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
    
        if (r0 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r9 = 0
            r3 = 1
            goto L46
        L11:
            r9 = 0
            r3 = 0
            goto L46
        L14:
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = 1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.i(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.b(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.a()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.f r9 = r7.f7802l
            if (r9 != 0) goto L5a
            androidx.core.widget.f r9 = new androidx.core.widget.f
            r9.<init>(r7)
            r7.f7802l = r9
        L5a:
            androidx.core.widget.f r9 = r7.f7802l
            r9.m(r1)
            androidx.core.widget.f r9 = r7.f7802l
            r9.onTouch(r7, r8)
            return r3
        L65:
            androidx.core.widget.f r8 = r7.f7802l
            if (r8 == 0) goto L6c
            r8.m(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.F.e(android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f7799i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f7799i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f7799i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f7799i && this.f7798h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f7803v = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(android.view.MotionEvent motionEvent) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f7803v == null) {
            androidx.appcompat.widget.F.f fVar = new androidx.appcompat.widget.F.f();
            this.f7803v = fVar;
            fVar.b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return onHoverEvent;
        }
        int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
            android.view.View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i9 < 30 || !androidx.appcompat.widget.F.b.a()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                } else {
                    androidx.appcompat.widget.F.b.b(this, pointToPosition, childAt);
                }
            }
            n();
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f7796f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        androidx.appcompat.widget.F.f fVar = this.f7803v;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z9) {
        this.f7798h = z9;
    }

    @Override // android.widget.AbsListView
    public void setSelector(android.graphics.drawable.Drawable drawable) {
        androidx.appcompat.widget.F.d dVar = drawable != null ? new androidx.appcompat.widget.F.d(drawable) : null;
        this.f7797g = dVar;
        super.setSelector(dVar);
        android.graphics.Rect rect = new android.graphics.Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f7792b = rect.left;
        this.f7793c = rect.top;
        this.f7794d = rect.right;
        this.f7795e = rect.bottom;
    }
}
