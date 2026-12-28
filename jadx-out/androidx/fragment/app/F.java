package androidx.fragment.app;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class F {

    /* renamed from: a, reason: collision with root package name */
    private final android.view.ViewGroup f9855a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.ArrayList f9856b = new java.util.ArrayList();

    /* renamed from: c, reason: collision with root package name */
    final java.util.ArrayList f9857c = new java.util.ArrayList();

    /* renamed from: d, reason: collision with root package name */
    boolean f9858d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f9859e = false;

    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.F.d f9860a;

        a(androidx.fragment.app.F.d dVar) {
            this.f9860a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (androidx.fragment.app.F.this.f9856b.contains(this.f9860a)) {
                this.f9860a.e().a(this.f9860a.f().f9920l1);
            }
        }
    }

    class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.F.d f9862a;

        b(androidx.fragment.app.F.d dVar) {
            this.f9862a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.fragment.app.F.this.f9856b.remove(this.f9862a);
            androidx.fragment.app.F.this.f9857c.remove(this.f9862a);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9864a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9865b;

        static {
            int[] iArr = new int[androidx.fragment.app.F.e.b.values().length];
            f9865b = iArr;
            try {
                iArr[androidx.fragment.app.F.e.b.ADDING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f9865b[androidx.fragment.app.F.e.b.REMOVING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f9865b[androidx.fragment.app.F.e.b.NONE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[androidx.fragment.app.F.e.c.values().length];
            f9864a = iArr2;
            try {
                iArr2[androidx.fragment.app.F.e.c.REMOVED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f9864a[androidx.fragment.app.F.e.c.VISIBLE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f9864a[androidx.fragment.app.F.e.c.GONE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f9864a[androidx.fragment.app.F.e.c.INVISIBLE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    private static class d extends androidx.fragment.app.F.e {

        /* renamed from: h, reason: collision with root package name */
        private final androidx.fragment.app.x f9866h;

        d(androidx.fragment.app.F.e.c cVar, androidx.fragment.app.F.e.b bVar, androidx.fragment.app.x xVar, R.d dVar) {
            super(cVar, bVar, xVar.k(), dVar);
            this.f9866h = xVar;
        }

        @Override // androidx.fragment.app.F.e
        public void c() {
            super.c();
            this.f9866h.m();
        }

        @Override // androidx.fragment.app.F.e
        void l() {
            if (g() != androidx.fragment.app.F.e.b.ADDING) {
                if (g() == androidx.fragment.app.F.e.b.REMOVING) {
                    androidx.fragment.app.Fragment k9 = this.f9866h.k();
                    android.view.View u12 = k9.u1();
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        android.util.Log.v("FragmentManager", "Clearing focus " + u12.findFocus() + " on view " + u12 + " for Fragment " + k9);
                    }
                    u12.clearFocus();
                    return;
                }
                return;
            }
            androidx.fragment.app.Fragment k10 = this.f9866h.k();
            android.view.View findFocus = k10.f9920l1.findFocus();
            if (findFocus != null) {
                k10.A1(findFocus);
                if (androidx.fragment.app.FragmentManager.F0(2)) {
                    android.util.Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k10);
                }
            }
            android.view.View u13 = f().u1();
            if (u13.getParent() == null) {
                this.f9866h.b();
                u13.setAlpha(0.0f);
            }
            if (u13.getAlpha() == 0.0f && u13.getVisibility() == 0) {
                u13.setVisibility(4);
            }
            u13.setAlpha(k10.L());
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        private androidx.fragment.app.F.e.c f9867a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.fragment.app.F.e.b f9868b;

        /* renamed from: c, reason: collision with root package name */
        private final androidx.fragment.app.Fragment f9869c;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.List f9870d = new java.util.ArrayList();

        /* renamed from: e, reason: collision with root package name */
        private final java.util.HashSet f9871e = new java.util.HashSet();

        /* renamed from: f, reason: collision with root package name */
        private boolean f9872f = false;

        /* renamed from: g, reason: collision with root package name */
        private boolean f9873g = false;

        class a implements R.d.a {
            a() {
            }

            @Override // R.d.a
            public void a() {
                androidx.fragment.app.F.e.this.b();
            }
        }

        enum b {
            NONE,
            ADDING,
            REMOVING
        }

        enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            static androidx.fragment.app.F.e.c b(int i9) {
                if (i9 == 0) {
                    return VISIBLE;
                }
                if (i9 == 4) {
                    return INVISIBLE;
                }
                if (i9 == 8) {
                    return GONE;
                }
                throw new java.lang.IllegalArgumentException("Unknown visibility " + i9);
            }

            static androidx.fragment.app.F.e.c c(android.view.View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : b(view.getVisibility());
            }

            void a(android.view.View view) {
                int i9 = androidx.fragment.app.F.c.f9864a[ordinal()];
                if (i9 == 1) {
                    android.view.ViewGroup viewGroup = (android.view.ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (androidx.fragment.app.FragmentManager.F0(2)) {
                            android.util.Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i9 == 2) {
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        android.util.Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i9 == 3) {
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        android.util.Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i9 != 4) {
                    return;
                }
                if (androidx.fragment.app.FragmentManager.F0(2)) {
                    android.util.Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        e(androidx.fragment.app.F.e.c cVar, androidx.fragment.app.F.e.b bVar, androidx.fragment.app.Fragment fragment, R.d dVar) {
            this.f9867a = cVar;
            this.f9868b = bVar;
            this.f9869c = fragment;
            dVar.b(new androidx.fragment.app.F.e.a());
        }

        final void a(java.lang.Runnable runnable) {
            this.f9870d.add(runnable);
        }

        final void b() {
            if (h()) {
                return;
            }
            this.f9872f = true;
            if (this.f9871e.isEmpty()) {
                c();
                return;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList(this.f9871e);
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                ((R.d) obj).a();
            }
        }

        public void c() {
            if (this.f9873g) {
                return;
            }
            if (androidx.fragment.app.FragmentManager.F0(2)) {
                android.util.Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f9873g = true;
            java.util.Iterator it = this.f9870d.iterator();
            while (it.hasNext()) {
                ((java.lang.Runnable) it.next()).run();
            }
        }

        public final void d(R.d dVar) {
            if (this.f9871e.remove(dVar) && this.f9871e.isEmpty()) {
                c();
            }
        }

        public androidx.fragment.app.F.e.c e() {
            return this.f9867a;
        }

        public final androidx.fragment.app.Fragment f() {
            return this.f9869c;
        }

        androidx.fragment.app.F.e.b g() {
            return this.f9868b;
        }

        final boolean h() {
            return this.f9872f;
        }

        final boolean i() {
            return this.f9873g;
        }

        public final void j(R.d dVar) {
            l();
            this.f9871e.add(dVar);
        }

        final void k(androidx.fragment.app.F.e.c cVar, androidx.fragment.app.F.e.b bVar) {
            int i9 = androidx.fragment.app.F.c.f9865b[bVar.ordinal()];
            if (i9 == 1) {
                if (this.f9867a == androidx.fragment.app.F.e.c.REMOVED) {
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        android.util.Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f9869c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f9868b + " to ADDING.");
                    }
                    this.f9867a = androidx.fragment.app.F.e.c.VISIBLE;
                    this.f9868b = androidx.fragment.app.F.e.b.ADDING;
                    return;
                }
                return;
            }
            if (i9 == 2) {
                if (androidx.fragment.app.FragmentManager.F0(2)) {
                    android.util.Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f9869c + " mFinalState = " + this.f9867a + " -> REMOVED. mLifecycleImpact  = " + this.f9868b + " to REMOVING.");
                }
                this.f9867a = androidx.fragment.app.F.e.c.REMOVED;
                this.f9868b = androidx.fragment.app.F.e.b.REMOVING;
                return;
            }
            if (i9 == 3 && this.f9867a != androidx.fragment.app.F.e.c.REMOVED) {
                if (androidx.fragment.app.FragmentManager.F0(2)) {
                    android.util.Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f9869c + " mFinalState = " + this.f9867a + " -> " + cVar + ". ");
                }
                this.f9867a = cVar;
            }
        }

        abstract void l();

        public java.lang.String toString() {
            return "Operation {" + java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)) + "} {mFinalState = " + this.f9867a + "} {mLifecycleImpact = " + this.f9868b + "} {mFragment = " + this.f9869c + "}";
        }
    }

    F(android.view.ViewGroup viewGroup) {
        this.f9855a = viewGroup;
    }

    private void a(androidx.fragment.app.F.e.c cVar, androidx.fragment.app.F.e.b bVar, androidx.fragment.app.x xVar) {
        synchronized (this.f9856b) {
            try {
                R.d dVar = new R.d();
                androidx.fragment.app.F.e h9 = h(xVar.k());
                if (h9 != null) {
                    h9.k(cVar, bVar);
                    return;
                }
                androidx.fragment.app.F.d dVar2 = new androidx.fragment.app.F.d(cVar, bVar, xVar, dVar);
                this.f9856b.add(dVar2);
                dVar2.a(new androidx.fragment.app.F.a(dVar2));
                dVar2.a(new androidx.fragment.app.F.b(dVar2));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private androidx.fragment.app.F.e h(androidx.fragment.app.Fragment fragment) {
        java.util.ArrayList arrayList = this.f9856b;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            androidx.fragment.app.F.e eVar = (androidx.fragment.app.F.e) obj;
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    private androidx.fragment.app.F.e i(androidx.fragment.app.Fragment fragment) {
        java.util.ArrayList arrayList = this.f9857c;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            androidx.fragment.app.F.e eVar = (androidx.fragment.app.F.e) obj;
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    static androidx.fragment.app.F n(android.view.ViewGroup viewGroup, androidx.fragment.app.FragmentManager fragmentManager) {
        return o(viewGroup, fragmentManager.x0());
    }

    static androidx.fragment.app.F o(android.view.ViewGroup viewGroup, androidx.fragment.app.G g9) {
        java.lang.Object tag = viewGroup.getTag(n0.AbstractC2970b.f29360b);
        if (tag instanceof androidx.fragment.app.F) {
            return (androidx.fragment.app.F) tag;
        }
        androidx.fragment.app.F a9 = g9.a(viewGroup);
        viewGroup.setTag(n0.AbstractC2970b.f29360b, a9);
        return a9;
    }

    private void q() {
        java.util.ArrayList arrayList = this.f9856b;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            androidx.fragment.app.F.e eVar = (androidx.fragment.app.F.e) obj;
            if (eVar.g() == androidx.fragment.app.F.e.b.ADDING) {
                eVar.k(androidx.fragment.app.F.e.c.b(eVar.f().u1().getVisibility()), androidx.fragment.app.F.e.b.NONE);
            }
        }
    }

    void b(androidx.fragment.app.F.e.c cVar, androidx.fragment.app.x xVar) {
        if (androidx.fragment.app.FragmentManager.F0(2)) {
            android.util.Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + xVar.k());
        }
        a(cVar, androidx.fragment.app.F.e.b.ADDING, xVar);
    }

    void c(androidx.fragment.app.x xVar) {
        if (androidx.fragment.app.FragmentManager.F0(2)) {
            android.util.Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + xVar.k());
        }
        a(androidx.fragment.app.F.e.c.GONE, androidx.fragment.app.F.e.b.NONE, xVar);
    }

    void d(androidx.fragment.app.x xVar) {
        if (androidx.fragment.app.FragmentManager.F0(2)) {
            android.util.Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + xVar.k());
        }
        a(androidx.fragment.app.F.e.c.REMOVED, androidx.fragment.app.F.e.b.REMOVING, xVar);
    }

    void e(androidx.fragment.app.x xVar) {
        if (androidx.fragment.app.FragmentManager.F0(2)) {
            android.util.Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + xVar.k());
        }
        a(androidx.fragment.app.F.e.c.VISIBLE, androidx.fragment.app.F.e.b.NONE, xVar);
    }

    abstract void f(java.util.List list, boolean z9);

    void g() {
        if (this.f9859e) {
            return;
        }
        if (!W.X.S(this.f9855a)) {
            j();
            this.f9858d = false;
            return;
        }
        synchronized (this.f9856b) {
            try {
                if (!this.f9856b.isEmpty()) {
                    java.util.ArrayList arrayList = new java.util.ArrayList(this.f9857c);
                    this.f9857c.clear();
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        java.lang.Object obj = arrayList.get(i9);
                        i9++;
                        androidx.fragment.app.F.e eVar = (androidx.fragment.app.F.e) obj;
                        if (androidx.fragment.app.FragmentManager.F0(2)) {
                            android.util.Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                        }
                        eVar.b();
                        if (!eVar.i()) {
                            this.f9857c.add(eVar);
                        }
                    }
                    q();
                    java.util.ArrayList arrayList2 = new java.util.ArrayList(this.f9856b);
                    this.f9856b.clear();
                    this.f9857c.addAll(arrayList2);
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        android.util.Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        java.lang.Object obj2 = arrayList2.get(i10);
                        i10++;
                        ((androidx.fragment.app.F.e) obj2).l();
                    }
                    f(arrayList2, this.f9858d);
                    this.f9858d = false;
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        android.util.Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    void j() {
        java.lang.String str;
        java.lang.String str2;
        if (androidx.fragment.app.FragmentManager.F0(2)) {
            android.util.Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean S8 = W.X.S(this.f9855a);
        synchronized (this.f9856b) {
            try {
                q();
                java.util.ArrayList arrayList = this.f9856b;
                int size = arrayList.size();
                int i9 = 0;
                int i10 = 0;
                while (i10 < size) {
                    java.lang.Object obj = arrayList.get(i10);
                    i10++;
                    ((androidx.fragment.app.F.e) obj).l();
                }
                java.util.ArrayList arrayList2 = new java.util.ArrayList(this.f9857c);
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    java.lang.Object obj2 = arrayList2.get(i11);
                    i11++;
                    androidx.fragment.app.F.e eVar = (androidx.fragment.app.F.e) obj2;
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        java.lang.StringBuilder sb = new java.lang.StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (S8) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f9855a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(eVar);
                        android.util.Log.v("FragmentManager", sb.toString());
                    }
                    eVar.b();
                }
                java.util.ArrayList arrayList3 = new java.util.ArrayList(this.f9856b);
                int size3 = arrayList3.size();
                while (i9 < size3) {
                    java.lang.Object obj3 = arrayList3.get(i9);
                    i9++;
                    androidx.fragment.app.F.e eVar2 = (androidx.fragment.app.F.e) obj3;
                    if (androidx.fragment.app.FragmentManager.F0(2)) {
                        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (S8) {
                            str = "";
                        } else {
                            str = "Container " + this.f9855a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(eVar2);
                        android.util.Log.v("FragmentManager", sb2.toString());
                    }
                    eVar2.b();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    void k() {
        if (this.f9859e) {
            if (androidx.fragment.app.FragmentManager.F0(2)) {
                android.util.Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f9859e = false;
            g();
        }
    }

    androidx.fragment.app.F.e.b l(androidx.fragment.app.x xVar) {
        androidx.fragment.app.F.e h9 = h(xVar.k());
        androidx.fragment.app.F.e.b g9 = h9 != null ? h9.g() : null;
        androidx.fragment.app.F.e i9 = i(xVar.k());
        return (i9 == null || !(g9 == null || g9 == androidx.fragment.app.F.e.b.NONE)) ? g9 : i9.g();
    }

    public android.view.ViewGroup m() {
        return this.f9855a;
    }

    void p() {
        synchronized (this.f9856b) {
            try {
                q();
                this.f9859e = false;
                int size = this.f9856b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    androidx.fragment.app.F.e eVar = (androidx.fragment.app.F.e) this.f9856b.get(size);
                    androidx.fragment.app.F.e.c c9 = androidx.fragment.app.F.e.c.c(eVar.f().f9920l1);
                    androidx.fragment.app.F.e.c e9 = eVar.e();
                    androidx.fragment.app.F.e.c cVar = androidx.fragment.app.F.e.c.VISIBLE;
                    if (e9 == cVar && c9 != cVar) {
                        this.f9859e = eVar.f().f0();
                        break;
                    }
                    size--;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    void r(boolean z9) {
        this.f9858d = z9;
    }
}
