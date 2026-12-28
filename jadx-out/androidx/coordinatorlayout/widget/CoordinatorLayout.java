package androidx.coordinatorlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class CoordinatorLayout extends android.view.ViewGroup implements W.D, W.E {

    /* renamed from: a1, reason: collision with root package name */
    static final java.lang.String f8999a1;

    /* renamed from: b1, reason: collision with root package name */
    static final java.lang.Class[] f9000b1;

    /* renamed from: c1, reason: collision with root package name */
    static final java.lang.ThreadLocal f9001c1;

    /* renamed from: d1, reason: collision with root package name */
    static final java.util.Comparator f9002d1;

    /* renamed from: e1, reason: collision with root package name */
    private static final V.d f9003e1;

    /* renamed from: W0, reason: collision with root package name */
    private android.graphics.drawable.Drawable f9004W0;

    /* renamed from: X0, reason: collision with root package name */
    android.view.ViewGroup.OnHierarchyChangeListener f9005X0;

    /* renamed from: Y0, reason: collision with root package name */
    private W.G f9006Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final W.F f9007Z0;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f9008a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.b f9009b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f9010c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f9011d;

    /* renamed from: e, reason: collision with root package name */
    private android.graphics.Paint f9012e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f9013f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f9014g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9015h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9016i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f9017j;

    /* renamed from: k, reason: collision with root package name */
    private android.view.View f9018k;

    /* renamed from: l, reason: collision with root package name */
    private android.view.View f9019l;

    /* renamed from: v, reason: collision with root package name */
    private androidx.coordinatorlayout.widget.CoordinatorLayout.g f9020v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f9021w;

    /* renamed from: x, reason: collision with root package name */
    private W.C0706x0 f9022x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f9023y;

    class a implements W.G {
        a() {
        }

        @Override // W.G
        public W.C0706x0 a(android.view.View view, W.C0706x0 c0706x0) {
            return androidx.coordinatorlayout.widget.CoordinatorLayout.this.W(c0706x0);
        }
    }

    public interface b {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c getBehavior();
    }

    public static abstract class c {
        public c() {
        }

        public boolean A(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int i9, int i10) {
            if (i10 == 0) {
                return z(coordinatorLayout, view, view2, view3, i9);
            }
            return false;
        }

        public void B(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        }

        public void C(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int i9) {
            if (i9 == 0) {
                B(coordinatorLayout, view, view2);
            }
        }

        public boolean D(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
            return false;
        }

        public boolean a(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
            return d(coordinatorLayout, view) > 0.0f;
        }

        public boolean b(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.graphics.Rect rect) {
            return false;
        }

        public int c(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
            return -16777216;
        }

        public float d(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
            return 0.0f;
        }

        public boolean e(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
            return false;
        }

        public void g(androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar) {
        }

        public boolean h(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
            return false;
        }

        public void i(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        }

        public void j() {
        }

        public boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
            return false;
        }

        public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9) {
            return false;
        }

        public boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9, int i10, int i11, int i12) {
            return false;
        }

        public boolean n(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, float f9, float f10, boolean z9) {
            return false;
        }

        public boolean o(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, float f9, float f10) {
            return false;
        }

        public void p(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int i9, int i10, int[] iArr) {
        }

        public void q(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int i9, int i10, int[] iArr, int i11) {
            if (i11 == 0) {
                p(coordinatorLayout, view, view2, i9, i10, iArr);
            }
        }

        public void r(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int i9, int i10, int i11, int i12) {
        }

        public void s(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int i9, int i10, int i11, int i12, int i13) {
            if (i13 == 0) {
                r(coordinatorLayout, view, view2, i9, i10, i11, i12);
            }
        }

        public void t(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
            iArr[0] = iArr[0] + i11;
            iArr[1] = iArr[1] + i12;
            s(coordinatorLayout, view, view2, i9, i10, i11, i12, i13);
        }

        public void u(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int i9) {
        }

        public void v(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int i9, int i10) {
            if (i10 == 0) {
                u(coordinatorLayout, view, view2, view3, i9);
            }
        }

        public boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.graphics.Rect rect, boolean z9) {
            return false;
        }

        public void x(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.os.Parcelable parcelable) {
        }

        public android.os.Parcelable y(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
            return android.view.View.BaseSavedState.EMPTY_STATE;
        }

        public boolean z(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int i9) {
            return false;
        }

        public c(android.content.Context context, android.util.AttributeSet attributeSet) {
        }

        public W.C0706x0 f(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, W.C0706x0 c0706x0) {
            return c0706x0;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    public @interface d {
        java.lang.Class value();
    }

    private class e implements android.view.ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(android.view.View view, android.view.View view2) {
            android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = androidx.coordinatorlayout.widget.CoordinatorLayout.this.f9005X0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(android.view.View view, android.view.View view2) {
            androidx.coordinatorlayout.widget.CoordinatorLayout.this.H(2);
            android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = androidx.coordinatorlayout.widget.CoordinatorLayout.this.f9005X0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    class g implements android.view.ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            androidx.coordinatorlayout.widget.CoordinatorLayout.this.H(0);
            return true;
        }
    }

    static class h implements java.util.Comparator {
        h() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(android.view.View view, android.view.View view2) {
            float N9 = W.X.N(view);
            float N10 = W.X.N(view2);
            if (N9 > N10) {
                return -1;
            }
            return N9 < N10 ? 1 : 0;
        }
    }

    static {
        java.lang.Package r02 = androidx.coordinatorlayout.widget.CoordinatorLayout.class.getPackage();
        f8999a1 = r02 != null ? r02.getName() : null;
        f9002d1 = new androidx.coordinatorlayout.widget.CoordinatorLayout.h();
        f9000b1 = new java.lang.Class[]{android.content.Context.class, android.util.AttributeSet.class};
        f9001c1 = new java.lang.ThreadLocal();
        f9003e1 = new V.f(12);
    }

    public CoordinatorLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, I.a.f1549a);
    }

    private boolean A(android.view.View view) {
        return this.f9009b.j(view);
    }

    private void C(android.view.View view, int i9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        android.graphics.Rect a9 = a();
        a9.set(getPaddingLeft() + ((android.view.ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((android.view.ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((android.view.ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((android.view.ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f9022x != null && W.X.z(this) && !W.X.z(view)) {
            a9.left += this.f9022x.i();
            a9.top += this.f9022x.k();
            a9.right -= this.f9022x.j();
            a9.bottom -= this.f9022x.h();
        }
        android.graphics.Rect a10 = a();
        W.AbstractC0695s.a(S(fVar.f9029c), view.getMeasuredWidth(), view.getMeasuredHeight(), a9, a10, i9);
        view.layout(a10.left, a10.top, a10.right, a10.bottom);
        O(a9);
        O(a10);
    }

    private void D(android.view.View view, android.view.View view2, int i9) {
        android.graphics.Rect a9 = a();
        android.graphics.Rect a10 = a();
        try {
            t(view2, a9);
            u(view, i9, a9, a10);
            view.layout(a10.left, a10.top, a10.right, a10.bottom);
        } finally {
            O(a9);
            O(a10);
        }
    }

    private void E(android.view.View view, int i9, int i10) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        int b9 = W.AbstractC0695s.b(T(fVar.f9029c), i10);
        int i11 = b9 & 7;
        int i12 = b9 & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i10 == 1) {
            i9 = width - i9;
        }
        int w9 = w(i9) - measuredWidth;
        if (i11 == 1) {
            w9 += measuredWidth / 2;
        } else if (i11 == 5) {
            w9 += measuredWidth;
        }
        int i13 = i12 != 16 ? i12 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int max = java.lang.Math.max(getPaddingLeft() + ((android.view.ViewGroup.MarginLayoutParams) fVar).leftMargin, java.lang.Math.min(w9, ((width - getPaddingRight()) - measuredWidth) - ((android.view.ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = java.lang.Math.max(getPaddingTop() + ((android.view.ViewGroup.MarginLayoutParams) fVar).topMargin, java.lang.Math.min(i13, ((height - getPaddingBottom()) - measuredHeight) - ((android.view.ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    private void F(android.view.View view, android.graphics.Rect rect, int i9) {
        boolean z9;
        boolean z10;
        int width;
        int i10;
        int i11;
        int i12;
        int height;
        int i13;
        int i14;
        int i15;
        if (W.X.T(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
            androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = fVar.e();
            android.graphics.Rect a9 = a();
            android.graphics.Rect a10 = a();
            a10.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (e9 == null || !e9.b(this, view, a9)) {
                a9.set(a10);
            } else if (!a10.contains(a9)) {
                throw new java.lang.IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a9.toShortString() + " | Bounds:" + a10.toShortString());
            }
            O(a10);
            if (a9.isEmpty()) {
                O(a9);
                return;
            }
            int b9 = W.AbstractC0695s.b(fVar.f9034h, i9);
            boolean z11 = true;
            if ((b9 & 48) != 48 || (i14 = (a9.top - ((android.view.ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f9036j) >= (i15 = rect.top)) {
                z9 = false;
            } else {
                V(view, i15 - i14);
                z9 = true;
            }
            if ((b9 & 80) == 80 && (height = ((getHeight() - a9.bottom) - ((android.view.ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f9036j) < (i13 = rect.bottom)) {
                V(view, height - i13);
                z9 = true;
            }
            if (!z9) {
                V(view, 0);
            }
            if ((b9 & 3) != 3 || (i11 = (a9.left - ((android.view.ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f9035i) >= (i12 = rect.left)) {
                z10 = false;
            } else {
                U(view, i12 - i11);
                z10 = true;
            }
            if ((b9 & 5) != 5 || (width = ((getWidth() - a9.right) - ((android.view.ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f9035i) >= (i10 = rect.right)) {
                z11 = z10;
            } else {
                U(view, width - i10);
            }
            if (!z11) {
                U(view, 0);
            }
            O(a9);
        }
    }

    static androidx.coordinatorlayout.widget.CoordinatorLayout.c K(android.content.Context context, android.util.AttributeSet attributeSet, java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            java.lang.String str2 = f8999a1;
            if (!android.text.TextUtils.isEmpty(str2)) {
                str = str2 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR + str;
            }
        }
        try {
            java.lang.ThreadLocal threadLocal = f9001c1;
            java.util.Map map = (java.util.Map) threadLocal.get();
            if (map == null) {
                map = new java.util.HashMap();
                threadLocal.set(map);
            }
            java.lang.reflect.Constructor<?> constructor = (java.lang.reflect.Constructor) map.get(str);
            if (constructor == null) {
                constructor = java.lang.Class.forName(str, false, context.getClassLoader()).getConstructor(f9000b1);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (androidx.coordinatorlayout.widget.CoordinatorLayout.c) constructor.newInstance(context, attributeSet);
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException("Could not inflate Behavior subclass " + str, e9);
        }
    }

    private boolean L(android.view.MotionEvent motionEvent, int i9) {
        int actionMasked = motionEvent.getActionMasked();
        java.util.List list = this.f9010c;
        z(list);
        int size = list.size();
        android.view.MotionEvent motionEvent2 = null;
        boolean z9 = false;
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            android.view.View view = (android.view.View) list.get(i10);
            androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
            androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = fVar.e();
            if (!(z9 || z10) || actionMasked == 0) {
                if (!z9 && e9 != null) {
                    if (i9 == 0) {
                        z9 = e9.k(this, view, motionEvent);
                    } else if (i9 == 1) {
                        z9 = e9.D(this, view, motionEvent);
                    }
                    if (z9) {
                        this.f9018k = view;
                    }
                }
                boolean c9 = fVar.c();
                boolean h9 = fVar.h(this, view);
                z10 = h9 && !c9;
                if (h9 && !z10) {
                    break;
                }
            } else if (e9 != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = android.os.SystemClock.uptimeMillis();
                    motionEvent2 = android.view.MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i9 == 0) {
                    e9.k(this, view, motionEvent2);
                } else if (i9 == 1) {
                    e9.D(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z9;
    }

    private void M() {
        this.f9008a.clear();
        this.f9009b.c();
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = getChildAt(i9);
            androidx.coordinatorlayout.widget.CoordinatorLayout.f y9 = y(childAt);
            y9.d(this, childAt);
            this.f9009b.b(childAt);
            for (int i10 = 0; i10 < childCount; i10++) {
                if (i10 != i9) {
                    android.view.View childAt2 = getChildAt(i10);
                    if (y9.b(this, childAt, childAt2)) {
                        if (!this.f9009b.d(childAt2)) {
                            this.f9009b.b(childAt2);
                        }
                        this.f9009b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f9008a.addAll(this.f9009b.i());
        java.util.Collections.reverse(this.f9008a);
    }

    private static void O(android.graphics.Rect rect) {
        rect.setEmpty();
        f9003e1.a(rect);
    }

    private void Q(boolean z9) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = getChildAt(i9);
            androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams()).e();
            if (e9 != null) {
                long uptimeMillis = android.os.SystemClock.uptimeMillis();
                android.view.MotionEvent obtain = android.view.MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z9) {
                    e9.k(this, childAt, obtain);
                } else {
                    e9.D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) getChildAt(i10).getLayoutParams()).l();
        }
        this.f9018k = null;
        this.f9015h = false;
    }

    private static int R(int i9) {
        if (i9 == 0) {
            return 17;
        }
        return i9;
    }

    private static int S(int i9) {
        if ((i9 & 7) == 0) {
            i9 |= 8388611;
        }
        return (i9 & 112) == 0 ? i9 | 48 : i9;
    }

    private static int T(int i9) {
        if (i9 == 0) {
            return 8388661;
        }
        return i9;
    }

    private void U(android.view.View view, int i9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        int i10 = fVar.f9035i;
        if (i10 != i9) {
            W.X.Y(view, i9 - i10);
            fVar.f9035i = i9;
        }
    }

    private void V(android.view.View view, int i9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        int i10 = fVar.f9036j;
        if (i10 != i9) {
            W.X.Z(view, i9 - i10);
            fVar.f9036j = i9;
        }
    }

    private void X() {
        if (!W.X.z(this)) {
            W.X.B0(this, null);
            return;
        }
        if (this.f9006Y0 == null) {
            this.f9006Y0 = new androidx.coordinatorlayout.widget.CoordinatorLayout.a();
        }
        W.X.B0(this, this.f9006Y0);
        setSystemUiVisibility(1280);
    }

    private static android.graphics.Rect a() {
        android.graphics.Rect rect = (android.graphics.Rect) f9003e1.b();
        return rect == null ? new android.graphics.Rect() : rect;
    }

    private static int c(int i9, int i10, int i11) {
        return i9 < i10 ? i10 : i9 > i11 ? i11 : i9;
    }

    private void d(androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar, android.graphics.Rect rect, int i9, int i10) {
        int width = getWidth();
        int height = getHeight();
        int max = java.lang.Math.max(getPaddingLeft() + ((android.view.ViewGroup.MarginLayoutParams) fVar).leftMargin, java.lang.Math.min(rect.left, ((width - getPaddingRight()) - i9) - ((android.view.ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = java.lang.Math.max(getPaddingTop() + ((android.view.ViewGroup.MarginLayoutParams) fVar).topMargin, java.lang.Math.min(rect.top, ((height - getPaddingBottom()) - i10) - ((android.view.ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i9 + max, i10 + max2);
    }

    private W.C0706x0 e(W.C0706x0 c0706x0) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        if (c0706x0.n()) {
            return c0706x0;
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = getChildAt(i9);
            if (W.X.z(childAt) && (e9 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams()).e()) != null) {
                c0706x0 = e9.f(this, childAt, c0706x0);
                if (c0706x0.n()) {
                    return c0706x0;
                }
            }
        }
        return c0706x0;
    }

    private void v(android.view.View view, int i9, android.graphics.Rect rect, android.graphics.Rect rect2, androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar, int i10, int i11) {
        int b9 = W.AbstractC0695s.b(R(fVar.f9029c), i9);
        int b10 = W.AbstractC0695s.b(S(fVar.f9030d), i9);
        int i12 = b9 & 7;
        int i13 = b9 & 112;
        int i14 = b10 & 7;
        int i15 = b10 & 112;
        int width = i14 != 1 ? i14 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i15 != 16 ? i15 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i12 == 1) {
            width -= i10 / 2;
        } else if (i12 != 5) {
            width -= i10;
        }
        if (i13 == 16) {
            height -= i11 / 2;
        } else if (i13 != 80) {
            height -= i11;
        }
        rect2.set(width, height, i10 + width, i11 + height);
    }

    private int w(int i9) {
        int[] iArr = this.f9017j;
        if (iArr == null) {
            android.util.Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i9);
            return 0;
        }
        if (i9 >= 0 && i9 < iArr.length) {
            return iArr[i9];
        }
        android.util.Log.e("CoordinatorLayout", "Keyline index " + i9 + " out of range for " + this);
        return 0;
    }

    private void z(java.util.List list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i9 = childCount - 1; i9 >= 0; i9--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i9) : i9));
        }
        java.util.Comparator comparator = f9002d1;
        if (comparator != null) {
            java.util.Collections.sort(list, comparator);
        }
    }

    public boolean B(android.view.View view, int i9, int i10) {
        android.graphics.Rect a9 = a();
        t(view, a9);
        try {
            return a9.contains(i9, i10);
        } finally {
            O(a9);
        }
    }

    void G(android.view.View view, int i9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        if (fVar.f9037k != null) {
            android.graphics.Rect a9 = a();
            android.graphics.Rect a10 = a();
            android.graphics.Rect a11 = a();
            t(fVar.f9037k, a9);
            q(view, false, a10);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            v(view, i9, a9, a11, fVar, measuredWidth, measuredHeight);
            boolean z9 = (a11.left == a10.left && a11.top == a10.top) ? false : true;
            d(fVar, a11, measuredWidth, measuredHeight);
            int i10 = a11.left - a10.left;
            int i11 = a11.top - a10.top;
            if (i10 != 0) {
                W.X.Y(view, i10);
            }
            if (i11 != 0) {
                W.X.Z(view, i11);
            }
            if (z9 && (e9 = fVar.e()) != null) {
                e9.h(this, view, fVar.f9037k);
            }
            O(a9);
            O(a10);
            O(a11);
        }
    }

    final void H(int i9) {
        boolean z9;
        int C9 = W.X.C(this);
        int size = this.f9008a.size();
        android.graphics.Rect a9 = a();
        android.graphics.Rect a10 = a();
        android.graphics.Rect a11 = a();
        for (int i10 = 0; i10 < size; i10++) {
            android.view.View view = (android.view.View) this.f9008a.get(i10);
            androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
            if (i9 != 0 || view.getVisibility() != 8) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (fVar.f9038l == ((android.view.View) this.f9008a.get(i11))) {
                        G(view, C9);
                    }
                }
                q(view, true, a10);
                if (fVar.f9033g != 0 && !a10.isEmpty()) {
                    int b9 = W.AbstractC0695s.b(fVar.f9033g, C9);
                    int i12 = b9 & 112;
                    if (i12 == 48) {
                        a9.top = java.lang.Math.max(a9.top, a10.bottom);
                    } else if (i12 == 80) {
                        a9.bottom = java.lang.Math.max(a9.bottom, getHeight() - a10.top);
                    }
                    int i13 = b9 & 7;
                    if (i13 == 3) {
                        a9.left = java.lang.Math.max(a9.left, a10.right);
                    } else if (i13 == 5) {
                        a9.right = java.lang.Math.max(a9.right, getWidth() - a10.left);
                    }
                }
                if (fVar.f9034h != 0 && view.getVisibility() == 0) {
                    F(view, a9, C9);
                }
                if (i9 != 2) {
                    x(view, a11);
                    if (!a11.equals(a10)) {
                        N(view, a10);
                    }
                }
                for (int i14 = i10 + 1; i14 < size; i14++) {
                    android.view.View view2 = (android.view.View) this.f9008a.get(i14);
                    androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view2.getLayoutParams();
                    androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = fVar2.e();
                    if (e9 != null && e9.e(this, view2, view)) {
                        if (i9 == 0 && fVar2.f()) {
                            fVar2.j();
                        } else {
                            if (i9 != 2) {
                                z9 = e9.h(this, view2, view);
                            } else {
                                e9.i(this, view2, view);
                                z9 = true;
                            }
                            if (i9 == 1) {
                                fVar2.o(z9);
                            }
                        }
                    }
                }
            }
        }
        O(a9);
        O(a10);
        O(a11);
    }

    public void I(android.view.View view, int i9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        if (fVar.a()) {
            throw new java.lang.IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        android.view.View view2 = fVar.f9037k;
        if (view2 != null) {
            D(view, view2, i9);
            return;
        }
        int i10 = fVar.f9031e;
        if (i10 >= 0) {
            E(view, i10, i9);
        } else {
            C(view, i9);
        }
    }

    public void J(android.view.View view, int i9, int i10, int i11, int i12) {
        measureChildWithMargins(view, i9, i10, i11, i12);
    }

    void N(android.view.View view, android.graphics.Rect rect) {
        ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams()).p(rect);
    }

    void P() {
        if (this.f9016i && this.f9020v != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f9020v);
        }
        this.f9021w = false;
    }

    final W.C0706x0 W(W.C0706x0 c0706x0) {
        if (V.b.a(this.f9022x, c0706x0)) {
            return c0706x0;
        }
        this.f9022x = c0706x0;
        boolean z9 = false;
        boolean z10 = c0706x0 != null && c0706x0.k() > 0;
        this.f9023y = z10;
        if (!z10 && getBackground() == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        W.C0706x0 e9 = e(c0706x0);
        requestLayout();
        return e9;
    }

    void b() {
        if (this.f9016i) {
            if (this.f9020v == null) {
                this.f9020v = new androidx.coordinatorlayout.widget.CoordinatorLayout.g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f9020v);
        }
        this.f9021w = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(android.graphics.Canvas canvas, android.view.View view, long j9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        androidx.coordinatorlayout.widget.CoordinatorLayout.c cVar = fVar.f9027a;
        if (cVar != null) {
            float d9 = cVar.d(this, view);
            if (d9 > 0.0f) {
                if (this.f9012e == null) {
                    this.f9012e = new android.graphics.Paint();
                }
                this.f9012e.setColor(fVar.f9027a.c(this, view));
                this.f9012e.setAlpha(c(java.lang.Math.round(d9 * 255.0f), 0, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), android.graphics.Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f9012e);
                canvas.restoreToCount(save);
                return super.drawChild(canvas, view, j9);
            }
        }
        return super.drawChild(canvas, view, j9);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        android.graphics.drawable.Drawable drawable = this.f9004W0;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public void f(android.view.View view) {
        java.util.List g9 = this.f9009b.g(view);
        if (g9 == null || g9.isEmpty()) {
            return;
        }
        for (int i9 = 0; i9 < g9.size(); i9++) {
            android.view.View view2 = (android.view.View) g9.get(i9);
            androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) view2.getLayoutParams()).e();
            if (e9 != null) {
                e9.h(this, view2, view);
            }
        }
    }

    void g() {
        int childCount = getChildCount();
        boolean z9 = false;
        int i9 = 0;
        while (true) {
            if (i9 >= childCount) {
                break;
            }
            if (A(getChildAt(i9))) {
                z9 = true;
                break;
            }
            i9++;
        }
        if (z9 != this.f9021w) {
            if (z9) {
                b();
            } else {
                P();
            }
        }
    }

    final java.util.List<android.view.View> getDependencySortedChildren() {
        M();
        return j$.util.DesugarCollections.unmodifiableList(this.f9008a);
    }

    public final W.C0706x0 getLastWindowInsets() {
        return this.f9022x;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f9007Z0.a();
    }

    public android.graphics.drawable.Drawable getStatusBarBackground() {
        return this.f9004W0;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return java.lang.Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return java.lang.Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public androidx.coordinatorlayout.widget.CoordinatorLayout.f generateDefaultLayoutParams() {
        return new androidx.coordinatorlayout.widget.CoordinatorLayout.f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public androidx.coordinatorlayout.widget.CoordinatorLayout.f generateLayoutParams(android.util.AttributeSet attributeSet) {
        return new androidx.coordinatorlayout.widget.CoordinatorLayout.f(getContext(), attributeSet);
    }

    @Override // W.E
    public void j(android.view.View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        int childCount = getChildCount();
        boolean z9 = false;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            android.view.View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams();
                if (fVar.i(i13) && (e9 = fVar.e()) != null) {
                    int[] iArr2 = this.f9013f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    e9.t(this, childAt, view, i9, i10, i11, i12, i13, iArr2);
                    int[] iArr3 = this.f9013f;
                    i14 = i11 > 0 ? java.lang.Math.max(i14, iArr3[0]) : java.lang.Math.min(i14, iArr3[0]);
                    int[] iArr4 = this.f9013f;
                    i15 = i12 > 0 ? java.lang.Math.max(i15, iArr4[1]) : java.lang.Math.min(i15, iArr4[1]);
                    z9 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i14;
        iArr[1] = iArr[1] + i15;
        if (z9) {
            H(1);
        }
    }

    @Override // W.D
    public void k(android.view.View view, int i9, int i10, int i11, int i12, int i13) {
        j(view, i9, i10, i11, i12, 0, this.f9014g);
    }

    @Override // W.D
    public boolean l(android.view.View view, android.view.View view2, int i9, int i10) {
        int childCount = getChildCount();
        boolean z9 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            android.view.View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams();
                androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = fVar.e();
                if (e9 != null) {
                    boolean A9 = e9.A(this, childAt, view, view2, i9, i10);
                    z9 |= A9;
                    fVar.q(i10, A9);
                } else {
                    fVar.q(i10, false);
                }
            }
        }
        return z9;
    }

    @Override // W.D
    public void m(android.view.View view, android.view.View view2, int i9, int i10) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        android.view.View view3;
        android.view.View view4;
        int i11;
        int i12;
        this.f9007Z0.c(view, view2, i9, i10);
        this.f9019l = view2;
        int childCount = getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            android.view.View childAt = getChildAt(i13);
            androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams();
            if (fVar.i(i10) && (e9 = fVar.e()) != null) {
                view3 = view;
                view4 = view2;
                i11 = i9;
                i12 = i10;
                e9.v(this, childAt, view3, view4, i11, i12);
            } else {
                view3 = view;
                view4 = view2;
                i11 = i9;
                i12 = i10;
            }
            i13++;
            view = view3;
            view2 = view4;
            i9 = i11;
            i10 = i12;
        }
    }

    @Override // W.D
    public void n(android.view.View view, int i9) {
        this.f9007Z0.d(view, i9);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            android.view.View childAt = getChildAt(i10);
            androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams();
            if (fVar.i(i9)) {
                androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = fVar.e();
                if (e9 != null) {
                    e9.C(this, childAt, view, i9);
                }
                fVar.k(i9);
                fVar.j();
            }
        }
        this.f9019l = null;
    }

    @Override // W.D
    public void o(android.view.View view, int i9, int i10, int[] iArr, int i11) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        int childCount = getChildCount();
        boolean z9 = false;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            android.view.View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams();
                if (fVar.i(i11) && (e9 = fVar.e()) != null) {
                    int[] iArr2 = this.f9013f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    e9.q(this, childAt, view, i9, i10, iArr2, i11);
                    int[] iArr3 = this.f9013f;
                    i12 = i9 > 0 ? java.lang.Math.max(i12, iArr3[0]) : java.lang.Math.min(i12, iArr3[0]);
                    int[] iArr4 = this.f9013f;
                    i13 = i10 > 0 ? java.lang.Math.max(i13, iArr4[1]) : java.lang.Math.min(i13, iArr4[1]);
                    z9 = true;
                }
            }
        }
        iArr[0] = i12;
        iArr[1] = i13;
        if (z9) {
            H(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q(false);
        if (this.f9021w) {
            if (this.f9020v == null) {
                this.f9020v = new androidx.coordinatorlayout.widget.CoordinatorLayout.g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f9020v);
        }
        if (this.f9022x == null && W.X.z(this)) {
            W.X.l0(this);
        }
        this.f9016i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q(false);
        if (this.f9021w && this.f9020v != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f9020v);
        }
        android.view.View view = this.f9019l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f9016i = false;
    }

    @Override // android.view.View
    public void onDraw(android.graphics.Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f9023y || this.f9004W0 == null) {
            return;
        }
        W.C0706x0 c0706x0 = this.f9022x;
        int k9 = c0706x0 != null ? c0706x0.k() : 0;
        if (k9 > 0) {
            this.f9004W0.setBounds(0, 0, getWidth(), k9);
            this.f9004W0.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Q(true);
        }
        boolean L9 = L(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return L9;
        }
        Q(true);
        return L9;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        int C9 = W.X.C(this);
        int size = this.f9008a.size();
        for (int i13 = 0; i13 < size; i13++) {
            android.view.View view = (android.view.View) this.f9008a.get(i13);
            if (view.getVisibility() != 8 && ((e9 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams()).e()) == null || !e9.l(this, view, C9))) {
                I(view, C9);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(android.view.View view, float f9, float f10, boolean z9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        android.view.View view2;
        float f11;
        float f12;
        boolean z10;
        int childCount = getChildCount();
        int i9 = 0;
        boolean z11 = false;
        while (i9 < childCount) {
            android.view.View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams();
                if (fVar.i(0) && (e9 = fVar.e()) != null) {
                    view2 = view;
                    f11 = f9;
                    f12 = f10;
                    z10 = z9;
                    z11 |= e9.n(this, childAt, view2, f11, f12, z10);
                    i9++;
                    view = view2;
                    f9 = f11;
                    f10 = f12;
                    z9 = z10;
                }
            }
            view2 = view;
            f11 = f9;
            f12 = f10;
            z10 = z9;
            i9++;
            view = view2;
            f9 = f11;
            f10 = f12;
            z9 = z10;
        }
        if (z11) {
            H(1);
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(android.view.View view, float f9, float f10) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9;
        android.view.View view2;
        float f11;
        float f12;
        int childCount = getChildCount();
        int i9 = 0;
        boolean z9 = false;
        while (i9 < childCount) {
            android.view.View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams();
                if (fVar.i(0) && (e9 = fVar.e()) != null) {
                    view2 = view;
                    f11 = f9;
                    f12 = f10;
                    z9 |= e9.o(this, childAt, view2, f11, f12);
                    i9++;
                    view = view2;
                    f9 = f11;
                    f10 = f12;
                }
            }
            view2 = view;
            f11 = f9;
            f12 = f10;
            i9++;
            view = view2;
            f9 = f11;
            f10 = f12;
        }
        return z9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(android.view.View view, int i9, int i10, int[] iArr) {
        o(view, i9, i10, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(android.view.View view, int i9, int i10, int i11, int i12) {
        k(view, i9, i10, i11, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(android.view.View view, android.view.View view2, int i9) {
        m(view, view2, i9, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(android.os.Parcelable parcelable) {
        android.os.Parcelable parcelable2;
        if (!(parcelable instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState savedState = (androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        android.util.SparseArray sparseArray = savedState.f9024c;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = getChildAt(i9);
            int id = childAt.getId();
            androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = y(childAt).e();
            if (id != -1 && e9 != null && (parcelable2 = (android.os.Parcelable) sparseArray.get(id)) != null) {
                e9.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected android.os.Parcelable onSaveInstanceState() {
        android.os.Parcelable y9;
        androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState savedState = new androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState(super.onSaveInstanceState());
        android.util.SparseArray sparseArray = new android.util.SparseArray();
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = getChildAt(i9);
            int id = childAt.getId();
            androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) childAt.getLayoutParams()).e();
            if (id != -1 && e9 != null && (y9 = e9.y(this, childAt)) != null) {
                sparseArray.append(id, y9);
            }
        }
        savedState.f9024c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(android.view.View view, android.view.View view2, int i9) {
        return l(view, view2, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(android.view.View view) {
        n(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f9018k
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.L(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = 0
            goto L2c
        L17:
            r3 = 0
        L18:
            android.view.View r6 = r0.f9018k
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.e()
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f9018k
            boolean r6 = r6.D(r0, r7, r1)
        L2c:
            android.view.View r7 = r0.f9018k
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L56
            r1 = 3
            if (r2 != r1) goto L55
            goto L56
        L55:
            return r6
        L56:
            r0.Q(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public androidx.coordinatorlayout.widget.CoordinatorLayout.f generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f ? new androidx.coordinatorlayout.widget.CoordinatorLayout.f((androidx.coordinatorlayout.widget.CoordinatorLayout.f) layoutParams) : layoutParams instanceof android.view.ViewGroup.MarginLayoutParams ? new androidx.coordinatorlayout.widget.CoordinatorLayout.f((android.view.ViewGroup.MarginLayoutParams) layoutParams) : new androidx.coordinatorlayout.widget.CoordinatorLayout.f(layoutParams);
    }

    void q(android.view.View view, boolean z9, android.graphics.Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z9) {
            t(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public java.util.List r(android.view.View view) {
        java.util.List h9 = this.f9009b.h(view);
        this.f9011d.clear();
        if (h9 != null) {
            this.f9011d.addAll(h9);
        }
        return this.f9011d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(android.view.View view, android.graphics.Rect rect, boolean z9) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c e9 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams()).e();
        if (e9 == null || !e9.w(this, view, rect, z9)) {
            return super.requestChildRectangleOnScreen(view, rect, z9);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z9) {
        super.requestDisallowInterceptTouchEvent(z9);
        if (!z9 || this.f9015h) {
            return;
        }
        Q(false);
        this.f9015h = true;
    }

    public java.util.List s(android.view.View view) {
        java.util.List g9 = this.f9009b.g(view);
        this.f9011d.clear();
        if (g9 != null) {
            this.f9011d.addAll(g9);
        }
        return this.f9011d;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z9) {
        super.setFitsSystemWindows(z9);
        X();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f9005X0 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.f9004W0;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            android.graphics.drawable.Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f9004W0 = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f9004W0.setState(getDrawableState());
                }
                N.a.m(this.f9004W0, W.X.C(this));
                this.f9004W0.setVisible(getVisibility() == 0, false);
                this.f9004W0.setCallback(this);
            }
            W.X.f0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i9) {
        setStatusBarBackground(new android.graphics.drawable.ColorDrawable(i9));
    }

    public void setStatusBarBackgroundResource(int i9) {
        setStatusBarBackground(i9 != 0 ? androidx.core.content.b.f(getContext(), i9) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z9 = i9 == 0;
        android.graphics.drawable.Drawable drawable = this.f9004W0;
        if (drawable == null || drawable.isVisible() == z9) {
            return;
        }
        this.f9004W0.setVisible(z9, false);
    }

    void t(android.view.View view, android.graphics.Rect rect) {
        androidx.coordinatorlayout.widget.c.a(this, view, rect);
    }

    void u(android.view.View view, int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        v(view, i9, rect, rect2, fVar, measuredWidth, measuredHeight);
        d(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(android.graphics.drawable.Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f9004W0;
    }

    void x(android.view.View view, android.graphics.Rect rect) {
        rect.set(((androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams()).g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    androidx.coordinatorlayout.widget.CoordinatorLayout.f y(android.view.View view) {
        androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams();
        if (!fVar.f9028b) {
            if (view instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.b) {
                androidx.coordinatorlayout.widget.CoordinatorLayout.c behavior = ((androidx.coordinatorlayout.widget.CoordinatorLayout.b) view).getBehavior();
                if (behavior == null) {
                    android.util.Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.n(behavior);
                fVar.f9028b = true;
                return fVar;
            }
            androidx.coordinatorlayout.widget.CoordinatorLayout.d dVar = null;
            for (java.lang.Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                dVar = (androidx.coordinatorlayout.widget.CoordinatorLayout.d) cls.getAnnotation(androidx.coordinatorlayout.widget.CoordinatorLayout.d.class);
                if (dVar != null) {
                    break;
                }
            }
            if (dVar != null) {
                try {
                    fVar.n((androidx.coordinatorlayout.widget.CoordinatorLayout.c) dVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (java.lang.Exception e9) {
                    android.util.Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e9);
                }
            }
            fVar.f9028b = true;
        }
        return fVar;
    }

    public CoordinatorLayout(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout;
        android.content.Context context2;
        this.f9008a = new java.util.ArrayList();
        this.f9009b = new androidx.coordinatorlayout.widget.b();
        this.f9010c = new java.util.ArrayList();
        this.f9011d = new java.util.ArrayList();
        this.f9013f = new int[2];
        this.f9014g = new int[2];
        this.f9007Z0 = new W.F(this);
        android.content.res.TypedArray obtainStyledAttributes = i9 == 0 ? context.obtainStyledAttributes(attributeSet, I.c.f1552b, 0, I.b.f1550a) : context.obtainStyledAttributes(attributeSet, I.c.f1552b, i9, 0);
        if (android.os.Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i9 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, I.c.f1552b, attributeSet, obtainStyledAttributes, 0, I.b.f1550a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, I.c.f1552b, attributeSet, obtainStyledAttributes, i9, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(I.c.f1553c, 0);
        if (resourceId != 0) {
            android.content.res.Resources resources = context2.getResources();
            coordinatorLayout.f9017j = resources.getIntArray(resourceId);
            float f9 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f9017j.length;
            for (int i10 = 0; i10 < length; i10++) {
                coordinatorLayout.f9017j[i10] = (int) (r12[i10] * f9);
            }
        }
        coordinatorLayout.f9004W0 = obtainStyledAttributes.getDrawable(I.c.f1554d);
        obtainStyledAttributes.recycle();
        X();
        super.setOnHierarchyChangeListener(new androidx.coordinatorlayout.widget.CoordinatorLayout.e());
        if (W.X.A(this) == 0) {
            W.X.x0(this, 1);
        }
    }

    protected static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final android.os.Parcelable.Creator<androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState> CREATOR = new androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState.a();

        /* renamed from: c, reason: collision with root package name */
        android.util.SparseArray f9024c;

        static class a implements android.os.Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
                return new androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState[] newArray(int i9) {
                return new androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState[i9];
            }
        }

        public SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            android.os.Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f9024c = new android.util.SparseArray(readInt);
            for (int i9 = 0; i9 < readInt; i9++) {
                this.f9024c.append(iArr[i9], readParcelableArray[i9]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            android.util.SparseArray sparseArray = this.f9024c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            android.os.Parcelable[] parcelableArr = new android.os.Parcelable[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr[i10] = this.f9024c.keyAt(i10);
                parcelableArr[i10] = (android.os.Parcelable) this.f9024c.valueAt(i10);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i9);
        }

        public SavedState(android.os.Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends android.view.ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        androidx.coordinatorlayout.widget.CoordinatorLayout.c f9027a;

        /* renamed from: b, reason: collision with root package name */
        boolean f9028b;

        /* renamed from: c, reason: collision with root package name */
        public int f9029c;

        /* renamed from: d, reason: collision with root package name */
        public int f9030d;

        /* renamed from: e, reason: collision with root package name */
        public int f9031e;

        /* renamed from: f, reason: collision with root package name */
        int f9032f;

        /* renamed from: g, reason: collision with root package name */
        public int f9033g;

        /* renamed from: h, reason: collision with root package name */
        public int f9034h;

        /* renamed from: i, reason: collision with root package name */
        int f9035i;

        /* renamed from: j, reason: collision with root package name */
        int f9036j;

        /* renamed from: k, reason: collision with root package name */
        android.view.View f9037k;

        /* renamed from: l, reason: collision with root package name */
        android.view.View f9038l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f9039m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f9040n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f9041o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f9042p;

        /* renamed from: q, reason: collision with root package name */
        final android.graphics.Rect f9043q;

        /* renamed from: r, reason: collision with root package name */
        java.lang.Object f9044r;

        public f(int i9, int i10) {
            super(i9, i10);
            this.f9028b = false;
            this.f9029c = 0;
            this.f9030d = 0;
            this.f9031e = -1;
            this.f9032f = -1;
            this.f9033g = 0;
            this.f9034h = 0;
            this.f9043q = new android.graphics.Rect();
        }

        private void m(android.view.View view, androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout) {
            android.view.View findViewById = coordinatorLayout.findViewById(this.f9032f);
            this.f9037k = findViewById;
            if (findViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f9038l = null;
                    this.f9037k = null;
                    return;
                }
                throw new java.lang.IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f9032f) + " to anchor view " + view);
            }
            if (findViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new java.lang.IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f9038l = null;
                this.f9037k = null;
                return;
            }
            for (android.view.ViewParent parent = findViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new java.lang.IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f9038l = null;
                    this.f9037k = null;
                    return;
                }
                if (parent instanceof android.view.View) {
                    findViewById = parent;
                }
            }
            this.f9038l = findViewById;
        }

        private boolean r(android.view.View view, int i9) {
            int b9 = W.AbstractC0695s.b(((androidx.coordinatorlayout.widget.CoordinatorLayout.f) view.getLayoutParams()).f9033g, i9);
            return b9 != 0 && (W.AbstractC0695s.b(this.f9034h, i9) & b9) == b9;
        }

        private boolean s(android.view.View view, androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout) {
            if (this.f9037k.getId() != this.f9032f) {
                return false;
            }
            android.view.View view2 = this.f9037k;
            for (android.view.ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f9038l = null;
                    this.f9037k = null;
                    return false;
                }
                if (parent instanceof android.view.View) {
                    view2 = parent;
                }
            }
            this.f9038l = view2;
            return true;
        }

        boolean a() {
            return this.f9037k == null && this.f9032f != -1;
        }

        boolean b(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
            if (view2 == this.f9038l || r(view2, W.X.C(coordinatorLayout))) {
                return true;
            }
            androidx.coordinatorlayout.widget.CoordinatorLayout.c cVar = this.f9027a;
            return cVar != null && cVar.e(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f9027a == null) {
                this.f9039m = false;
            }
            return this.f9039m;
        }

        android.view.View d(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
            if (this.f9032f == -1) {
                this.f9038l = null;
                this.f9037k = null;
                return null;
            }
            if (this.f9037k == null || !s(view, coordinatorLayout)) {
                m(view, coordinatorLayout);
            }
            return this.f9037k;
        }

        public androidx.coordinatorlayout.widget.CoordinatorLayout.c e() {
            return this.f9027a;
        }

        boolean f() {
            return this.f9042p;
        }

        android.graphics.Rect g() {
            return this.f9043q;
        }

        boolean h(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
            boolean z9 = this.f9039m;
            if (z9) {
                return true;
            }
            androidx.coordinatorlayout.widget.CoordinatorLayout.c cVar = this.f9027a;
            boolean a9 = (cVar != null ? cVar.a(coordinatorLayout, view) : false) | z9;
            this.f9039m = a9;
            return a9;
        }

        boolean i(int i9) {
            if (i9 == 0) {
                return this.f9040n;
            }
            if (i9 != 1) {
                return false;
            }
            return this.f9041o;
        }

        void j() {
            this.f9042p = false;
        }

        void k(int i9) {
            q(i9, false);
        }

        void l() {
            this.f9039m = false;
        }

        public void n(androidx.coordinatorlayout.widget.CoordinatorLayout.c cVar) {
            androidx.coordinatorlayout.widget.CoordinatorLayout.c cVar2 = this.f9027a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f9027a = cVar;
                this.f9044r = null;
                this.f9028b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        void o(boolean z9) {
            this.f9042p = z9;
        }

        void p(android.graphics.Rect rect) {
            this.f9043q.set(rect);
        }

        void q(int i9, boolean z9) {
            if (i9 == 0) {
                this.f9040n = z9;
            } else {
                if (i9 != 1) {
                    return;
                }
                this.f9041o = z9;
            }
        }

        f(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9028b = false;
            this.f9029c = 0;
            this.f9030d = 0;
            this.f9031e = -1;
            this.f9032f = -1;
            this.f9033g = 0;
            this.f9034h = 0;
            this.f9043q = new android.graphics.Rect();
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I.c.f1555e);
            this.f9029c = obtainStyledAttributes.getInteger(I.c.f1556f, 0);
            this.f9032f = obtainStyledAttributes.getResourceId(I.c.f1557g, -1);
            this.f9030d = obtainStyledAttributes.getInteger(I.c.f1558h, 0);
            this.f9031e = obtainStyledAttributes.getInteger(I.c.f1562l, -1);
            this.f9033g = obtainStyledAttributes.getInt(I.c.f1561k, 0);
            this.f9034h = obtainStyledAttributes.getInt(I.c.f1560j, 0);
            boolean hasValue = obtainStyledAttributes.hasValue(I.c.f1559i);
            this.f9028b = hasValue;
            if (hasValue) {
                this.f9027a = androidx.coordinatorlayout.widget.CoordinatorLayout.K(context, attributeSet, obtainStyledAttributes.getString(I.c.f1559i));
            }
            obtainStyledAttributes.recycle();
            androidx.coordinatorlayout.widget.CoordinatorLayout.c cVar = this.f9027a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar) {
            super((android.view.ViewGroup.MarginLayoutParams) fVar);
            this.f9028b = false;
            this.f9029c = 0;
            this.f9030d = 0;
            this.f9031e = -1;
            this.f9032f = -1;
            this.f9033g = 0;
            this.f9034h = 0;
            this.f9043q = new android.graphics.Rect();
        }

        public f(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f9028b = false;
            this.f9029c = 0;
            this.f9030d = 0;
            this.f9031e = -1;
            this.f9032f = -1;
            this.f9033g = 0;
            this.f9034h = 0;
            this.f9043q = new android.graphics.Rect();
        }

        public f(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9028b = false;
            this.f9029c = 0;
            this.f9030d = 0;
            this.f9031e = -1;
            this.f9032f = -1;
            this.f9033g = 0;
            this.f9034h = 0;
            this.f9043q = new android.graphics.Rect();
        }
    }
}
