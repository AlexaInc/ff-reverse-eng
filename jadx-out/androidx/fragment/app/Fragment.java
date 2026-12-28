package androidx.fragment.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Fragment implements F0.f, android.content.ComponentCallbacks, android.view.View.OnCreateContextMenuListener, androidx.lifecycle.b0, androidx.lifecycle.InterfaceC0851i, androidx.lifecycle.r {

    /* renamed from: F1, reason: collision with root package name */
    static final java.lang.Object f9884F1 = new java.lang.Object();

    /* renamed from: A1, reason: collision with root package name */
    F0.e f9885A1;

    /* renamed from: B1, reason: collision with root package name */
    private int f9886B1;

    /* renamed from: W0, reason: collision with root package name */
    androidx.fragment.app.FragmentManager f9890W0;

    /* renamed from: X, reason: collision with root package name */
    boolean f9891X;

    /* renamed from: X0, reason: collision with root package name */
    androidx.fragment.app.m f9892X0;

    /* renamed from: Y, reason: collision with root package name */
    boolean f9893Y;

    /* renamed from: Z, reason: collision with root package name */
    int f9895Z;

    /* renamed from: Z0, reason: collision with root package name */
    androidx.fragment.app.Fragment f9896Z0;

    /* renamed from: a1, reason: collision with root package name */
    int f9898a1;

    /* renamed from: b, reason: collision with root package name */
    android.os.Bundle f9899b;

    /* renamed from: b1, reason: collision with root package name */
    int f9900b1;

    /* renamed from: c, reason: collision with root package name */
    android.util.SparseArray f9901c;

    /* renamed from: c1, reason: collision with root package name */
    java.lang.String f9902c1;

    /* renamed from: d, reason: collision with root package name */
    android.os.Bundle f9903d;

    /* renamed from: d1, reason: collision with root package name */
    boolean f9904d1;

    /* renamed from: e, reason: collision with root package name */
    java.lang.Boolean f9905e;

    /* renamed from: e1, reason: collision with root package name */
    boolean f9906e1;

    /* renamed from: f1, reason: collision with root package name */
    boolean f9908f1;

    /* renamed from: g, reason: collision with root package name */
    android.os.Bundle f9909g;

    /* renamed from: g1, reason: collision with root package name */
    boolean f9910g1;

    /* renamed from: h, reason: collision with root package name */
    androidx.fragment.app.Fragment f9911h;

    /* renamed from: h1, reason: collision with root package name */
    boolean f9912h1;

    /* renamed from: j, reason: collision with root package name */
    int f9915j;

    /* renamed from: j1, reason: collision with root package name */
    private boolean f9916j1;

    /* renamed from: k1, reason: collision with root package name */
    android.view.ViewGroup f9918k1;

    /* renamed from: l, reason: collision with root package name */
    boolean f9919l;

    /* renamed from: l1, reason: collision with root package name */
    android.view.View f9920l1;

    /* renamed from: m1, reason: collision with root package name */
    boolean f9921m1;

    /* renamed from: o1, reason: collision with root package name */
    androidx.fragment.app.Fragment.j f9923o1;

    /* renamed from: p1, reason: collision with root package name */
    android.os.Handler f9924p1;

    /* renamed from: r1, reason: collision with root package name */
    boolean f9926r1;

    /* renamed from: s1, reason: collision with root package name */
    android.view.LayoutInflater f9927s1;

    /* renamed from: t1, reason: collision with root package name */
    boolean f9928t1;

    /* renamed from: u1, reason: collision with root package name */
    public java.lang.String f9929u1;

    /* renamed from: v, reason: collision with root package name */
    boolean f9930v;

    /* renamed from: w, reason: collision with root package name */
    boolean f9932w;

    /* renamed from: w1, reason: collision with root package name */
    androidx.lifecycle.C0861t f9933w1;

    /* renamed from: x, reason: collision with root package name */
    boolean f9934x;

    /* renamed from: x1, reason: collision with root package name */
    androidx.fragment.app.D f9935x1;

    /* renamed from: y, reason: collision with root package name */
    boolean f9936y;

    /* renamed from: z1, reason: collision with root package name */
    androidx.lifecycle.X.c f9938z1;

    /* renamed from: a, reason: collision with root package name */
    int f9897a = -1;

    /* renamed from: f, reason: collision with root package name */
    java.lang.String f9907f = java.util.UUID.randomUUID().toString();

    /* renamed from: i, reason: collision with root package name */
    java.lang.String f9913i = null;

    /* renamed from: k, reason: collision with root package name */
    private java.lang.Boolean f9917k = null;

    /* renamed from: Y0, reason: collision with root package name */
    androidx.fragment.app.FragmentManager f9894Y0 = new androidx.fragment.app.u();

    /* renamed from: i1, reason: collision with root package name */
    boolean f9914i1 = true;

    /* renamed from: n1, reason: collision with root package name */
    boolean f9922n1 = true;

    /* renamed from: q1, reason: collision with root package name */
    java.lang.Runnable f9925q1 = new androidx.fragment.app.Fragment.b();

    /* renamed from: v1, reason: collision with root package name */
    androidx.lifecycle.AbstractC0853k.b f9931v1 = androidx.lifecycle.AbstractC0853k.b.RESUMED;

    /* renamed from: y1, reason: collision with root package name */
    androidx.lifecycle.A f9937y1 = new androidx.lifecycle.A();

    /* renamed from: C1, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f9887C1 = new java.util.concurrent.atomic.AtomicInteger();

    /* renamed from: D1, reason: collision with root package name */
    private final java.util.ArrayList f9888D1 = new java.util.ArrayList();

    /* renamed from: E1, reason: collision with root package name */
    private final androidx.fragment.app.Fragment.m f9889E1 = new androidx.fragment.app.Fragment.c();

    @android.annotation.SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements android.os.Parcelable {

        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<androidx.fragment.app.Fragment.SavedState> CREATOR = new androidx.fragment.app.Fragment.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        final android.os.Bundle f9939a;

        class a implements android.os.Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.fragment.app.Fragment.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.fragment.app.Fragment.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.fragment.app.Fragment.SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
                return new androidx.fragment.app.Fragment.SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public androidx.fragment.app.Fragment.SavedState[] newArray(int i9) {
                return new androidx.fragment.app.Fragment.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            android.os.Bundle readBundle = parcel.readBundle();
            this.f9939a = readBundle;
            if (classLoader == null || readBundle == null) {
                return;
            }
            readBundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            parcel.writeBundle(this.f9939a);
        }
    }

    class a extends androidx.activity.result.ActivityResultLauncher {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.atomic.AtomicReference f9940a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ j.AbstractC2289a f9941b;

        a(java.util.concurrent.atomic.AtomicReference atomicReference, j.AbstractC2289a abstractC2289a) {
            this.f9940a = atomicReference;
            this.f9941b = abstractC2289a;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void b(java.lang.Object obj, androidx.core.app.c cVar) {
            androidx.activity.result.ActivityResultLauncher activityResultLauncher = (androidx.activity.result.ActivityResultLauncher) this.f9940a.get();
            if (activityResultLauncher == null) {
                throw new java.lang.IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            activityResultLauncher.b(obj, cVar);
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void c() {
            androidx.activity.result.ActivityResultLauncher activityResultLauncher = (androidx.activity.result.ActivityResultLauncher) this.f9940a.getAndSet(null);
            if (activityResultLauncher != null) {
                activityResultLauncher.c();
            }
        }
    }

    class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.fragment.app.Fragment.this.I1();
        }
    }

    class c extends androidx.fragment.app.Fragment.m {
        c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.m
        void a() {
            androidx.fragment.app.Fragment.this.f9885A1.c();
            androidx.lifecycle.M.c(androidx.fragment.app.Fragment.this);
        }
    }

    class d implements java.lang.Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.fragment.app.Fragment.this.e(false);
        }
    }

    class e implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.F f9946a;

        e(androidx.fragment.app.F f9) {
            this.f9946a = f9;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9946a.g();
        }
    }

    class f extends androidx.fragment.app.j {
        f() {
        }

        @Override // androidx.fragment.app.j
        public android.view.View e(int i9) {
            android.view.View view = androidx.fragment.app.Fragment.this.f9920l1;
            if (view != null) {
                return view.findViewById(i9);
            }
            throw new java.lang.IllegalStateException("Fragment " + androidx.fragment.app.Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.j
        public boolean f() {
            return androidx.fragment.app.Fragment.this.f9920l1 != null;
        }
    }

    class g implements androidx.lifecycle.InterfaceC0857o {
        g() {
        }

        @Override // androidx.lifecycle.InterfaceC0857o
        public void d(androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a aVar) {
            android.view.View view;
            if (aVar != androidx.lifecycle.AbstractC0853k.a.ON_STOP || (view = androidx.fragment.app.Fragment.this.f9920l1) == null) {
                return;
            }
            androidx.fragment.app.Fragment.k.a(view);
        }
    }

    class h implements v.InterfaceC3331a {
        h() {
        }

        @Override // v.InterfaceC3331a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public i.AbstractC2096c apply(java.lang.Void r32) {
            androidx.fragment.app.Fragment fragment = androidx.fragment.app.Fragment.this;
            java.lang.Object obj = fragment.f9892X0;
            return obj instanceof i.d ? ((i.d) obj).h() : fragment.s1().h();
        }
    }

    class i extends androidx.fragment.app.Fragment.m {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ v.InterfaceC3331a f9951a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.atomic.AtomicReference f9952b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ j.AbstractC2289a f9953c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ i.InterfaceC2094a f9954d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(v.InterfaceC3331a interfaceC3331a, java.util.concurrent.atomic.AtomicReference atomicReference, j.AbstractC2289a abstractC2289a, i.InterfaceC2094a interfaceC2094a) {
            super(null);
            this.f9951a = interfaceC3331a;
            this.f9952b = atomicReference;
            this.f9953c = abstractC2289a;
            this.f9954d = interfaceC2094a;
        }

        @Override // androidx.fragment.app.Fragment.m
        void a() {
            java.lang.String l9 = androidx.fragment.app.Fragment.this.l();
            this.f9952b.set(((i.AbstractC2096c) this.f9951a.apply(null)).l(l9, androidx.fragment.app.Fragment.this, this.f9953c, this.f9954d));
        }
    }

    static class j {

        /* renamed from: a, reason: collision with root package name */
        android.view.View f9956a;

        /* renamed from: b, reason: collision with root package name */
        boolean f9957b;

        /* renamed from: c, reason: collision with root package name */
        int f9958c;

        /* renamed from: d, reason: collision with root package name */
        int f9959d;

        /* renamed from: e, reason: collision with root package name */
        int f9960e;

        /* renamed from: f, reason: collision with root package name */
        int f9961f;

        /* renamed from: g, reason: collision with root package name */
        int f9962g;

        /* renamed from: h, reason: collision with root package name */
        java.util.ArrayList f9963h;

        /* renamed from: i, reason: collision with root package name */
        java.util.ArrayList f9964i;

        /* renamed from: j, reason: collision with root package name */
        java.lang.Object f9965j = null;

        /* renamed from: k, reason: collision with root package name */
        java.lang.Object f9966k;

        /* renamed from: l, reason: collision with root package name */
        java.lang.Object f9967l;

        /* renamed from: m, reason: collision with root package name */
        java.lang.Object f9968m;

        /* renamed from: n, reason: collision with root package name */
        java.lang.Object f9969n;

        /* renamed from: o, reason: collision with root package name */
        java.lang.Object f9970o;

        /* renamed from: p, reason: collision with root package name */
        java.lang.Boolean f9971p;

        /* renamed from: q, reason: collision with root package name */
        java.lang.Boolean f9972q;

        /* renamed from: r, reason: collision with root package name */
        float f9973r;

        /* renamed from: s, reason: collision with root package name */
        android.view.View f9974s;

        /* renamed from: t, reason: collision with root package name */
        boolean f9975t;

        j() {
            java.lang.Object obj = androidx.fragment.app.Fragment.f9884F1;
            this.f9966k = obj;
            this.f9967l = null;
            this.f9968m = obj;
            this.f9969n = null;
            this.f9970o = obj;
            this.f9973r = 1.0f;
            this.f9974s = null;
        }
    }

    static class k {
        static void a(android.view.View view) {
            view.cancelPendingInputEvents();
        }
    }

    public static class l extends java.lang.RuntimeException {
        public l(java.lang.String str, java.lang.Exception exc) {
            super(str, exc);
        }
    }

    private static abstract class m {
        private m() {
        }

        abstract void a();

        /* synthetic */ m(androidx.fragment.app.Fragment.b bVar) {
            this();
        }
    }

    public Fragment() {
        Y();
    }

    private int E() {
        androidx.lifecycle.AbstractC0853k.b bVar = this.f9931v1;
        return (bVar == androidx.lifecycle.AbstractC0853k.b.INITIALIZED || this.f9896Z0 == null) ? bVar.ordinal() : java.lang.Math.min(bVar.ordinal(), this.f9896Z0.E());
    }

    private androidx.fragment.app.Fragment V(boolean z9) {
        java.lang.String str;
        if (z9) {
            o0.C3027c.i(this);
        }
        androidx.fragment.app.Fragment fragment = this.f9911h;
        if (fragment != null) {
            return fragment;
        }
        androidx.fragment.app.FragmentManager fragmentManager = this.f9890W0;
        if (fragmentManager == null || (str = this.f9913i) == null) {
            return null;
        }
        return fragmentManager.d0(str);
    }

    private void Y() {
        this.f9933w1 = new androidx.lifecycle.C0861t(this);
        this.f9885A1 = F0.e.a(this);
        this.f9938z1 = null;
        if (this.f9888D1.contains(this.f9889E1)) {
            return;
        }
        r1(this.f9889E1);
    }

    public static androidx.fragment.app.Fragment a0(android.content.Context context, java.lang.String str, android.os.Bundle bundle) {
        try {
            androidx.fragment.app.Fragment fragment = (androidx.fragment.app.Fragment) androidx.fragment.app.l.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.z1(bundle);
            return fragment;
        } catch (java.lang.IllegalAccessException e9) {
            throw new androidx.fragment.app.Fragment.l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e9);
        } catch (java.lang.InstantiationException e10) {
            throw new androidx.fragment.app.Fragment.l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (java.lang.NoSuchMethodException e11) {
            throw new androidx.fragment.app.Fragment.l("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e11);
        } catch (java.lang.reflect.InvocationTargetException e12) {
            throw new androidx.fragment.app.Fragment.l("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e12);
        }
    }

    private androidx.fragment.app.Fragment.j j() {
        if (this.f9923o1 == null) {
            this.f9923o1 = new androidx.fragment.app.Fragment.j();
        }
        return this.f9923o1;
    }

    private androidx.activity.result.ActivityResultLauncher p1(j.AbstractC2289a abstractC2289a, v.InterfaceC3331a interfaceC3331a, i.InterfaceC2094a interfaceC2094a) {
        if (this.f9897a <= 1) {
            java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
            r1(new androidx.fragment.app.Fragment.i(interfaceC3331a, atomicReference, abstractC2289a, interfaceC2094a));
            return new androidx.fragment.app.Fragment.a(atomicReference, abstractC2289a);
        }
        throw new java.lang.IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    private void r1(androidx.fragment.app.Fragment.m mVar) {
        if (this.f9897a >= 0) {
            mVar.a();
        } else {
            this.f9888D1.add(mVar);
        }
    }

    private void w1() {
        if (androidx.fragment.app.FragmentManager.F0(3)) {
            android.util.Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f9920l1 != null) {
            x1(this.f9899b);
        }
        this.f9899b = null;
    }

    androidx.core.app.A A() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public void A0(boolean z9) {
    }

    void A1(android.view.View view) {
        j().f9974s = view;
    }

    android.view.View B() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f9974s;
    }

    public void B0(android.app.Activity activity, android.util.AttributeSet attributeSet, android.os.Bundle bundle) {
        this.f9916j1 = true;
    }

    public void B1(boolean z9) {
        if (this.f9912h1 != z9) {
            this.f9912h1 = z9;
            if (!b0() || c0()) {
                return;
            }
            this.f9892X0.z();
        }
    }

    public final java.lang.Object C() {
        androidx.fragment.app.m mVar = this.f9892X0;
        if (mVar == null) {
            return null;
        }
        return mVar.t();
    }

    public void C0(android.content.Context context, android.util.AttributeSet attributeSet, android.os.Bundle bundle) {
        this.f9916j1 = true;
        androidx.fragment.app.m mVar = this.f9892X0;
        android.app.Activity g9 = mVar == null ? null : mVar.g();
        if (g9 != null) {
            this.f9916j1 = false;
            B0(g9, attributeSet, bundle);
        }
    }

    void C1(int i9) {
        if (this.f9923o1 == null && i9 == 0) {
            return;
        }
        j();
        this.f9923o1.f9962g = i9;
    }

    public android.view.LayoutInflater D(android.os.Bundle bundle) {
        androidx.fragment.app.m mVar = this.f9892X0;
        if (mVar == null) {
            throw new java.lang.IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        android.view.LayoutInflater x9 = mVar.x();
        W.AbstractC0699u.a(x9, this.f9894Y0.t0());
        return x9;
    }

    public void D0(boolean z9) {
    }

    void D1(boolean z9) {
        if (this.f9923o1 == null) {
            return;
        }
        j().f9957b = z9;
    }

    public boolean E0(android.view.MenuItem menuItem) {
        return false;
    }

    void E1(float f9) {
        j().f9973r = f9;
    }

    int F() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f9962g;
    }

    public void F0(android.view.Menu menu) {
    }

    public void F1(boolean z9) {
        o0.C3027c.j(this);
        this.f9908f1 = z9;
        androidx.fragment.app.FragmentManager fragmentManager = this.f9890W0;
        if (fragmentManager == null) {
            this.f9910g1 = true;
        } else if (z9) {
            fragmentManager.j(this);
        } else {
            fragmentManager.Z0(this);
        }
    }

    public final androidx.fragment.app.Fragment G() {
        return this.f9896Z0;
    }

    public void G0() {
        this.f9916j1 = true;
    }

    void G1(java.util.ArrayList arrayList, java.util.ArrayList arrayList2) {
        j();
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        jVar.f9963h = arrayList;
        jVar.f9964i = arrayList2;
    }

    public final androidx.fragment.app.FragmentManager H() {
        androidx.fragment.app.FragmentManager fragmentManager = this.f9890W0;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new java.lang.IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void H0(boolean z9) {
    }

    public void H1(android.content.Intent intent, int i9, android.os.Bundle bundle) {
        if (this.f9892X0 != null) {
            H().N0(this, intent, i9, bundle);
            return;
        }
        throw new java.lang.IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    boolean I() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return false;
        }
        return jVar.f9957b;
    }

    public void I0(android.view.Menu menu) {
    }

    public void I1() {
        if (this.f9923o1 == null || !j().f9975t) {
            return;
        }
        if (this.f9892X0 == null) {
            j().f9975t = false;
        } else if (android.os.Looper.myLooper() != this.f9892X0.p().getLooper()) {
            this.f9892X0.p().postAtFrontOfQueue(new androidx.fragment.app.Fragment.d());
        } else {
            e(true);
        }
    }

    int J() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f9960e;
    }

    public void J0(boolean z9) {
    }

    int K() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f9961f;
    }

    public void K0(int i9, java.lang.String[] strArr, int[] iArr) {
    }

    float L() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return 1.0f;
        }
        return jVar.f9973r;
    }

    public void L0() {
        this.f9916j1 = true;
    }

    public java.lang.Object M() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        java.lang.Object obj = jVar.f9968m;
        return obj == f9884F1 ? z() : obj;
    }

    public void M0(android.os.Bundle bundle) {
    }

    public final android.content.res.Resources N() {
        return t1().getResources();
    }

    public void N0() {
        this.f9916j1 = true;
    }

    public final boolean O() {
        o0.C3027c.h(this);
        return this.f9908f1;
    }

    public void O0() {
        this.f9916j1 = true;
    }

    public java.lang.Object P() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        java.lang.Object obj = jVar.f9966k;
        return obj == f9884F1 ? w() : obj;
    }

    public void P0(android.view.View view, android.os.Bundle bundle) {
    }

    public java.lang.Object Q() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f9969n;
    }

    public void Q0(android.os.Bundle bundle) {
        this.f9916j1 = true;
    }

    public java.lang.Object R() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        java.lang.Object obj = jVar.f9970o;
        return obj == f9884F1 ? Q() : obj;
    }

    void R0(android.os.Bundle bundle) {
        this.f9894Y0.P0();
        this.f9897a = 3;
        this.f9916j1 = false;
        k0(bundle);
        if (this.f9916j1) {
            w1();
            this.f9894Y0.w();
        } else {
            throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    java.util.ArrayList S() {
        java.util.ArrayList arrayList;
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        return (jVar == null || (arrayList = jVar.f9963h) == null) ? new java.util.ArrayList() : arrayList;
    }

    void S0() {
        java.util.ArrayList arrayList = this.f9888D1;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            ((androidx.fragment.app.Fragment.m) obj).a();
        }
        this.f9888D1.clear();
        this.f9894Y0.l(this.f9892X0, h(), this);
        this.f9897a = 0;
        this.f9916j1 = false;
        n0(this.f9892X0.j());
        if (this.f9916j1) {
            this.f9890W0.G(this);
            this.f9894Y0.x();
        } else {
            throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    java.util.ArrayList T() {
        java.util.ArrayList arrayList;
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        return (jVar == null || (arrayList = jVar.f9964i) == null) ? new java.util.ArrayList() : arrayList;
    }

    void T0(android.content.res.Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public final java.lang.String U(int i9) {
        return N().getString(i9);
    }

    boolean U0(android.view.MenuItem menuItem) {
        if (this.f9904d1) {
            return false;
        }
        if (p0(menuItem)) {
            return true;
        }
        return this.f9894Y0.z(menuItem);
    }

    void V0(android.os.Bundle bundle) {
        this.f9894Y0.P0();
        this.f9897a = 1;
        this.f9916j1 = false;
        this.f9933w1.a(new androidx.fragment.app.Fragment.g());
        this.f9885A1.d(bundle);
        q0(bundle);
        this.f9928t1 = true;
        if (this.f9916j1) {
            this.f9933w1.i(androidx.lifecycle.AbstractC0853k.a.ON_CREATE);
            return;
        }
        throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onCreate()");
    }

    public android.view.View W() {
        return this.f9920l1;
    }

    boolean W0(android.view.Menu menu, android.view.MenuInflater menuInflater) {
        boolean z9 = false;
        if (this.f9904d1) {
            return false;
        }
        if (this.f9912h1 && this.f9914i1) {
            t0(menu, menuInflater);
            z9 = true;
        }
        return this.f9894Y0.B(menu, menuInflater) | z9;
    }

    public androidx.lifecycle.AbstractC0865x X() {
        return this.f9937y1;
    }

    void X0(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        this.f9894Y0.P0();
        this.f9893Y = true;
        this.f9935x1 = new androidx.fragment.app.D(this, m());
        android.view.View u02 = u0(layoutInflater, viewGroup, bundle);
        this.f9920l1 = u02;
        if (u02 == null) {
            if (this.f9935x1.d()) {
                throw new java.lang.IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f9935x1 = null;
        } else {
            this.f9935x1.c();
            androidx.lifecycle.c0.a(this.f9920l1, this.f9935x1);
            androidx.lifecycle.d0.a(this.f9920l1, this.f9935x1);
            F0.g.a(this.f9920l1, this.f9935x1);
            this.f9937y1.o(this.f9935x1);
        }
    }

    void Y0() {
        this.f9894Y0.C();
        this.f9933w1.i(androidx.lifecycle.AbstractC0853k.a.ON_DESTROY);
        this.f9897a = 0;
        this.f9916j1 = false;
        this.f9928t1 = false;
        v0();
        if (this.f9916j1) {
            return;
        }
        throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onDestroy()");
    }

    void Z() {
        Y();
        this.f9929u1 = this.f9907f;
        this.f9907f = java.util.UUID.randomUUID().toString();
        this.f9919l = false;
        this.f9930v = false;
        this.f9934x = false;
        this.f9936y = false;
        this.f9891X = false;
        this.f9895Z = 0;
        this.f9890W0 = null;
        this.f9894Y0 = new androidx.fragment.app.u();
        this.f9892X0 = null;
        this.f9898a1 = 0;
        this.f9900b1 = 0;
        this.f9902c1 = null;
        this.f9904d1 = false;
        this.f9906e1 = false;
    }

    void Z0() {
        this.f9894Y0.D();
        if (this.f9920l1 != null && this.f9935x1.getLifecycle().b().b(androidx.lifecycle.AbstractC0853k.b.CREATED)) {
            this.f9935x1.a(androidx.lifecycle.AbstractC0853k.a.ON_DESTROY);
        }
        this.f9897a = 1;
        this.f9916j1 = false;
        x0();
        if (this.f9916j1) {
            androidx.loader.app.a.b(this).d();
            this.f9893Y = false;
        } else {
            throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    void a1() {
        this.f9897a = -1;
        this.f9916j1 = false;
        y0();
        this.f9927s1 = null;
        if (this.f9916j1) {
            if (this.f9894Y0.E0()) {
                return;
            }
            this.f9894Y0.C();
            this.f9894Y0 = new androidx.fragment.app.u();
            return;
        }
        throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onDetach()");
    }

    public final boolean b0() {
        return this.f9892X0 != null && this.f9919l;
    }

    android.view.LayoutInflater b1(android.os.Bundle bundle) {
        android.view.LayoutInflater z02 = z0(bundle);
        this.f9927s1 = z02;
        return z02;
    }

    public final boolean c0() {
        if (this.f9904d1) {
            return true;
        }
        androidx.fragment.app.FragmentManager fragmentManager = this.f9890W0;
        return fragmentManager != null && fragmentManager.I0(this.f9896Z0);
    }

    void c1() {
        onLowMemory();
    }

    final boolean d0() {
        return this.f9895Z > 0;
    }

    void d1(boolean z9) {
        D0(z9);
    }

    void e(boolean z9) {
        android.view.ViewGroup viewGroup;
        androidx.fragment.app.FragmentManager fragmentManager;
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar != null) {
            jVar.f9975t = false;
        }
        if (this.f9920l1 == null || (viewGroup = this.f9918k1) == null || (fragmentManager = this.f9890W0) == null) {
            return;
        }
        androidx.fragment.app.F n9 = androidx.fragment.app.F.n(viewGroup, fragmentManager);
        n9.p();
        if (z9) {
            this.f9892X0.p().post(new androidx.fragment.app.Fragment.e(n9));
        } else {
            n9.g();
        }
        android.os.Handler handler = this.f9924p1;
        if (handler != null) {
            handler.removeCallbacks(this.f9925q1);
            this.f9924p1 = null;
        }
    }

    public final boolean e0() {
        if (!this.f9914i1) {
            return false;
        }
        androidx.fragment.app.FragmentManager fragmentManager = this.f9890W0;
        return fragmentManager == null || fragmentManager.J0(this.f9896Z0);
    }

    boolean e1(android.view.MenuItem menuItem) {
        if (this.f9904d1) {
            return false;
        }
        if (this.f9912h1 && this.f9914i1 && E0(menuItem)) {
            return true;
        }
        return this.f9894Y0.I(menuItem);
    }

    public final boolean equals(java.lang.Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.lifecycle.InterfaceC0851i
    public androidx.lifecycle.X.c f() {
        android.app.Application application;
        if (this.f9890W0 == null) {
            throw new java.lang.IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f9938z1 == null) {
            android.content.Context applicationContext = t1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof android.content.ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof android.app.Application) {
                    application = (android.app.Application) applicationContext;
                    break;
                }
                applicationContext = ((android.content.ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && androidx.fragment.app.FragmentManager.F0(3)) {
                android.util.Log.d("FragmentManager", "Could not find Application instance from Context " + t1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f9938z1 = new androidx.lifecycle.P(application, this, s());
        }
        return this.f9938z1;
    }

    boolean f0() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return false;
        }
        return jVar.f9975t;
    }

    void f1(android.view.Menu menu) {
        if (this.f9904d1) {
            return;
        }
        if (this.f9912h1 && this.f9914i1) {
            F0(menu);
        }
        this.f9894Y0.J(menu);
    }

    @Override // androidx.lifecycle.InterfaceC0851i
    public t0.AbstractC3253a g() {
        android.app.Application application;
        android.content.Context applicationContext = t1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof android.content.ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof android.app.Application) {
                application = (android.app.Application) applicationContext;
                break;
            }
            applicationContext = ((android.content.ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && androidx.fragment.app.FragmentManager.F0(3)) {
            android.util.Log.d("FragmentManager", "Could not find Application instance from Context " + t1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        t0.C3254b c3254b = new t0.C3254b();
        if (application != null) {
            c3254b.c(androidx.lifecycle.X.a.f10280g, application);
        }
        c3254b.c(androidx.lifecycle.M.f10248a, this);
        c3254b.c(androidx.lifecycle.M.f10249b, this);
        if (s() != null) {
            c3254b.c(androidx.lifecycle.M.f10250c, s());
        }
        return c3254b;
    }

    public final boolean g0() {
        return this.f9930v;
    }

    void g1() {
        this.f9894Y0.L();
        if (this.f9920l1 != null) {
            this.f9935x1.a(androidx.lifecycle.AbstractC0853k.a.ON_PAUSE);
        }
        this.f9933w1.i(androidx.lifecycle.AbstractC0853k.a.ON_PAUSE);
        this.f9897a = 6;
        this.f9916j1 = false;
        G0();
        if (this.f9916j1) {
            return;
        }
        throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onPause()");
    }

    @Override // androidx.lifecycle.r
    public androidx.lifecycle.AbstractC0853k getLifecycle() {
        return this.f9933w1;
    }

    androidx.fragment.app.j h() {
        return new androidx.fragment.app.Fragment.f();
    }

    public final boolean h0() {
        return this.f9897a >= 7;
    }

    void h1(boolean z9) {
        H0(z9);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void i(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(java.lang.Integer.toHexString(this.f9898a1));
        printWriter.print(" mContainerId=#");
        printWriter.print(java.lang.Integer.toHexString(this.f9900b1));
        printWriter.print(" mTag=");
        printWriter.println(this.f9902c1);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f9897a);
        printWriter.print(" mWho=");
        printWriter.print(this.f9907f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f9895Z);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f9919l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f9930v);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f9934x);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f9936y);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f9904d1);
        printWriter.print(" mDetached=");
        printWriter.print(this.f9906e1);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f9914i1);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f9912h1);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f9908f1);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f9922n1);
        if (this.f9890W0 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f9890W0);
        }
        if (this.f9892X0 != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f9892X0);
        }
        if (this.f9896Z0 != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f9896Z0);
        }
        if (this.f9909g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f9909g);
        }
        if (this.f9899b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f9899b);
        }
        if (this.f9901c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f9901c);
        }
        if (this.f9903d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f9903d);
        }
        androidx.fragment.app.Fragment V8 = V(false);
        if (V8 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(V8);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f9915j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(I());
        if (v() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(v());
        }
        if (y() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(y());
        }
        if (J() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(J());
        }
        if (K() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(K());
        }
        if (this.f9918k1 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f9918k1);
        }
        if (this.f9920l1 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f9920l1);
        }
        if (q() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(q());
        }
        if (u() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f9894Y0 + ":");
        this.f9894Y0.V(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean i0() {
        androidx.fragment.app.FragmentManager fragmentManager = this.f9890W0;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.M0();
    }

    boolean i1(android.view.Menu menu) {
        boolean z9 = false;
        if (this.f9904d1) {
            return false;
        }
        if (this.f9912h1 && this.f9914i1) {
            I0(menu);
            z9 = true;
        }
        return this.f9894Y0.N(menu) | z9;
    }

    void j0() {
        this.f9894Y0.P0();
    }

    void j1() {
        boolean K02 = this.f9890W0.K0(this);
        java.lang.Boolean bool = this.f9917k;
        if (bool == null || bool.booleanValue() != K02) {
            this.f9917k = java.lang.Boolean.valueOf(K02);
            J0(K02);
            this.f9894Y0.O();
        }
    }

    androidx.fragment.app.Fragment k(java.lang.String str) {
        return str.equals(this.f9907f) ? this : this.f9894Y0.h0(str);
    }

    public void k0(android.os.Bundle bundle) {
        this.f9916j1 = true;
    }

    void k1() {
        this.f9894Y0.P0();
        this.f9894Y0.Z(true);
        this.f9897a = 7;
        this.f9916j1 = false;
        L0();
        if (!this.f9916j1) {
            throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onResume()");
        }
        androidx.lifecycle.C0861t c0861t = this.f9933w1;
        androidx.lifecycle.AbstractC0853k.a aVar = androidx.lifecycle.AbstractC0853k.a.ON_RESUME;
        c0861t.i(aVar);
        if (this.f9920l1 != null) {
            this.f9935x1.a(aVar);
        }
        this.f9894Y0.P();
    }

    java.lang.String l() {
        return "fragment_" + this.f9907f + "_rq#" + this.f9887C1.getAndIncrement();
    }

    public void l0(int i9, int i10, android.content.Intent intent) {
        if (androidx.fragment.app.FragmentManager.F0(2)) {
            android.util.Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i9 + " resultCode: " + i10 + " data: " + intent);
        }
    }

    void l1(android.os.Bundle bundle) {
        M0(bundle);
        this.f9885A1.e(bundle);
        android.os.Bundle d12 = this.f9894Y0.d1();
        if (d12 != null) {
            bundle.putParcelable("android:support:fragments", d12);
        }
    }

    @Override // androidx.lifecycle.b0
    public androidx.lifecycle.a0 m() {
        if (this.f9890W0 == null) {
            throw new java.lang.IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (E() != androidx.lifecycle.AbstractC0853k.b.INITIALIZED.ordinal()) {
            return this.f9890W0.A0(this);
        }
        throw new java.lang.IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public void m0(android.app.Activity activity) {
        this.f9916j1 = true;
    }

    void m1() {
        this.f9894Y0.P0();
        this.f9894Y0.Z(true);
        this.f9897a = 5;
        this.f9916j1 = false;
        N0();
        if (!this.f9916j1) {
            throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onStart()");
        }
        androidx.lifecycle.C0861t c0861t = this.f9933w1;
        androidx.lifecycle.AbstractC0853k.a aVar = androidx.lifecycle.AbstractC0853k.a.ON_START;
        c0861t.i(aVar);
        if (this.f9920l1 != null) {
            this.f9935x1.a(aVar);
        }
        this.f9894Y0.Q();
    }

    public final androidx.fragment.app.AbstractActivityC0842h n() {
        androidx.fragment.app.m mVar = this.f9892X0;
        if (mVar == null) {
            return null;
        }
        return (androidx.fragment.app.AbstractActivityC0842h) mVar.g();
    }

    public void n0(android.content.Context context) {
        this.f9916j1 = true;
        androidx.fragment.app.m mVar = this.f9892X0;
        android.app.Activity g9 = mVar == null ? null : mVar.g();
        if (g9 != null) {
            this.f9916j1 = false;
            m0(g9);
        }
    }

    void n1() {
        this.f9894Y0.S();
        if (this.f9920l1 != null) {
            this.f9935x1.a(androidx.lifecycle.AbstractC0853k.a.ON_STOP);
        }
        this.f9933w1.i(androidx.lifecycle.AbstractC0853k.a.ON_STOP);
        this.f9897a = 4;
        this.f9916j1 = false;
        O0();
        if (this.f9916j1) {
            return;
        }
        throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onStop()");
    }

    public boolean o() {
        java.lang.Boolean bool;
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null || (bool = jVar.f9972q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void o0(androidx.fragment.app.Fragment fragment) {
    }

    void o1() {
        P0(this.f9920l1, this.f9899b);
        this.f9894Y0.T();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        this.f9916j1 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(android.view.ContextMenu contextMenu, android.view.View view, android.view.ContextMenu.ContextMenuInfo contextMenuInfo) {
        s1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f9916j1 = true;
    }

    public boolean p() {
        java.lang.Boolean bool;
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null || (bool = jVar.f9971p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean p0(android.view.MenuItem menuItem) {
        return false;
    }

    android.view.View q() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f9956a;
    }

    public void q0(android.os.Bundle bundle) {
        this.f9916j1 = true;
        v1(bundle);
        if (this.f9894Y0.L0(1)) {
            return;
        }
        this.f9894Y0.A();
    }

    public final androidx.activity.result.ActivityResultLauncher q1(j.AbstractC2289a abstractC2289a, i.InterfaceC2094a interfaceC2094a) {
        return p1(abstractC2289a, new androidx.fragment.app.Fragment.h(), interfaceC2094a);
    }

    @Override // F0.f
    public final F0.d r() {
        return this.f9885A1.b();
    }

    public android.view.animation.Animation r0(int i9, boolean z9, int i10) {
        return null;
    }

    public final android.os.Bundle s() {
        return this.f9909g;
    }

    public android.animation.Animator s0(int i9, boolean z9, int i10) {
        return null;
    }

    public final androidx.fragment.app.AbstractActivityC0842h s1() {
        androidx.fragment.app.AbstractActivityC0842h n9 = n();
        if (n9 != null) {
            return n9;
        }
        throw new java.lang.IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public void startActivityForResult(android.content.Intent intent, int i9) {
        H1(intent, i9, null);
    }

    public final androidx.fragment.app.FragmentManager t() {
        if (this.f9892X0 != null) {
            return this.f9894Y0;
        }
        throw new java.lang.IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public void t0(android.view.Menu menu, android.view.MenuInflater menuInflater) {
    }

    public final android.content.Context t1() {
        android.content.Context u9 = u();
        if (u9 != null) {
            return u9;
        }
        throw new java.lang.IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f9907f);
        if (this.f9898a1 != 0) {
            sb.append(" id=0x");
            sb.append(java.lang.Integer.toHexString(this.f9898a1));
        }
        if (this.f9902c1 != null) {
            sb.append(" tag=");
            sb.append(this.f9902c1);
        }
        sb.append(")");
        return sb.toString();
    }

    public android.content.Context u() {
        androidx.fragment.app.m mVar = this.f9892X0;
        if (mVar == null) {
            return null;
        }
        return mVar.j();
    }

    public android.view.View u0(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        int i9 = this.f9886B1;
        if (i9 != 0) {
            return layoutInflater.inflate(i9, viewGroup, false);
        }
        return null;
    }

    public final android.view.View u1() {
        android.view.View W8 = W();
        if (W8 != null) {
            return W8;
        }
        throw new java.lang.IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    int v() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f9958c;
    }

    public void v0() {
        this.f9916j1 = true;
    }

    void v1(android.os.Bundle bundle) {
        android.os.Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.f9894Y0.b1(parcelable);
        this.f9894Y0.A();
    }

    public java.lang.Object w() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f9965j;
    }

    public void w0() {
    }

    androidx.core.app.A x() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public void x0() {
        this.f9916j1 = true;
    }

    final void x1(android.os.Bundle bundle) {
        android.util.SparseArray<android.os.Parcelable> sparseArray = this.f9901c;
        if (sparseArray != null) {
            this.f9920l1.restoreHierarchyState(sparseArray);
            this.f9901c = null;
        }
        if (this.f9920l1 != null) {
            this.f9935x1.e(this.f9903d);
            this.f9903d = null;
        }
        this.f9916j1 = false;
        Q0(bundle);
        if (this.f9916j1) {
            if (this.f9920l1 != null) {
                this.f9935x1.a(androidx.lifecycle.AbstractC0853k.a.ON_CREATE);
            }
        } else {
            throw new androidx.fragment.app.H("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    int y() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f9959d;
    }

    public void y0() {
        this.f9916j1 = true;
    }

    void y1(int i9, int i10, int i11, int i12) {
        if (this.f9923o1 == null && i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            return;
        }
        j().f9958c = i9;
        j().f9959d = i10;
        j().f9960e = i11;
        j().f9961f = i12;
    }

    public java.lang.Object z() {
        androidx.fragment.app.Fragment.j jVar = this.f9923o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f9967l;
    }

    public android.view.LayoutInflater z0(android.os.Bundle bundle) {
        return D(bundle);
    }

    public void z1(android.os.Bundle bundle) {
        if (this.f9890W0 != null && i0()) {
            throw new java.lang.IllegalStateException("Fragment already added and state has been saved");
        }
        this.f9909g = bundle;
    }
}
