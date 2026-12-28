package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class X {

    /* renamed from: a, reason: collision with root package name */
    private static java.util.WeakHashMap f5204a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.reflect.Field f5205b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f5206c;

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.ThreadLocal f5207d;

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f5208e = {J.c.f1702b, J.c.f1703c, J.c.f1714n, J.c.f1725y, J.c.f1682B, J.c.f1683C, J.c.f1684D, J.c.f1685E, J.c.f1686F, J.c.f1687G, J.c.f1704d, J.c.f1705e, J.c.f1706f, J.c.f1707g, J.c.f1708h, J.c.f1709i, J.c.f1710j, J.c.f1711k, J.c.f1712l, J.c.f1713m, J.c.f1715o, J.c.f1716p, J.c.f1717q, J.c.f1718r, J.c.f1719s, J.c.f1720t, J.c.f1721u, J.c.f1722v, J.c.f1723w, J.c.f1724x, J.c.f1726z, J.c.f1681A};

    /* renamed from: f, reason: collision with root package name */
    private static final W.I f5209f = new W.I() { // from class: W.W
        @Override // W.I
        public final W.C0666d a(W.C0666d c0666d) {
            return W.X.a(c0666d);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final W.X.e f5210g = new W.X.e();

    class a extends W.X.f {
        a(int i9, java.lang.Class cls, int i10) {
            super(i9, cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public java.lang.Boolean c(android.view.View view) {
            return java.lang.Boolean.valueOf(W.X.k.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(android.view.View view, java.lang.Boolean bool) {
            W.X.k.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(java.lang.Boolean bool, java.lang.Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class b extends W.X.f {
        b(int i9, java.lang.Class cls, int i10, int i11) {
            super(i9, cls, i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public java.lang.CharSequence c(android.view.View view) {
            return W.X.k.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(android.view.View view, java.lang.CharSequence charSequence) {
            W.X.k.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
            return !android.text.TextUtils.equals(charSequence, charSequence2);
        }
    }

    class c extends W.X.f {
        c(int i9, java.lang.Class cls, int i10, int i11) {
            super(i9, cls, i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public java.lang.CharSequence c(android.view.View view) {
            return W.X.m.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(android.view.View view, java.lang.CharSequence charSequence) {
            W.X.m.d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
            return !android.text.TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends W.X.f {
        d(int i9, java.lang.Class cls, int i10) {
            super(i9, cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public java.lang.Boolean c(android.view.View view) {
            return java.lang.Boolean.valueOf(W.X.k.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(android.view.View view, java.lang.Boolean bool) {
            W.X.k.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(java.lang.Boolean bool, java.lang.Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        private final int f5212a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Class f5213b;

        /* renamed from: c, reason: collision with root package name */
        private final int f5214c;

        /* renamed from: d, reason: collision with root package name */
        private final int f5215d;

        f(int i9, java.lang.Class cls, int i10) {
            this(i9, cls, 0, i10);
        }

        private boolean b() {
            return android.os.Build.VERSION.SDK_INT >= this.f5214c;
        }

        boolean a(java.lang.Boolean bool, java.lang.Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract java.lang.Object c(android.view.View view);

        abstract void d(android.view.View view, java.lang.Object obj);

        java.lang.Object e(android.view.View view) {
            if (b()) {
                return c(view);
            }
            java.lang.Object tag = view.getTag(this.f5212a);
            if (this.f5213b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(android.view.View view, java.lang.Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                W.X.l(view);
                view.setTag(this.f5212a, obj);
                W.X.X(view, this.f5215d);
            }
        }

        abstract boolean g(java.lang.Object obj, java.lang.Object obj2);

        f(int i9, java.lang.Class cls, int i10, int i11) {
            this.f5212a = i9;
            this.f5213b = cls;
            this.f5215d = i10;
            this.f5214c = i11;
        }
    }

    static class g {
        static android.view.WindowInsets a(android.view.View view, android.view.WindowInsets windowInsets) {
            return W.AbstractC0665c0.f5236b ? W.AbstractC0665c0.b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        static android.view.WindowInsets b(android.view.View view, android.view.WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(android.view.View view) {
            view.requestApplyInsets();
        }
    }

    private static class h {

        class a implements android.view.View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            W.C0706x0 f5216a = null;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.view.View f5217b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ W.G f5218c;

            a(android.view.View view, W.G g9) {
                this.f5217b = view;
                this.f5218c = g9;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public android.view.WindowInsets onApplyWindowInsets(android.view.View view, android.view.WindowInsets windowInsets) {
                W.C0706x0 w9 = W.C0706x0.w(windowInsets, view);
                int i9 = android.os.Build.VERSION.SDK_INT;
                if (i9 < 30) {
                    W.X.h.a(windowInsets, this.f5217b);
                    if (w9.equals(this.f5216a)) {
                        return this.f5218c.a(view, w9).u();
                    }
                }
                this.f5216a = w9;
                W.C0706x0 a9 = this.f5218c.a(view, w9);
                if (i9 >= 30) {
                    return a9.u();
                }
                W.X.l0(view);
                return a9.u();
            }
        }

        static void a(android.view.WindowInsets windowInsets, android.view.View view) {
            android.view.View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (android.view.View.OnApplyWindowInsetsListener) view.getTag(J.c.f1700T);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static W.C0706x0 b(android.view.View view, W.C0706x0 c0706x0, android.graphics.Rect rect) {
            android.view.WindowInsets u9 = c0706x0.u();
            if (u9 != null) {
                return W.C0706x0.w(view.computeSystemWindowInsets(u9, rect), view);
            }
            rect.setEmpty();
            return c0706x0;
        }

        static android.content.res.ColorStateList c(android.view.View view) {
            return view.getBackgroundTintList();
        }

        static android.graphics.PorterDuff.Mode d(android.view.View view) {
            return view.getBackgroundTintMode();
        }

        static float e(android.view.View view) {
            return view.getElevation();
        }

        public static W.C0706x0 f(android.view.View view) {
            return W.C0706x0.a.a(view);
        }

        static java.lang.String g(android.view.View view) {
            return view.getTransitionName();
        }

        static float h(android.view.View view) {
            return view.getZ();
        }

        static boolean i(android.view.View view) {
            return view.isNestedScrollingEnabled();
        }

        static void j(android.view.View view, android.content.res.ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void k(android.view.View view, android.graphics.PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void l(android.view.View view, float f9) {
            view.setElevation(f9);
        }

        static void m(android.view.View view, W.G g9) {
            W.X.h.a aVar = g9 != null ? new W.X.h.a(view, g9) : null;
            if (android.os.Build.VERSION.SDK_INT < 30) {
                view.setTag(J.c.f1693M, aVar);
            }
            if (view.getTag(J.c.f1692L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((android.view.View.OnApplyWindowInsetsListener) view.getTag(J.c.f1700T));
            }
        }

        static void n(android.view.View view, java.lang.String str) {
            view.setTransitionName(str);
        }

        static void o(android.view.View view) {
            view.stopNestedScroll();
        }
    }

    private static class i {
        public static W.C0706x0 a(android.view.View view) {
            android.view.WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            W.C0706x0 v9 = W.C0706x0.v(rootWindowInsets);
            v9.r(v9);
            v9.d(view.getRootView());
            return v9;
        }

        static void b(android.view.View view, int i9, int i10) {
            view.setScrollIndicators(i9, i10);
        }
    }

    static class j {
        static int a(android.view.View view) {
            return view.getImportantForAutofill();
        }

        static void b(android.view.View view, int i9) {
            view.setImportantForAutofill(i9);
        }
    }

    static class k {
        static java.lang.CharSequence a(android.view.View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(android.view.View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(android.view.View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(android.view.View view, boolean z9) {
            view.setAccessibilityHeading(z9);
        }

        static void e(android.view.View view, java.lang.CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(android.view.View view, boolean z9) {
            view.setScreenReaderFocusable(z9);
        }
    }

    private static class l {
        static android.view.View.AccessibilityDelegate a(android.view.View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(android.view.View view, android.content.Context context, int[] iArr, android.util.AttributeSet attributeSet, android.content.res.TypedArray typedArray, int i9, int i10) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i9, i10);
        }
    }

    private static class m {
        static android.view.WindowInsets a(android.view.View view, android.view.WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static java.lang.CharSequence b(android.view.View view) {
            return view.getStateDescription();
        }

        public static W.V0 c(android.view.View view) {
            android.view.WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return W.V0.e(windowInsetsController);
            }
            return null;
        }

        static void d(android.view.View view, java.lang.CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    private static final class n {
        public static java.lang.String[] a(android.view.View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static W.C0666d b(android.view.View view, W.C0666d c0666d) {
            android.view.ContentInfo f9 = c0666d.f();
            android.view.ContentInfo performReceiveContent = view.performReceiveContent(f9);
            if (performReceiveContent == null) {
                return null;
            }
            return performReceiveContent == f9 ? c0666d : W.C0666d.g(performReceiveContent);
        }
    }

    static class o {

        /* renamed from: d, reason: collision with root package name */
        private static final java.util.ArrayList f5219d = new java.util.ArrayList();

        /* renamed from: a, reason: collision with root package name */
        private java.util.WeakHashMap f5220a = null;

        /* renamed from: b, reason: collision with root package name */
        private android.util.SparseArray f5221b = null;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.ref.WeakReference f5222c = null;

        o() {
        }

        static W.X.o a(android.view.View view) {
            W.X.o oVar = (W.X.o) view.getTag(J.c.f1698R);
            if (oVar != null) {
                return oVar;
            }
            W.X.o oVar2 = new W.X.o();
            view.setTag(J.c.f1698R, oVar2);
            return oVar2;
        }

        private android.view.View c(android.view.View view, android.view.KeyEvent keyEvent) {
            java.util.WeakHashMap weakHashMap = this.f5220a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof android.view.ViewGroup) {
                    android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        android.view.View c9 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c9 != null) {
                            return c9;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private android.util.SparseArray d() {
            if (this.f5221b == null) {
                this.f5221b = new android.util.SparseArray();
            }
            return this.f5221b;
        }

        private boolean e(android.view.View view, android.view.KeyEvent keyEvent) {
            int size;
            java.util.ArrayList arrayList = (java.util.ArrayList) view.getTag(J.c.f1699S);
            if (arrayList == null || arrayList.size() - 1 < 0) {
                return false;
            }
            android.support.v4.media.session.b.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            java.util.WeakHashMap weakHashMap = this.f5220a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            java.util.ArrayList arrayList = f5219d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f5220a == null) {
                        this.f5220a = new java.util.WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        java.util.ArrayList arrayList2 = f5219d;
                        android.view.View view = (android.view.View) ((java.lang.ref.WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f5220a.put(view, java.lang.Boolean.TRUE);
                            for (android.view.ViewParent parent = view.getParent(); parent instanceof android.view.View; parent = parent.getParent()) {
                                this.f5220a.put((android.view.View) parent, java.lang.Boolean.TRUE);
                            }
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(android.view.View view, android.view.KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            android.view.View c9 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c9 != null && !android.view.KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new java.lang.ref.WeakReference(c9));
                }
            }
            return c9 != null;
        }

        boolean f(android.view.KeyEvent keyEvent) {
            java.lang.ref.WeakReference weakReference;
            int indexOfKey;
            java.lang.ref.WeakReference weakReference2 = this.f5222c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f5222c = new java.lang.ref.WeakReference(keyEvent);
            android.util.SparseArray d9 = d();
            if (keyEvent.getAction() != 1 || (indexOfKey = d9.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (java.lang.ref.WeakReference) d9.valueAt(indexOfKey);
                d9.removeAt(indexOfKey);
            }
            if (weakReference == null) {
                weakReference = (java.lang.ref.WeakReference) d9.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            android.view.View view = (android.view.View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static int A(android.view.View view) {
        return view.getImportantForAccessibility();
    }

    public static void A0(android.view.View view, int i9) {
        view.setLabelFor(i9);
    }

    public static int B(android.view.View view) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            return W.X.j.a(view);
        }
        return 0;
    }

    public static void B0(android.view.View view, W.G g9) {
        W.X.h.m(view, g9);
    }

    public static int C(android.view.View view) {
        return view.getLayoutDirection();
    }

    public static void C0(android.view.View view, int i9, int i10, int i11, int i12) {
        view.setPaddingRelative(i9, i10, i11, i12);
    }

    public static int D(android.view.View view) {
        return view.getMinimumHeight();
    }

    public static void D0(android.view.View view, boolean z9) {
        n0().f(view, java.lang.Boolean.valueOf(z9));
    }

    public static int E(android.view.View view) {
        return view.getMinimumWidth();
    }

    public static void E0(android.view.View view, int i9, int i10) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            W.X.i.b(view, i9, i10);
        }
    }

    public static java.lang.String[] F(android.view.View view) {
        return android.os.Build.VERSION.SDK_INT >= 31 ? W.X.n.a(view) : (java.lang.String[]) view.getTag(J.c.f1695O);
    }

    public static void F0(android.view.View view, java.lang.CharSequence charSequence) {
        I0().f(view, charSequence);
    }

    public static int G(android.view.View view) {
        return view.getPaddingEnd();
    }

    public static void G0(android.view.View view, java.lang.String str) {
        W.X.h.n(view, str);
    }

    public static int H(android.view.View view) {
        return view.getPaddingStart();
    }

    public static void H0(android.view.View view, W.C0681k0.b bVar) {
        W.C0681k0.d(view, bVar);
    }

    public static W.C0706x0 I(android.view.View view) {
        return android.os.Build.VERSION.SDK_INT >= 23 ? W.X.i.a(view) : W.X.h.f(view);
    }

    private static W.X.f I0() {
        return new W.X.c(J.c.f1697Q, java.lang.CharSequence.class, 64, 30);
    }

    public static java.lang.CharSequence J(android.view.View view) {
        return (java.lang.CharSequence) I0().e(view);
    }

    public static void J0(android.view.View view) {
        W.X.h.o(view);
    }

    public static java.lang.String K(android.view.View view) {
        return W.X.h.g(view);
    }

    private static void K0(android.view.View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static W.V0 L(android.view.View view) {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            return W.X.m.c(view);
        }
        for (android.content.Context context = view.getContext(); context instanceof android.content.ContextWrapper; context = ((android.content.ContextWrapper) context).getBaseContext()) {
            if (context instanceof android.app.Activity) {
                android.view.Window window = ((android.app.Activity) context).getWindow();
                if (window != null) {
                    return W.AbstractC0679j0.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static int M(android.view.View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float N(android.view.View view) {
        return W.X.h.h(view);
    }

    public static boolean O(android.view.View view) {
        return o(view) != null;
    }

    public static boolean P(android.view.View view) {
        return view.hasOnClickListeners();
    }

    public static boolean Q(android.view.View view) {
        return view.hasTransientState();
    }

    public static boolean R(android.view.View view) {
        java.lang.Boolean bool = (java.lang.Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean S(android.view.View view) {
        return view.isAttachedToWindow();
    }

    public static boolean T(android.view.View view) {
        return view.isLaidOut();
    }

    public static boolean U(android.view.View view) {
        return W.X.h.i(view);
    }

    public static boolean V(android.view.View view) {
        return view.isPaddingRelative();
    }

    public static boolean W(android.view.View view) {
        java.lang.Boolean bool = (java.lang.Boolean) n0().e(view);
        return bool != null && bool.booleanValue();
    }

    static void X(android.view.View view, int i9) {
        android.view.accessibility.AccessibilityManager accessibilityManager = (android.view.accessibility.AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z9 = q(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z9) {
                android.view.accessibility.AccessibilityEvent obtain = android.view.accessibility.AccessibilityEvent.obtain();
                obtain.setEventType(z9 ? 32 : 2048);
                obtain.setContentChangeTypes(i9);
                if (z9) {
                    obtain.getText().add(q(view));
                    y0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i9 == 32) {
                android.view.accessibility.AccessibilityEvent obtain2 = android.view.accessibility.AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i9);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(q(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i9);
                } catch (java.lang.AbstractMethodError e9) {
                    android.util.Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e9);
                }
            }
        }
    }

    public static void Y(android.view.View view, int i9) {
        boolean z9;
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i9);
            return;
        }
        android.graphics.Rect x9 = x();
        java.lang.Object parent = view.getParent();
        if (parent instanceof android.view.View) {
            android.view.View view2 = (android.view.View) parent;
            x9.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z9 = !x9.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z9 = false;
        }
        f(view, i9);
        if (z9 && x9.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((android.view.View) parent).invalidate(x9);
        }
    }

    public static void Z(android.view.View view, int i9) {
        boolean z9;
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i9);
            return;
        }
        android.graphics.Rect x9 = x();
        java.lang.Object parent = view.getParent();
        if (parent instanceof android.view.View) {
            android.view.View view2 = (android.view.View) parent;
            x9.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z9 = !x9.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z9 = false;
        }
        g(view, i9);
        if (z9 && x9.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((android.view.View) parent).invalidate(x9);
        }
    }

    public static /* synthetic */ W.C0666d a(W.C0666d c0666d) {
        return c0666d;
    }

    public static W.C0706x0 a0(android.view.View view, W.C0706x0 c0706x0) {
        android.view.WindowInsets u9 = c0706x0.u();
        if (u9 != null) {
            android.view.WindowInsets b9 = W.X.g.b(view, u9);
            if (!b9.equals(u9)) {
                return W.C0706x0.w(b9, view);
            }
        }
        return c0706x0;
    }

    private static W.X.f b() {
        return new W.X.d(J.c.f1690J, java.lang.Boolean.class, 28);
    }

    public static void b0(android.view.View view, X.I i9) {
        view.onInitializeAccessibilityNodeInfo(i9.J0());
    }

    public static int c(android.view.View view, java.lang.CharSequence charSequence, X.L l9) {
        int s9 = s(view, charSequence);
        if (s9 != -1) {
            d(view, new X.I.a(s9, charSequence, l9));
        }
        return s9;
    }

    private static W.X.f c0() {
        return new W.X.b(J.c.f1691K, java.lang.CharSequence.class, 8, 28);
    }

    private static void d(android.view.View view, X.I.a aVar) {
        l(view);
        j0(aVar.b(), view);
        r(view).add(aVar);
        X(view, 0);
    }

    public static boolean d0(android.view.View view, int i9, android.os.Bundle bundle) {
        return view.performAccessibilityAction(i9, bundle);
    }

    public static W.C0671f0 e(android.view.View view) {
        if (f5204a == null) {
            f5204a = new java.util.WeakHashMap();
        }
        W.C0671f0 c0671f0 = (W.C0671f0) f5204a.get(view);
        if (c0671f0 != null) {
            return c0671f0;
        }
        W.C0671f0 c0671f02 = new W.C0671f0(view);
        f5204a.put(view, c0671f02);
        return c0671f02;
    }

    public static W.C0666d e0(android.view.View view, W.C0666d c0666d) {
        if (android.util.Log.isLoggable("ViewCompat", 3)) {
            android.util.Log.d("ViewCompat", "performReceiveContent: " + c0666d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            return W.X.n.b(view, c0666d);
        }
        W.H h9 = (W.H) view.getTag(J.c.f1694N);
        if (h9 == null) {
            return y(view).a(c0666d);
        }
        W.C0666d a9 = h9.a(view, c0666d);
        if (a9 == null) {
            return null;
        }
        return y(view).a(a9);
    }

    private static void f(android.view.View view, int i9) {
        view.offsetLeftAndRight(i9);
        if (view.getVisibility() == 0) {
            K0(view);
            java.lang.Object parent = view.getParent();
            if (parent instanceof android.view.View) {
                K0((android.view.View) parent);
            }
        }
    }

    public static void f0(android.view.View view) {
        view.postInvalidateOnAnimation();
    }

    private static void g(android.view.View view, int i9) {
        view.offsetTopAndBottom(i9);
        if (view.getVisibility() == 0) {
            K0(view);
            java.lang.Object parent = view.getParent();
            if (parent instanceof android.view.View) {
                K0((android.view.View) parent);
            }
        }
    }

    public static void g0(android.view.View view, java.lang.Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static W.C0706x0 h(android.view.View view, W.C0706x0 c0706x0, android.graphics.Rect rect) {
        return W.X.h.b(view, c0706x0, rect);
    }

    public static void h0(android.view.View view, java.lang.Runnable runnable, long j9) {
        view.postOnAnimationDelayed(runnable, j9);
    }

    public static W.C0706x0 i(android.view.View view, W.C0706x0 c0706x0) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        android.view.WindowInsets u9 = c0706x0.u();
        if (u9 != null) {
            android.view.WindowInsets a9 = i9 >= 30 ? W.X.m.a(view, u9) : W.X.g.a(view, u9);
            if (!a9.equals(u9)) {
                return W.C0706x0.w(a9, view);
            }
        }
        return c0706x0;
    }

    public static void i0(android.view.View view, int i9) {
        j0(i9, view);
        X(view, 0);
    }

    static boolean j(android.view.View view, android.view.KeyEvent keyEvent) {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return W.X.o.a(view).b(view, keyEvent);
    }

    private static void j0(int i9, android.view.View view) {
        java.util.List r9 = r(view);
        for (int i10 = 0; i10 < r9.size(); i10++) {
            if (((X.I.a) r9.get(i10)).b() == i9) {
                r9.remove(i10);
                return;
            }
        }
    }

    static boolean k(android.view.View view, android.view.KeyEvent keyEvent) {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return W.X.o.a(view).f(keyEvent);
    }

    public static void k0(android.view.View view, X.I.a aVar, java.lang.CharSequence charSequence, X.L l9) {
        if (l9 == null && charSequence == null) {
            i0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, l9));
        }
    }

    static void l(android.view.View view) {
        W.C0660a n9 = n(view);
        if (n9 == null) {
            n9 = new W.C0660a();
        }
        o0(view, n9);
    }

    public static void l0(android.view.View view) {
        W.X.g.c(view);
    }

    public static int m() {
        return android.view.View.generateViewId();
    }

    public static void m0(android.view.View view, android.content.Context context, int[] iArr, android.util.AttributeSet attributeSet, android.content.res.TypedArray typedArray, int i9, int i10) {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            W.X.l.b(view, context, iArr, attributeSet, typedArray, i9, i10);
        }
    }

    public static W.C0660a n(android.view.View view) {
        android.view.View.AccessibilityDelegate o9 = o(view);
        if (o9 == null) {
            return null;
        }
        return o9 instanceof W.C0660a.C0113a ? ((W.C0660a.C0113a) o9).f5228a : new W.C0660a(o9);
    }

    private static W.X.f n0() {
        return new W.X.a(J.c.f1696P, java.lang.Boolean.class, 28);
    }

    private static android.view.View.AccessibilityDelegate o(android.view.View view) {
        return android.os.Build.VERSION.SDK_INT >= 29 ? W.X.l.a(view) : p(view);
    }

    public static void o0(android.view.View view, W.C0660a c0660a) {
        if (c0660a == null && (o(view) instanceof W.C0660a.C0113a)) {
            c0660a = new W.C0660a();
        }
        y0(view);
        view.setAccessibilityDelegate(c0660a == null ? null : c0660a.d());
    }

    private static android.view.View.AccessibilityDelegate p(android.view.View view) {
        if (f5206c) {
            return null;
        }
        if (f5205b == null) {
            try {
                java.lang.reflect.Field declaredField = android.view.View.class.getDeclaredField("mAccessibilityDelegate");
                f5205b = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.Throwable unused) {
                f5206c = true;
                return null;
            }
        }
        try {
            java.lang.Object obj = f5205b.get(view);
            if (obj instanceof android.view.View.AccessibilityDelegate) {
                return (android.view.View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (java.lang.Throwable unused2) {
            f5206c = true;
            return null;
        }
    }

    public static void p0(android.view.View view, boolean z9) {
        b().f(view, java.lang.Boolean.valueOf(z9));
    }

    public static java.lang.CharSequence q(android.view.View view) {
        return (java.lang.CharSequence) c0().e(view);
    }

    public static void q0(android.view.View view, int i9) {
        view.setAccessibilityLiveRegion(i9);
    }

    private static java.util.List r(android.view.View view) {
        java.util.ArrayList arrayList = (java.util.ArrayList) view.getTag(J.c.f1688H);
        if (arrayList != null) {
            return arrayList;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        view.setTag(J.c.f1688H, arrayList2);
        return arrayList2;
    }

    public static void r0(android.view.View view, java.lang.CharSequence charSequence) {
        c0().f(view, charSequence);
        if (charSequence != null) {
            f5210g.a(view);
        } else {
            f5210g.d(view);
        }
    }

    private static int s(android.view.View view, java.lang.CharSequence charSequence) {
        java.util.List r9 = r(view);
        for (int i9 = 0; i9 < r9.size(); i9++) {
            if (android.text.TextUtils.equals(charSequence, ((X.I.a) r9.get(i9)).c())) {
                return ((X.I.a) r9.get(i9)).b();
            }
        }
        int i10 = 0;
        int i11 = -1;
        while (true) {
            int[] iArr = f5208e;
            if (i10 >= iArr.length || i11 != -1) {
                break;
            }
            int i12 = iArr[i10];
            boolean z9 = true;
            for (int i13 = 0; i13 < r9.size(); i13++) {
                z9 &= ((X.I.a) r9.get(i13)).b() != i12;
            }
            if (z9) {
                i11 = i12;
            }
            i10++;
        }
        return i11;
    }

    public static void s0(android.view.View view, android.graphics.drawable.Drawable drawable) {
        view.setBackground(drawable);
    }

    public static android.content.res.ColorStateList t(android.view.View view) {
        return W.X.h.c(view);
    }

    public static void t0(android.view.View view, android.content.res.ColorStateList colorStateList) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        W.X.h.j(view, colorStateList);
        if (i9 == 21) {
            android.graphics.drawable.Drawable background = view.getBackground();
            boolean z9 = (W.X.h.c(view) == null && W.X.h.d(view) == null) ? false : true;
            if (background == null || !z9) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    public static android.graphics.PorterDuff.Mode u(android.view.View view) {
        return W.X.h.d(view);
    }

    public static void u0(android.view.View view, android.graphics.PorterDuff.Mode mode) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        W.X.h.k(view, mode);
        if (i9 == 21) {
            android.graphics.drawable.Drawable background = view.getBackground();
            boolean z9 = (W.X.h.c(view) == null && W.X.h.d(view) == null) ? false : true;
            if (background == null || !z9) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    public static android.view.Display v(android.view.View view) {
        return view.getDisplay();
    }

    public static void v0(android.view.View view, android.graphics.Rect rect) {
        view.setClipBounds(rect);
    }

    public static float w(android.view.View view) {
        return W.X.h.e(view);
    }

    public static void w0(android.view.View view, float f9) {
        W.X.h.l(view, f9);
    }

    private static android.graphics.Rect x() {
        if (f5207d == null) {
            f5207d = new java.lang.ThreadLocal();
        }
        android.graphics.Rect rect = (android.graphics.Rect) f5207d.get();
        if (rect == null) {
            rect = new android.graphics.Rect();
            f5207d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void x0(android.view.View view, int i9) {
        view.setImportantForAccessibility(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static W.I y(android.view.View view) {
        return view instanceof W.I ? (W.I) view : f5209f;
    }

    private static void y0(android.view.View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static boolean z(android.view.View view) {
        return view.getFitsSystemWindows();
    }

    public static void z0(android.view.View view, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            W.X.j.b(view, i9);
        }
    }

    static class e implements android.view.View.OnAttachStateChangeListener, android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.WeakHashMap f5211a = new java.util.WeakHashMap();

        e() {
        }

        private void b(java.util.Map.Entry entry) {
            android.view.View view = (android.view.View) entry.getKey();
            boolean booleanValue = ((java.lang.Boolean) entry.getValue()).booleanValue();
            boolean z9 = view.isShown() && view.getWindowVisibility() == 0;
            if (booleanValue != z9) {
                W.X.X(view, z9 ? 16 : 32);
                entry.setValue(java.lang.Boolean.valueOf(z9));
            }
        }

        private void c(android.view.View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(android.view.View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(android.view.View view) {
            this.f5211a.put(view, java.lang.Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(android.view.View view) {
            this.f5211a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (android.os.Build.VERSION.SDK_INT < 28) {
                java.util.Iterator it = this.f5211a.entrySet().iterator();
                while (it.hasNext()) {
                    b((java.util.Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(android.view.View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(android.view.View view) {
        }
    }
}
