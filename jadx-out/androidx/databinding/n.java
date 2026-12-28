package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class n extends androidx.databinding.a {

    /* renamed from: Z, reason: collision with root package name */
    private static final int f9347Z = 8;

    /* renamed from: X, reason: collision with root package name */
    protected boolean f9353X;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Runnable f9354b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9355c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f9356d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.databinding.o[] f9357e;

    /* renamed from: f, reason: collision with root package name */
    private final android.view.View f9358f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.databinding.c f9359g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9360h;

    /* renamed from: i, reason: collision with root package name */
    private android.view.Choreographer f9361i;

    /* renamed from: j, reason: collision with root package name */
    private final android.view.Choreographer.FrameCallback f9362j;

    /* renamed from: k, reason: collision with root package name */
    private android.os.Handler f9363k;

    /* renamed from: l, reason: collision with root package name */
    protected final androidx.databinding.DataBindingComponent f9364l;

    /* renamed from: v, reason: collision with root package name */
    private androidx.databinding.n f9365v;

    /* renamed from: w, reason: collision with root package name */
    private androidx.lifecycle.r f9366w;

    /* renamed from: x, reason: collision with root package name */
    private androidx.databinding.n.k f9367x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f9368y;

    /* renamed from: Y, reason: collision with root package name */
    static int f9345Y = android.os.Build.VERSION.SDK_INT;

    /* renamed from: W0, reason: collision with root package name */
    private static final boolean f9343W0 = true;

    /* renamed from: X0, reason: collision with root package name */
    private static final androidx.databinding.d f9344X0 = new androidx.databinding.n.a();

    /* renamed from: Y0, reason: collision with root package name */
    private static final androidx.databinding.d f9346Y0 = new androidx.databinding.n.b();

    /* renamed from: Z0, reason: collision with root package name */
    private static final androidx.databinding.d f9348Z0 = new androidx.databinding.n.c();

    /* renamed from: a1, reason: collision with root package name */
    private static final androidx.databinding.d f9349a1 = new androidx.databinding.n.d();

    /* renamed from: b1, reason: collision with root package name */
    private static final androidx.databinding.c.a f9350b1 = new androidx.databinding.n.e();

    /* renamed from: c1, reason: collision with root package name */
    private static final java.lang.ref.ReferenceQueue f9351c1 = new java.lang.ref.ReferenceQueue();

    /* renamed from: d1, reason: collision with root package name */
    private static final android.view.View.OnAttachStateChangeListener f9352d1 = new androidx.databinding.n.f();

    class a implements androidx.databinding.d {
        a() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.o a(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            return new androidx.databinding.n.C0161n(nVar, i9, referenceQueue).f();
        }
    }

    class b implements androidx.databinding.d {
        b() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.o a(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            return new androidx.databinding.n.l(nVar, i9, referenceQueue).e();
        }
    }

    class c implements androidx.databinding.d {
        c() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.o a(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            return new androidx.databinding.n.m(nVar, i9, referenceQueue).e();
        }
    }

    class d implements androidx.databinding.d {
        d() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.o a(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            return new androidx.databinding.n.j(nVar, i9, referenceQueue).g();
        }
    }

    class e extends androidx.databinding.c.a {
        e() {
        }

        @Override // androidx.databinding.c.a
        public /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2, int i9, java.lang.Object obj3) {
            android.support.v4.media.session.b.a(obj);
            b(null, (androidx.databinding.n) obj2, i9, (java.lang.Void) obj3);
        }

        public void b(androidx.databinding.l lVar, androidx.databinding.n nVar, int i9, java.lang.Void r42) {
            if (i9 == 1) {
                throw null;
            }
            if (i9 == 2) {
                throw null;
            }
            if (i9 == 3) {
                throw null;
            }
        }
    }

    class f implements android.view.View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(android.view.View view) {
            androidx.databinding.n.B(view).f9354b.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(android.view.View view) {
        }
    }

    class g implements java.lang.Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                androidx.databinding.n.this.f9355c = false;
            }
            androidx.databinding.n.P();
            if (androidx.databinding.n.this.f9358f.isAttachedToWindow()) {
                androidx.databinding.n.this.z();
            } else {
                androidx.databinding.n.this.f9358f.removeOnAttachStateChangeListener(androidx.databinding.n.f9352d1);
                androidx.databinding.n.this.f9358f.addOnAttachStateChangeListener(androidx.databinding.n.f9352d1);
            }
        }
    }

    class h implements android.view.Choreographer.FrameCallback {
        h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j9) {
            androidx.databinding.n.this.f9354b.run();
        }
    }

    protected static class i {
    }

    private static class j implements androidx.databinding.k, androidx.lifecycle.B {

        /* renamed from: a, reason: collision with root package name */
        final androidx.databinding.o f9371a;

        /* renamed from: b, reason: collision with root package name */
        java.lang.ref.WeakReference f9372b = null;

        public j(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            this.f9371a = new androidx.databinding.o(nVar, i9, this, referenceQueue);
        }

        private androidx.lifecycle.r f() {
            java.lang.ref.WeakReference weakReference = this.f9372b;
            if (weakReference == null) {
                return null;
            }
            return (androidx.lifecycle.r) weakReference.get();
        }

        @Override // androidx.databinding.k
        public void a(androidx.lifecycle.r rVar) {
            androidx.lifecycle.r f9 = f();
            androidx.lifecycle.AbstractC0865x abstractC0865x = (androidx.lifecycle.AbstractC0865x) this.f9371a.b();
            if (abstractC0865x != null) {
                if (f9 != null) {
                    abstractC0865x.n(this);
                }
                if (rVar != null) {
                    abstractC0865x.i(rVar, this);
                }
            }
            if (rVar != null) {
                this.f9372b = new java.lang.ref.WeakReference(rVar);
            }
        }

        @Override // androidx.lifecycle.B
        public void d(java.lang.Object obj) {
            androidx.databinding.n a9 = this.f9371a.a();
            if (a9 != null) {
                androidx.databinding.o oVar = this.f9371a;
                a9.D(oVar.f9378b, oVar.b(), 0);
            }
        }

        @Override // androidx.databinding.k
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(androidx.lifecycle.AbstractC0865x abstractC0865x) {
            androidx.lifecycle.r f9 = f();
            if (f9 != null) {
                abstractC0865x.i(f9, this);
            }
        }

        public androidx.databinding.o g() {
            return this.f9371a;
        }

        @Override // androidx.databinding.k
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(androidx.lifecycle.AbstractC0865x abstractC0865x) {
            abstractC0865x.n(this);
        }
    }

    static class k implements androidx.lifecycle.InterfaceC0859q {

        /* renamed from: a, reason: collision with root package name */
        final java.lang.ref.WeakReference f9373a;

        /* synthetic */ k(androidx.databinding.n nVar, androidx.databinding.n.a aVar) {
            this(nVar);
        }

        @androidx.lifecycle.C(androidx.lifecycle.AbstractC0853k.a.ON_START)
        public void onStart() {
            androidx.databinding.n nVar = (androidx.databinding.n) this.f9373a.get();
            if (nVar != null) {
                nVar.z();
            }
        }

        private k(androidx.databinding.n nVar) {
            this.f9373a = new java.lang.ref.WeakReference(nVar);
        }
    }

    private static class l extends androidx.databinding.i.a implements androidx.databinding.k {

        /* renamed from: a, reason: collision with root package name */
        final androidx.databinding.o f9374a;

        public l(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            this.f9374a = new androidx.databinding.o(nVar, i9, this, referenceQueue);
        }

        @Override // androidx.databinding.k
        public void a(androidx.lifecycle.r rVar) {
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void b(java.lang.Object obj) {
            android.support.v4.media.session.b.a(obj);
            f(null);
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void c(java.lang.Object obj) {
            android.support.v4.media.session.b.a(obj);
            d(null);
        }

        public void d(androidx.databinding.i iVar) {
            iVar.F1(this);
        }

        public androidx.databinding.o e() {
            return this.f9374a;
        }

        public void f(androidx.databinding.i iVar) {
            iVar.E(this);
        }
    }

    private static class m extends androidx.databinding.j.a implements androidx.databinding.k {

        /* renamed from: a, reason: collision with root package name */
        final androidx.databinding.o f9375a;

        public m(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            this.f9375a = new androidx.databinding.o(nVar, i9, this, referenceQueue);
        }

        @Override // androidx.databinding.k
        public void a(androidx.lifecycle.r rVar) {
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void b(java.lang.Object obj) {
            android.support.v4.media.session.b.a(obj);
            f(null);
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void c(java.lang.Object obj) {
            android.support.v4.media.session.b.a(obj);
            d(null);
        }

        public void d(androidx.databinding.j jVar) {
            jVar.a(this);
        }

        public androidx.databinding.o e() {
            return this.f9375a;
        }

        public void f(androidx.databinding.j jVar) {
            jVar.b(this);
        }
    }

    /* renamed from: androidx.databinding.n$n, reason: collision with other inner class name */
    private static class C0161n extends androidx.databinding.g.a implements androidx.databinding.k {

        /* renamed from: a, reason: collision with root package name */
        final androidx.databinding.o f9376a;

        public C0161n(androidx.databinding.n nVar, int i9, java.lang.ref.ReferenceQueue referenceQueue) {
            this.f9376a = new androidx.databinding.o(nVar, i9, this, referenceQueue);
        }

        @Override // androidx.databinding.k
        public void a(androidx.lifecycle.r rVar) {
        }

        @Override // androidx.databinding.g.a
        public void d(androidx.databinding.g gVar, int i9) {
            androidx.databinding.n a9 = this.f9376a.a();
            if (a9 != null && ((androidx.databinding.g) this.f9376a.b()) == gVar) {
                a9.D(this.f9376a.f9378b, gVar, i9);
            }
        }

        @Override // androidx.databinding.k
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(androidx.databinding.g gVar) {
            gVar.i(this);
        }

        public androidx.databinding.o f() {
            return this.f9376a;
        }

        @Override // androidx.databinding.k
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(androidx.databinding.g gVar) {
            gVar.l(this);
        }
    }

    protected n(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View view, int i9) {
        this.f9354b = new androidx.databinding.n.g();
        this.f9355c = false;
        this.f9356d = false;
        this.f9364l = dataBindingComponent;
        this.f9357e = new androidx.databinding.o[i9];
        this.f9358f = view;
        if (android.os.Looper.myLooper() == null) {
            throw new java.lang.IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f9343W0) {
            this.f9361i = android.view.Choreographer.getInstance();
            this.f9362j = new androidx.databinding.n.h();
        } else {
            this.f9362j = null;
            this.f9363k = new android.os.Handler(android.os.Looper.myLooper());
        }
    }

    static androidx.databinding.n B(android.view.View view) {
        if (view != null) {
            return (androidx.databinding.n) view.getTag(d0.AbstractC1893a.f23297a);
        }
        return null;
    }

    protected static androidx.databinding.n F(android.view.LayoutInflater layoutInflater, int i9, android.view.ViewGroup viewGroup, boolean z9, java.lang.Object obj) {
        return androidx.databinding.f.e(layoutInflater, i9, viewGroup, z9, v(obj));
    }

    private static boolean H(java.lang.String str, int i9) {
        int length = str.length();
        if (length == i9) {
            return false;
        }
        while (i9 < length) {
            if (!java.lang.Character.isDigit(str.charAt(i9))) {
                return false;
            }
            i9++;
        }
        return true;
    }

    private static void I(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View view, java.lang.Object[] objArr, androidx.databinding.n.i iVar, android.util.SparseIntArray sparseIntArray, boolean z9) {
        int id;
        int i9;
        if (B(view) != null) {
            return;
        }
        java.lang.Object tag = view.getTag();
        java.lang.String str = tag instanceof java.lang.String ? (java.lang.String) tag : null;
        int i10 = 0;
        boolean z10 = true;
        if (z9 && str != null && str.startsWith("layout")) {
            int lastIndexOf = str.lastIndexOf(95);
            if (lastIndexOf > 0) {
                int i11 = lastIndexOf + 1;
                if (H(str, i11)) {
                    int N9 = N(str, i11);
                    if (objArr[N9] == null) {
                        objArr[N9] = view;
                    }
                }
            }
            z10 = false;
        } else {
            if (str != null && str.startsWith("binding_")) {
                int N10 = N(str, f9347Z);
                if (objArr[N10] == null) {
                    objArr[N10] = view;
                }
            }
            z10 = false;
        }
        if (!z10 && (id = view.getId()) > 0 && sparseIntArray != null && (i9 = sparseIntArray.get(id, -1)) >= 0 && objArr[i9] == null) {
            objArr[i9] = view;
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (i10 < childCount) {
                androidx.databinding.DataBindingComponent dataBindingComponent2 = dataBindingComponent;
                java.lang.Object[] objArr2 = objArr;
                androidx.databinding.n.i iVar2 = iVar;
                android.util.SparseIntArray sparseIntArray2 = sparseIntArray;
                I(dataBindingComponent2, viewGroup.getChildAt(i10), objArr2, iVar2, sparseIntArray2, false);
                i10++;
                dataBindingComponent = dataBindingComponent2;
                objArr = objArr2;
                iVar = iVar2;
                sparseIntArray = sparseIntArray2;
            }
        }
    }

    protected static java.lang.Object[] J(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View view, int i9, androidx.databinding.n.i iVar, android.util.SparseIntArray sparseIntArray) {
        java.lang.Object[] objArr = new java.lang.Object[i9];
        I(dataBindingComponent, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    private static int N(java.lang.String str, int i9) {
        int i10 = 0;
        while (i9 < str.length()) {
            i10 = (i10 * 10) + (str.charAt(i9) - '0');
            i9++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P() {
        while (true) {
            java.lang.ref.Reference poll = f9351c1.poll();
            if (poll == null) {
                return;
            }
            if (poll instanceof androidx.databinding.o) {
                ((androidx.databinding.o) poll).e();
            }
        }
    }

    protected static boolean U(java.lang.Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private static androidx.databinding.DataBindingComponent v(java.lang.Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof androidx.databinding.DataBindingComponent) {
            return (androidx.databinding.DataBindingComponent) obj;
        }
        throw new java.lang.IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void y() {
        if (this.f9360h) {
            T();
            return;
        }
        if (E()) {
            this.f9360h = true;
            this.f9356d = false;
            androidx.databinding.c cVar = this.f9359g;
            if (cVar != null) {
                cVar.d(this, 1, null);
                if (this.f9356d) {
                    this.f9359g.d(this, 2, null);
                }
            }
            if (!this.f9356d) {
                w();
                androidx.databinding.c cVar2 = this.f9359g;
                if (cVar2 != null) {
                    cVar2.d(this, 3, null);
                }
            }
            this.f9360h = false;
        }
    }

    public android.view.View C() {
        return this.f9358f;
    }

    protected void D(int i9, java.lang.Object obj, int i10) {
        if (this.f9368y || this.f9353X || !K(i9, obj, i10)) {
            return;
        }
        T();
    }

    public abstract boolean E();

    protected abstract boolean K(int i9, java.lang.Object obj, int i10);

    protected void R(int i9, java.lang.Object obj, androidx.databinding.d dVar) {
        if (obj == null) {
            return;
        }
        androidx.databinding.o oVar = this.f9357e[i9];
        if (oVar == null) {
            oVar = dVar.a(this, i9, f9351c1);
            this.f9357e[i9] = oVar;
            androidx.lifecycle.r rVar = this.f9366w;
            if (rVar != null) {
                oVar.c(rVar);
            }
        }
        oVar.d(obj);
    }

    protected void T() {
        androidx.databinding.n nVar = this.f9365v;
        if (nVar != null) {
            nVar.T();
            return;
        }
        androidx.lifecycle.r rVar = this.f9366w;
        if (rVar == null || rVar.getLifecycle().b().b(androidx.lifecycle.AbstractC0853k.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f9355c) {
                        return;
                    }
                    this.f9355c = true;
                    if (f9343W0) {
                        this.f9361i.postFrameCallback(this.f9362j);
                    } else {
                        this.f9363k.post(this.f9354b);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void W(androidx.lifecycle.r rVar) {
        if (rVar instanceof androidx.fragment.app.Fragment) {
            android.util.Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        androidx.lifecycle.r rVar2 = this.f9366w;
        if (rVar2 == rVar) {
            return;
        }
        if (rVar2 != null) {
            rVar2.getLifecycle().d(this.f9367x);
        }
        this.f9366w = rVar;
        if (rVar != null) {
            if (this.f9367x == null) {
                this.f9367x = new androidx.databinding.n.k(this, null);
            }
            rVar.getLifecycle().a(this.f9367x);
        }
        for (androidx.databinding.o oVar : this.f9357e) {
            if (oVar != null) {
                oVar.c(rVar);
            }
        }
    }

    protected void Y(android.view.View view) {
        view.setTag(d0.AbstractC1893a.f23297a, this);
    }

    protected boolean Z(int i9) {
        androidx.databinding.o oVar = this.f9357e[i9];
        if (oVar != null) {
            return oVar.e();
        }
        return false;
    }

    protected boolean d0(int i9, androidx.lifecycle.AbstractC0865x abstractC0865x) {
        this.f9368y = true;
        try {
            return f0(i9, abstractC0865x, f9349a1);
        } finally {
            this.f9368y = false;
        }
    }

    protected boolean f0(int i9, java.lang.Object obj, androidx.databinding.d dVar) {
        if (obj == null) {
            return Z(i9);
        }
        androidx.databinding.o oVar = this.f9357e[i9];
        if (oVar == null) {
            R(i9, obj, dVar);
            return true;
        }
        if (oVar.b() == obj) {
            return false;
        }
        Z(i9);
        R(i9, obj, dVar);
        return true;
    }

    protected abstract void w();

    public void z() {
        androidx.databinding.n nVar = this.f9365v;
        if (nVar == null) {
            y();
        } else {
            nVar.z();
        }
    }

    protected n(java.lang.Object obj, android.view.View view, int i9) {
        this(v(obj), view, i9);
    }
}
