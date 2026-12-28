package androidx.transition;

/* renamed from: androidx.transition.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0880k implements java.lang.Cloneable {

    /* renamed from: l1, reason: collision with root package name */
    private static final android.animation.Animator[] f11364l1 = new android.animation.Animator[0];

    /* renamed from: m1, reason: collision with root package name */
    private static final int[] f11365m1 = {2, 1, 3, 4};

    /* renamed from: n1, reason: collision with root package name */
    private static final androidx.transition.AbstractC0876g f11366n1 = new androidx.transition.AbstractC0880k.a();

    /* renamed from: o1, reason: collision with root package name */
    private static java.lang.ThreadLocal f11367o1 = new java.lang.ThreadLocal();

    /* renamed from: W0, reason: collision with root package name */
    private java.util.ArrayList f11368W0;

    /* renamed from: X0, reason: collision with root package name */
    private java.util.ArrayList f11370X0;

    /* renamed from: Y0, reason: collision with root package name */
    private androidx.transition.AbstractC0880k.f[] f11372Y0;

    /* renamed from: i1, reason: collision with root package name */
    private androidx.transition.AbstractC0880k.e f11392i1;

    /* renamed from: j1, reason: collision with root package name */
    private y.C3465a f11394j1;

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f11375a = getClass().getName();

    /* renamed from: b, reason: collision with root package name */
    private long f11377b = -1;

    /* renamed from: c, reason: collision with root package name */
    long f11379c = -1;

    /* renamed from: d, reason: collision with root package name */
    private android.animation.TimeInterpolator f11381d = null;

    /* renamed from: e, reason: collision with root package name */
    java.util.ArrayList f11383e = new java.util.ArrayList();

    /* renamed from: f, reason: collision with root package name */
    java.util.ArrayList f11385f = new java.util.ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private java.util.ArrayList f11387g = null;

    /* renamed from: h, reason: collision with root package name */
    private java.util.ArrayList f11389h = null;

    /* renamed from: i, reason: collision with root package name */
    private java.util.ArrayList f11391i = null;

    /* renamed from: j, reason: collision with root package name */
    private java.util.ArrayList f11393j = null;

    /* renamed from: k, reason: collision with root package name */
    private java.util.ArrayList f11395k = null;

    /* renamed from: l, reason: collision with root package name */
    private java.util.ArrayList f11397l = null;

    /* renamed from: v, reason: collision with root package name */
    private java.util.ArrayList f11398v = null;

    /* renamed from: w, reason: collision with root package name */
    private java.util.ArrayList f11399w = null;

    /* renamed from: x, reason: collision with root package name */
    private java.util.ArrayList f11400x = null;

    /* renamed from: y, reason: collision with root package name */
    private androidx.transition.y f11401y = new androidx.transition.y();

    /* renamed from: X, reason: collision with root package name */
    private androidx.transition.y f11369X = new androidx.transition.y();

    /* renamed from: Y, reason: collision with root package name */
    androidx.transition.v f11371Y = null;

    /* renamed from: Z, reason: collision with root package name */
    private int[] f11373Z = f11365m1;

    /* renamed from: Z0, reason: collision with root package name */
    boolean f11374Z0 = false;

    /* renamed from: a1, reason: collision with root package name */
    java.util.ArrayList f11376a1 = new java.util.ArrayList();

    /* renamed from: b1, reason: collision with root package name */
    private android.animation.Animator[] f11378b1 = f11364l1;

    /* renamed from: c1, reason: collision with root package name */
    int f11380c1 = 0;

    /* renamed from: d1, reason: collision with root package name */
    private boolean f11382d1 = false;

    /* renamed from: e1, reason: collision with root package name */
    boolean f11384e1 = false;

    /* renamed from: f1, reason: collision with root package name */
    private androidx.transition.AbstractC0880k f11386f1 = null;

    /* renamed from: g1, reason: collision with root package name */
    private java.util.ArrayList f11388g1 = null;

    /* renamed from: h1, reason: collision with root package name */
    java.util.ArrayList f11390h1 = new java.util.ArrayList();

    /* renamed from: k1, reason: collision with root package name */
    private androidx.transition.AbstractC0876g f11396k1 = f11366n1;

    /* renamed from: androidx.transition.k$a */
    class a extends androidx.transition.AbstractC0876g {
        a() {
        }

        @Override // androidx.transition.AbstractC0876g
        public android.graphics.Path a(float f9, float f10, float f11, float f12) {
            android.graphics.Path path = new android.graphics.Path();
            path.moveTo(f9, f10);
            path.lineTo(f11, f12);
            return path;
        }
    }

    /* renamed from: androidx.transition.k$b */
    class b extends android.animation.AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ y.C3465a f11402a;

        b(y.C3465a c3465a) {
            this.f11402a = c3465a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            this.f11402a.remove(animator);
            androidx.transition.AbstractC0880k.this.f11376a1.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
            androidx.transition.AbstractC0880k.this.f11376a1.add(animator);
        }
    }

    /* renamed from: androidx.transition.k$c */
    class c extends android.animation.AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            androidx.transition.AbstractC0880k.this.v();
            animator.removeListener(this);
        }
    }

    /* renamed from: androidx.transition.k$d */
    private static class d {

        /* renamed from: a, reason: collision with root package name */
        android.view.View f11405a;

        /* renamed from: b, reason: collision with root package name */
        java.lang.String f11406b;

        /* renamed from: c, reason: collision with root package name */
        androidx.transition.x f11407c;

        /* renamed from: d, reason: collision with root package name */
        android.view.WindowId f11408d;

        /* renamed from: e, reason: collision with root package name */
        androidx.transition.AbstractC0880k f11409e;

        /* renamed from: f, reason: collision with root package name */
        android.animation.Animator f11410f;

        d(android.view.View view, java.lang.String str, androidx.transition.AbstractC0880k abstractC0880k, android.view.WindowId windowId, androidx.transition.x xVar, android.animation.Animator animator) {
            this.f11405a = view;
            this.f11406b = str;
            this.f11407c = xVar;
            this.f11408d = windowId;
            this.f11409e = abstractC0880k;
            this.f11410f = animator;
        }
    }

    /* renamed from: androidx.transition.k$e */
    public static abstract class e {
    }

    /* renamed from: androidx.transition.k$f */
    public interface f {
        void a(androidx.transition.AbstractC0880k abstractC0880k);

        void b(androidx.transition.AbstractC0880k abstractC0880k);

        void c(androidx.transition.AbstractC0880k abstractC0880k, boolean z9);

        void d(androidx.transition.AbstractC0880k abstractC0880k);

        void e(androidx.transition.AbstractC0880k abstractC0880k);

        void f(androidx.transition.AbstractC0880k abstractC0880k, boolean z9);

        void g(androidx.transition.AbstractC0880k abstractC0880k);
    }

    /* renamed from: androidx.transition.k$g */
    interface g {

        /* renamed from: a, reason: collision with root package name */
        public static final androidx.transition.AbstractC0880k.g f11411a = new androidx.transition.AbstractC0880k.g() { // from class: androidx.transition.m
            @Override // androidx.transition.AbstractC0880k.g
            public final void a(androidx.transition.AbstractC0880k.f fVar, androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
                fVar.f(abstractC0880k, z9);
            }
        };

        /* renamed from: b, reason: collision with root package name */
        public static final androidx.transition.AbstractC0880k.g f11412b = new androidx.transition.AbstractC0880k.g() { // from class: androidx.transition.n
            @Override // androidx.transition.AbstractC0880k.g
            public final void a(androidx.transition.AbstractC0880k.f fVar, androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
                fVar.c(abstractC0880k, z9);
            }
        };

        /* renamed from: c, reason: collision with root package name */
        public static final androidx.transition.AbstractC0880k.g f11413c = new androidx.transition.AbstractC0880k.g() { // from class: androidx.transition.o
            @Override // androidx.transition.AbstractC0880k.g
            public final void a(androidx.transition.AbstractC0880k.f fVar, androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
                fVar.e(abstractC0880k);
            }
        };

        /* renamed from: d, reason: collision with root package name */
        public static final androidx.transition.AbstractC0880k.g f11414d = new androidx.transition.AbstractC0880k.g() { // from class: androidx.transition.p
            @Override // androidx.transition.AbstractC0880k.g
            public final void a(androidx.transition.AbstractC0880k.f fVar, androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
                fVar.b(abstractC0880k);
            }
        };

        /* renamed from: e, reason: collision with root package name */
        public static final androidx.transition.AbstractC0880k.g f11415e = new androidx.transition.AbstractC0880k.g() { // from class: androidx.transition.q
            @Override // androidx.transition.AbstractC0880k.g
            public final void a(androidx.transition.AbstractC0880k.f fVar, androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
                fVar.g(abstractC0880k);
            }
        };

        void a(androidx.transition.AbstractC0880k.f fVar, androidx.transition.AbstractC0880k abstractC0880k, boolean z9);
    }

    private static y.C3465a H() {
        y.C3465a c3465a = (y.C3465a) f11367o1.get();
        if (c3465a != null) {
            return c3465a;
        }
        y.C3465a c3465a2 = new y.C3465a();
        f11367o1.set(c3465a2);
        return c3465a2;
    }

    private static boolean R(androidx.transition.x xVar, androidx.transition.x xVar2, java.lang.String str) {
        java.lang.Object obj = xVar.f11432a.get(str);
        java.lang.Object obj2 = xVar2.f11432a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void S(y.C3465a c3465a, y.C3465a c3465a2, android.util.SparseArray sparseArray, android.util.SparseArray sparseArray2) {
        android.view.View view;
        int size = sparseArray.size();
        for (int i9 = 0; i9 < size; i9++) {
            android.view.View view2 = (android.view.View) sparseArray.valueAt(i9);
            if (view2 != null && Q(view2) && (view = (android.view.View) sparseArray2.get(sparseArray.keyAt(i9))) != null && Q(view)) {
                androidx.transition.x xVar = (androidx.transition.x) c3465a.get(view2);
                androidx.transition.x xVar2 = (androidx.transition.x) c3465a2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.f11368W0.add(xVar);
                    this.f11370X0.add(xVar2);
                    c3465a.remove(view2);
                    c3465a2.remove(view);
                }
            }
        }
    }

    private void T(y.C3465a c3465a, y.C3465a c3465a2) {
        androidx.transition.x xVar;
        for (int size = c3465a.size() - 1; size >= 0; size--) {
            android.view.View view = (android.view.View) c3465a.h(size);
            if (view != null && Q(view) && (xVar = (androidx.transition.x) c3465a2.remove(view)) != null && Q(xVar.f11433b)) {
                this.f11368W0.add((androidx.transition.x) c3465a.j(size));
                this.f11370X0.add(xVar);
            }
        }
    }

    private void U(y.C3465a c3465a, y.C3465a c3465a2, y.f fVar, y.f fVar2) {
        android.view.View view;
        int q9 = fVar.q();
        for (int i9 = 0; i9 < q9; i9++) {
            android.view.View view2 = (android.view.View) fVar.s(i9);
            if (view2 != null && Q(view2) && (view = (android.view.View) fVar2.d(fVar.h(i9))) != null && Q(view)) {
                androidx.transition.x xVar = (androidx.transition.x) c3465a.get(view2);
                androidx.transition.x xVar2 = (androidx.transition.x) c3465a2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.f11368W0.add(xVar);
                    this.f11370X0.add(xVar2);
                    c3465a.remove(view2);
                    c3465a2.remove(view);
                }
            }
        }
    }

    private void V(y.C3465a c3465a, y.C3465a c3465a2, y.C3465a c3465a3, y.C3465a c3465a4) {
        android.view.View view;
        int size = c3465a3.size();
        for (int i9 = 0; i9 < size; i9++) {
            android.view.View view2 = (android.view.View) c3465a3.l(i9);
            if (view2 != null && Q(view2) && (view = (android.view.View) c3465a4.get(c3465a3.h(i9))) != null && Q(view)) {
                androidx.transition.x xVar = (androidx.transition.x) c3465a.get(view2);
                androidx.transition.x xVar2 = (androidx.transition.x) c3465a2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.f11368W0.add(xVar);
                    this.f11370X0.add(xVar2);
                    c3465a.remove(view2);
                    c3465a2.remove(view);
                }
            }
        }
    }

    private void W(androidx.transition.y yVar, androidx.transition.y yVar2) {
        y.C3465a c3465a = new y.C3465a(yVar.f11435a);
        y.C3465a c3465a2 = new y.C3465a(yVar2.f11435a);
        int i9 = 0;
        while (true) {
            int[] iArr = this.f11373Z;
            if (i9 >= iArr.length) {
                c(c3465a, c3465a2);
                return;
            }
            int i10 = iArr[i9];
            if (i10 == 1) {
                T(c3465a, c3465a2);
            } else if (i10 == 2) {
                V(c3465a, c3465a2, yVar.f11438d, yVar2.f11438d);
            } else if (i10 == 3) {
                S(c3465a, c3465a2, yVar.f11436b, yVar2.f11436b);
            } else if (i10 == 4) {
                U(c3465a, c3465a2, yVar.f11437c, yVar2.f11437c);
            }
            i9++;
        }
    }

    private void X(androidx.transition.AbstractC0880k abstractC0880k, androidx.transition.AbstractC0880k.g gVar, boolean z9) {
        androidx.transition.AbstractC0880k abstractC0880k2 = this.f11386f1;
        if (abstractC0880k2 != null) {
            abstractC0880k2.X(abstractC0880k, gVar, z9);
        }
        java.util.ArrayList arrayList = this.f11388g1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f11388g1.size();
        androidx.transition.AbstractC0880k.f[] fVarArr = this.f11372Y0;
        if (fVarArr == null) {
            fVarArr = new androidx.transition.AbstractC0880k.f[size];
        }
        this.f11372Y0 = null;
        androidx.transition.AbstractC0880k.f[] fVarArr2 = (androidx.transition.AbstractC0880k.f[]) this.f11388g1.toArray(fVarArr);
        for (int i9 = 0; i9 < size; i9++) {
            gVar.a(fVarArr2[i9], abstractC0880k, z9);
            fVarArr2[i9] = null;
        }
        this.f11372Y0 = fVarArr2;
    }

    private void c(y.C3465a c3465a, y.C3465a c3465a2) {
        for (int i9 = 0; i9 < c3465a.size(); i9++) {
            androidx.transition.x xVar = (androidx.transition.x) c3465a.l(i9);
            if (Q(xVar.f11433b)) {
                this.f11368W0.add(xVar);
                this.f11370X0.add(null);
            }
        }
        for (int i10 = 0; i10 < c3465a2.size(); i10++) {
            androidx.transition.x xVar2 = (androidx.transition.x) c3465a2.l(i10);
            if (Q(xVar2.f11433b)) {
                this.f11370X0.add(xVar2);
                this.f11368W0.add(null);
            }
        }
    }

    private static void d(androidx.transition.y yVar, android.view.View view, androidx.transition.x xVar) {
        yVar.f11435a.put(view, xVar);
        int id = view.getId();
        if (id >= 0) {
            if (yVar.f11436b.indexOfKey(id) >= 0) {
                yVar.f11436b.put(id, null);
            } else {
                yVar.f11436b.put(id, view);
            }
        }
        java.lang.String K9 = W.X.K(view);
        if (K9 != null) {
            if (yVar.f11438d.containsKey(K9)) {
                yVar.f11438d.put(K9, null);
            } else {
                yVar.f11438d.put(K9, view);
            }
        }
        if (view.getParent() instanceof android.widget.ListView) {
            android.widget.ListView listView = (android.widget.ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (yVar.f11437c.g(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    yVar.f11437c.j(itemIdAtPosition, view);
                    return;
                }
                android.view.View view2 = (android.view.View) yVar.f11437c.d(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    yVar.f11437c.j(itemIdAtPosition, null);
                }
            }
        }
    }

    private void e0(android.animation.Animator animator, y.C3465a c3465a) {
        if (animator != null) {
            animator.addListener(new androidx.transition.AbstractC0880k.b(c3465a));
            f(animator);
        }
    }

    private void h(android.view.View view, boolean z9) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        java.util.ArrayList arrayList = this.f11391i;
        if (arrayList == null || !arrayList.contains(java.lang.Integer.valueOf(id))) {
            java.util.ArrayList arrayList2 = this.f11393j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                java.util.ArrayList arrayList3 = this.f11395k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        if (((java.lang.Class) this.f11395k.get(i9)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof android.view.ViewGroup) {
                    androidx.transition.x xVar = new androidx.transition.x(view);
                    if (z9) {
                        k(xVar);
                    } else {
                        g(xVar);
                    }
                    xVar.f11434c.add(this);
                    j(xVar);
                    if (z9) {
                        d(this.f11401y, view, xVar);
                    } else {
                        d(this.f11369X, view, xVar);
                    }
                }
                if (view instanceof android.view.ViewGroup) {
                    java.util.ArrayList arrayList4 = this.f11398v;
                    if (arrayList4 == null || !arrayList4.contains(java.lang.Integer.valueOf(id))) {
                        java.util.ArrayList arrayList5 = this.f11399w;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            java.util.ArrayList arrayList6 = this.f11400x;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i10 = 0; i10 < size2; i10++) {
                                    if (((java.lang.Class) this.f11400x.get(i10)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
                            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                                h(viewGroup.getChildAt(i11), z9);
                            }
                        }
                    }
                }
            }
        }
    }

    androidx.transition.x A(android.view.View view, boolean z9) {
        androidx.transition.v vVar = this.f11371Y;
        if (vVar != null) {
            return vVar.A(view, z9);
        }
        java.util.ArrayList arrayList = z9 ? this.f11368W0 : this.f11370X0;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            }
            androidx.transition.x xVar = (androidx.transition.x) arrayList.get(i9);
            if (xVar == null) {
                return null;
            }
            if (xVar.f11433b == view) {
                break;
            }
            i9++;
        }
        if (i9 >= 0) {
            return (androidx.transition.x) (z9 ? this.f11370X0 : this.f11368W0).get(i9);
        }
        return null;
    }

    public java.lang.String B() {
        return this.f11375a;
    }

    public androidx.transition.AbstractC0876g D() {
        return this.f11396k1;
    }

    public androidx.transition.u F() {
        return null;
    }

    public final androidx.transition.AbstractC0880k G() {
        androidx.transition.v vVar = this.f11371Y;
        return vVar != null ? vVar.G() : this;
    }

    public long I() {
        return this.f11377b;
    }

    public java.util.List J() {
        return this.f11383e;
    }

    public java.util.List K() {
        return this.f11387g;
    }

    public java.util.List L() {
        return this.f11389h;
    }

    public java.util.List M() {
        return this.f11385f;
    }

    public java.lang.String[] N() {
        return null;
    }

    public androidx.transition.x O(android.view.View view, boolean z9) {
        androidx.transition.v vVar = this.f11371Y;
        if (vVar != null) {
            return vVar.O(view, z9);
        }
        return (androidx.transition.x) (z9 ? this.f11401y : this.f11369X).f11435a.get(view);
    }

    public boolean P(androidx.transition.x xVar, androidx.transition.x xVar2) {
        if (xVar != null && xVar2 != null) {
            java.lang.String[] N9 = N();
            if (N9 != null) {
                for (java.lang.String str : N9) {
                    if (R(xVar, xVar2, str)) {
                        return true;
                    }
                }
            } else {
                java.util.Iterator it = xVar.f11432a.keySet().iterator();
                while (it.hasNext()) {
                    if (R(xVar, xVar2, (java.lang.String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean Q(android.view.View view) {
        java.util.ArrayList arrayList;
        java.util.ArrayList arrayList2;
        int id = view.getId();
        java.util.ArrayList arrayList3 = this.f11391i;
        if (arrayList3 != null && arrayList3.contains(java.lang.Integer.valueOf(id))) {
            return false;
        }
        java.util.ArrayList arrayList4 = this.f11393j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        java.util.ArrayList arrayList5 = this.f11395k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (((java.lang.Class) this.f11395k.get(i9)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f11397l != null && W.X.K(view) != null && this.f11397l.contains(W.X.K(view))) {
            return false;
        }
        if ((this.f11383e.size() == 0 && this.f11385f.size() == 0 && (((arrayList = this.f11389h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f11387g) == null || arrayList2.isEmpty()))) || this.f11383e.contains(java.lang.Integer.valueOf(id)) || this.f11385f.contains(view)) {
            return true;
        }
        java.util.ArrayList arrayList6 = this.f11387g;
        if (arrayList6 != null && arrayList6.contains(W.X.K(view))) {
            return true;
        }
        if (this.f11389h != null) {
            for (int i10 = 0; i10 < this.f11389h.size(); i10++) {
                if (((java.lang.Class) this.f11389h.get(i10)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    void Y(androidx.transition.AbstractC0880k.g gVar, boolean z9) {
        X(this, gVar, z9);
    }

    public void Z(android.view.View view) {
        if (this.f11384e1) {
            return;
        }
        int size = this.f11376a1.size();
        android.animation.Animator[] animatorArr = (android.animation.Animator[]) this.f11376a1.toArray(this.f11378b1);
        this.f11378b1 = f11364l1;
        for (int i9 = size - 1; i9 >= 0; i9--) {
            android.animation.Animator animator = animatorArr[i9];
            animatorArr[i9] = null;
            animator.pause();
        }
        this.f11378b1 = animatorArr;
        Y(androidx.transition.AbstractC0880k.g.f11414d, false);
        this.f11382d1 = true;
    }

    public androidx.transition.AbstractC0880k a(androidx.transition.AbstractC0880k.f fVar) {
        if (this.f11388g1 == null) {
            this.f11388g1 = new java.util.ArrayList();
        }
        this.f11388g1.add(fVar);
        return this;
    }

    void a0(android.view.ViewGroup viewGroup) {
        androidx.transition.AbstractC0880k.d dVar;
        this.f11368W0 = new java.util.ArrayList();
        this.f11370X0 = new java.util.ArrayList();
        W(this.f11401y, this.f11369X);
        y.C3465a H9 = H();
        int size = H9.size();
        android.view.WindowId windowId = viewGroup.getWindowId();
        for (int i9 = size - 1; i9 >= 0; i9--) {
            android.animation.Animator animator = (android.animation.Animator) H9.h(i9);
            if (animator != null && (dVar = (androidx.transition.AbstractC0880k.d) H9.get(animator)) != null && dVar.f11405a != null && windowId.equals(dVar.f11408d)) {
                androidx.transition.x xVar = dVar.f11407c;
                android.view.View view = dVar.f11405a;
                androidx.transition.x O9 = O(view, true);
                androidx.transition.x A9 = A(view, true);
                if (O9 == null && A9 == null) {
                    A9 = (androidx.transition.x) this.f11369X.f11435a.get(view);
                }
                if ((O9 != null || A9 != null) && dVar.f11409e.P(xVar, A9)) {
                    dVar.f11409e.G().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        H9.remove(animator);
                    }
                }
            }
        }
        u(viewGroup, this.f11401y, this.f11369X, this.f11368W0, this.f11370X0);
        f0();
    }

    public androidx.transition.AbstractC0880k b(android.view.View view) {
        this.f11385f.add(view);
        return this;
    }

    public androidx.transition.AbstractC0880k b0(androidx.transition.AbstractC0880k.f fVar) {
        androidx.transition.AbstractC0880k abstractC0880k;
        java.util.ArrayList arrayList = this.f11388g1;
        if (arrayList != null) {
            if (!arrayList.remove(fVar) && (abstractC0880k = this.f11386f1) != null) {
                abstractC0880k.b0(fVar);
            }
            if (this.f11388g1.size() == 0) {
                this.f11388g1 = null;
            }
        }
        return this;
    }

    public androidx.transition.AbstractC0880k c0(android.view.View view) {
        this.f11385f.remove(view);
        return this;
    }

    protected void cancel() {
        int size = this.f11376a1.size();
        android.animation.Animator[] animatorArr = (android.animation.Animator[]) this.f11376a1.toArray(this.f11378b1);
        this.f11378b1 = f11364l1;
        for (int i9 = size - 1; i9 >= 0; i9--) {
            android.animation.Animator animator = animatorArr[i9];
            animatorArr[i9] = null;
            animator.cancel();
        }
        this.f11378b1 = animatorArr;
        Y(androidx.transition.AbstractC0880k.g.f11413c, false);
    }

    public void d0(android.view.View view) {
        if (this.f11382d1) {
            if (!this.f11384e1) {
                int size = this.f11376a1.size();
                android.animation.Animator[] animatorArr = (android.animation.Animator[]) this.f11376a1.toArray(this.f11378b1);
                this.f11378b1 = f11364l1;
                for (int i9 = size - 1; i9 >= 0; i9--) {
                    android.animation.Animator animator = animatorArr[i9];
                    animatorArr[i9] = null;
                    animator.resume();
                }
                this.f11378b1 = animatorArr;
                Y(androidx.transition.AbstractC0880k.g.f11415e, false);
            }
            this.f11382d1 = false;
        }
    }

    protected void f(android.animation.Animator animator) {
        if (animator == null) {
            v();
            return;
        }
        if (w() >= 0) {
            animator.setDuration(w());
        }
        if (I() >= 0) {
            animator.setStartDelay(I() + animator.getStartDelay());
        }
        if (y() != null) {
            animator.setInterpolator(y());
        }
        animator.addListener(new androidx.transition.AbstractC0880k.c());
        animator.start();
    }

    protected void f0() {
        m0();
        y.C3465a H9 = H();
        java.util.ArrayList arrayList = this.f11390h1;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            android.animation.Animator animator = (android.animation.Animator) obj;
            if (H9.containsKey(animator)) {
                m0();
                e0(animator, H9);
            }
        }
        this.f11390h1.clear();
        v();
    }

    public abstract void g(androidx.transition.x xVar);

    public androidx.transition.AbstractC0880k g0(long j9) {
        this.f11379c = j9;
        return this;
    }

    public void h0(androidx.transition.AbstractC0880k.e eVar) {
        this.f11392i1 = eVar;
    }

    public androidx.transition.AbstractC0880k i0(android.animation.TimeInterpolator timeInterpolator) {
        this.f11381d = timeInterpolator;
        return this;
    }

    void j(androidx.transition.x xVar) {
    }

    public void j0(androidx.transition.AbstractC0876g abstractC0876g) {
        if (abstractC0876g == null) {
            this.f11396k1 = f11366n1;
        } else {
            this.f11396k1 = abstractC0876g;
        }
    }

    public abstract void k(androidx.transition.x xVar);

    public void k0(androidx.transition.u uVar) {
    }

    public androidx.transition.AbstractC0880k l0(long j9) {
        this.f11377b = j9;
        return this;
    }

    protected void m0() {
        if (this.f11380c1 == 0) {
            Y(androidx.transition.AbstractC0880k.g.f11411a, false);
            this.f11384e1 = false;
        }
        this.f11380c1++;
    }

    java.lang.String n0(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(java.lang.Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f11379c != -1) {
            sb.append("dur(");
            sb.append(this.f11379c);
            sb.append(") ");
        }
        if (this.f11377b != -1) {
            sb.append("dly(");
            sb.append(this.f11377b);
            sb.append(") ");
        }
        if (this.f11381d != null) {
            sb.append("interp(");
            sb.append(this.f11381d);
            sb.append(") ");
        }
        if (this.f11383e.size() > 0 || this.f11385f.size() > 0) {
            sb.append("tgts(");
            if (this.f11383e.size() > 0) {
                for (int i9 = 0; i9 < this.f11383e.size(); i9++) {
                    if (i9 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f11383e.get(i9));
                }
            }
            if (this.f11385f.size() > 0) {
                for (int i10 = 0; i10 < this.f11385f.size(); i10++) {
                    if (i10 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f11385f.get(i10));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    void p(android.view.ViewGroup viewGroup, boolean z9) {
        java.util.ArrayList arrayList;
        java.util.ArrayList arrayList2;
        y.C3465a c3465a;
        q(z9);
        if ((this.f11383e.size() > 0 || this.f11385f.size() > 0) && (((arrayList = this.f11387g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f11389h) == null || arrayList2.isEmpty()))) {
            for (int i9 = 0; i9 < this.f11383e.size(); i9++) {
                android.view.View findViewById = viewGroup.findViewById(((java.lang.Integer) this.f11383e.get(i9)).intValue());
                if (findViewById != null) {
                    androidx.transition.x xVar = new androidx.transition.x(findViewById);
                    if (z9) {
                        k(xVar);
                    } else {
                        g(xVar);
                    }
                    xVar.f11434c.add(this);
                    j(xVar);
                    if (z9) {
                        d(this.f11401y, findViewById, xVar);
                    } else {
                        d(this.f11369X, findViewById, xVar);
                    }
                }
            }
            for (int i10 = 0; i10 < this.f11385f.size(); i10++) {
                android.view.View view = (android.view.View) this.f11385f.get(i10);
                androidx.transition.x xVar2 = new androidx.transition.x(view);
                if (z9) {
                    k(xVar2);
                } else {
                    g(xVar2);
                }
                xVar2.f11434c.add(this);
                j(xVar2);
                if (z9) {
                    d(this.f11401y, view, xVar2);
                } else {
                    d(this.f11369X, view, xVar2);
                }
            }
        } else {
            h(viewGroup, z9);
        }
        if (z9 || (c3465a = this.f11394j1) == null) {
            return;
        }
        int size = c3465a.size();
        java.util.ArrayList arrayList3 = new java.util.ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList3.add((android.view.View) this.f11401y.f11438d.remove((java.lang.String) this.f11394j1.h(i11)));
        }
        for (int i12 = 0; i12 < size; i12++) {
            android.view.View view2 = (android.view.View) arrayList3.get(i12);
            if (view2 != null) {
                this.f11401y.f11438d.put((java.lang.String) this.f11394j1.l(i12), view2);
            }
        }
    }

    void q(boolean z9) {
        if (z9) {
            this.f11401y.f11435a.clear();
            this.f11401y.f11436b.clear();
            this.f11401y.f11437c.b();
        } else {
            this.f11369X.f11435a.clear();
            this.f11369X.f11436b.clear();
            this.f11369X.f11437c.b();
        }
    }

    @Override // 
    /* renamed from: s */
    public androidx.transition.AbstractC0880k clone() {
        try {
            androidx.transition.AbstractC0880k abstractC0880k = (androidx.transition.AbstractC0880k) super.clone();
            abstractC0880k.f11390h1 = new java.util.ArrayList();
            abstractC0880k.f11401y = new androidx.transition.y();
            abstractC0880k.f11369X = new androidx.transition.y();
            abstractC0880k.f11368W0 = null;
            abstractC0880k.f11370X0 = null;
            abstractC0880k.f11386f1 = this;
            abstractC0880k.f11388g1 = null;
            return abstractC0880k;
        } catch (java.lang.CloneNotSupportedException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    public android.animation.Animator t(android.view.ViewGroup viewGroup, androidx.transition.x xVar, androidx.transition.x xVar2) {
        return null;
    }

    public java.lang.String toString() {
        return n0("");
    }

    void u(android.view.ViewGroup viewGroup, androidx.transition.y yVar, androidx.transition.y yVar2, java.util.ArrayList arrayList, java.util.ArrayList arrayList2) {
        android.view.View view;
        android.animation.Animator animator;
        androidx.transition.x xVar;
        android.view.View view2;
        android.animation.Animator animator2;
        y.C3465a H9 = H();
        android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
        int size = arrayList.size();
        G().getClass();
        for (int i9 = 0; i9 < size; i9++) {
            androidx.transition.x xVar2 = (androidx.transition.x) arrayList.get(i9);
            androidx.transition.x xVar3 = (androidx.transition.x) arrayList2.get(i9);
            if (xVar2 != null && !xVar2.f11434c.contains(this)) {
                xVar2 = null;
            }
            if (xVar3 != null && !xVar3.f11434c.contains(this)) {
                xVar3 = null;
            }
            if ((xVar2 != null || xVar3 != null) && (xVar2 == null || xVar3 == null || P(xVar2, xVar3))) {
                android.animation.Animator t9 = t(viewGroup, xVar2, xVar3);
                if (t9 != null) {
                    if (xVar3 != null) {
                        android.view.View view3 = xVar3.f11433b;
                        java.lang.String[] N9 = N();
                        if (N9 != null && N9.length > 0) {
                            xVar = new androidx.transition.x(view3);
                            androidx.transition.x xVar4 = (androidx.transition.x) yVar2.f11435a.get(view3);
                            if (xVar4 != null) {
                                int i10 = 0;
                                while (i10 < N9.length) {
                                    java.util.Map map = xVar.f11432a;
                                    java.lang.String[] strArr = N9;
                                    java.lang.String str = strArr[i10];
                                    map.put(str, xVar4.f11432a.get(str));
                                    i10++;
                                    N9 = strArr;
                                }
                            }
                            int size2 = H9.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size2) {
                                    view2 = view3;
                                    animator2 = t9;
                                    break;
                                }
                                androidx.transition.AbstractC0880k.d dVar = (androidx.transition.AbstractC0880k.d) H9.get((android.animation.Animator) H9.h(i11));
                                if (dVar.f11407c != null && dVar.f11405a == view3) {
                                    view2 = view3;
                                    if (dVar.f11406b.equals(B()) && dVar.f11407c.equals(xVar)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i11++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = t9;
                            xVar = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = xVar2.f11433b;
                        animator = t9;
                        xVar = null;
                    }
                    if (animator != null) {
                        H9.put(animator, new androidx.transition.AbstractC0880k.d(view, B(), this, viewGroup.getWindowId(), xVar, animator));
                        this.f11390h1.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i12 = 0; i12 < sparseIntArray.size(); i12++) {
                androidx.transition.AbstractC0880k.d dVar2 = (androidx.transition.AbstractC0880k.d) H9.get((android.animation.Animator) this.f11390h1.get(sparseIntArray.keyAt(i12)));
                dVar2.f11410f.setStartDelay((sparseIntArray.valueAt(i12) - Long.MAX_VALUE) + dVar2.f11410f.getStartDelay());
            }
        }
    }

    protected void v() {
        int i9 = this.f11380c1 - 1;
        this.f11380c1 = i9;
        if (i9 == 0) {
            Y(androidx.transition.AbstractC0880k.g.f11412b, false);
            for (int i10 = 0; i10 < this.f11401y.f11437c.q(); i10++) {
                android.view.View view = (android.view.View) this.f11401y.f11437c.s(i10);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i11 = 0; i11 < this.f11369X.f11437c.q(); i11++) {
                android.view.View view2 = (android.view.View) this.f11369X.f11437c.s(i11);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f11384e1 = true;
        }
    }

    public long w() {
        return this.f11379c;
    }

    public androidx.transition.AbstractC0880k.e x() {
        return this.f11392i1;
    }

    public android.animation.TimeInterpolator y() {
        return this.f11381d;
    }
}
