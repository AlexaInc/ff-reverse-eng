package x3;

/* renamed from: x3.D, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3401D implements com.google.android.gms.common.api.c.a, com.google.android.gms.common.api.c.b {

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.f f32141h;

    /* renamed from: i, reason: collision with root package name */
    private final x3.C3419b f32142i;

    /* renamed from: j, reason: collision with root package name */
    private final x3.C3438u f32143j;

    /* renamed from: m, reason: collision with root package name */
    private final int f32146m;

    /* renamed from: n, reason: collision with root package name */
    private final x3.BinderC3416T f32147n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f32148o;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ x3.C3423f f32152s;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.Queue f32140g = new java.util.LinkedList();

    /* renamed from: k, reason: collision with root package name */
    private final java.util.Set f32144k = new java.util.HashSet();

    /* renamed from: l, reason: collision with root package name */
    private final java.util.Map f32145l = new java.util.HashMap();

    /* renamed from: p, reason: collision with root package name */
    private final java.util.List f32149p = new java.util.ArrayList();

    /* renamed from: q, reason: collision with root package name */
    private com.google.android.gms.common.ConnectionResult f32150q = null;

    /* renamed from: r, reason: collision with root package name */
    private int f32151r = 0;

    public C3401D(x3.C3423f c3423f, com.google.android.gms.common.api.GoogleApi googleApi) {
        this.f32152s = c3423f;
        com.google.android.gms.common.api.a.f s9 = googleApi.s(c3423f.f32237n.getLooper(), this);
        this.f32141h = s9;
        this.f32142i = googleApi.f();
        this.f32143j = new x3.C3438u();
        this.f32146m = googleApi.r();
        if (s9.n()) {
            this.f32147n = googleApi.t(c3423f.f32228e, c3423f.f32237n);
        } else {
            this.f32147n = null;
        }
    }

    static /* bridge */ /* synthetic */ void C(x3.C3401D c3401d, x3.C3402E c3402e) {
        if (c3401d.f32149p.contains(c3402e) && !c3401d.f32148o) {
            if (c3401d.f32141h.i()) {
                c3401d.i();
            } else {
                c3401d.F();
            }
        }
    }

    static /* bridge */ /* synthetic */ void D(x3.C3401D c3401d, x3.C3402E c3402e) {
        com.google.android.gms.common.Feature feature;
        com.google.android.gms.common.Feature[] g9;
        if (c3401d.f32149p.remove(c3402e)) {
            c3401d.f32152s.f32237n.removeMessages(15, c3402e);
            c3401d.f32152s.f32237n.removeMessages(16, c3402e);
            feature = c3402e.f32154b;
            java.util.ArrayList arrayList = new java.util.ArrayList(c3401d.f32140g.size());
            for (x3.a0 a0Var : c3401d.f32140g) {
                if ((a0Var instanceof x3.AbstractC3407J) && (g9 = ((x3.AbstractC3407J) a0Var).g(c3401d)) != null && com.google.android.gms.common.util.b.b(g9, feature)) {
                    arrayList.add(a0Var);
                }
            }
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                x3.a0 a0Var2 = (x3.a0) arrayList.get(i9);
                c3401d.f32140g.remove(a0Var2);
                a0Var2.b(new w3.j(feature));
            }
        }
    }

    private final com.google.android.gms.common.Feature c(com.google.android.gms.common.Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            com.google.android.gms.common.Feature[] l9 = this.f32141h.l();
            if (l9 == null) {
                l9 = new com.google.android.gms.common.Feature[0];
            }
            y.C3465a c3465a = new y.C3465a(l9.length);
            for (com.google.android.gms.common.Feature feature : l9) {
                c3465a.put(feature.getName(), java.lang.Long.valueOf(feature.J2()));
            }
            for (com.google.android.gms.common.Feature feature2 : featureArr) {
                java.lang.Long l10 = (java.lang.Long) c3465a.get(feature2.getName());
                if (l10 == null || l10.longValue() < feature2.J2()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    private final void d(com.google.android.gms.common.ConnectionResult connectionResult) {
        java.util.Iterator it = this.f32144k.iterator();
        while (it.hasNext()) {
            ((x3.b0) it.next()).c(this.f32142i, connectionResult, z3.AbstractC3517i.a(connectionResult, com.google.android.gms.common.ConnectionResult.f15721f) ? this.f32141h.e() : null);
        }
        this.f32144k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(com.google.android.gms.common.api.Status status) {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        h(status, null, false);
    }

    private final void h(com.google.android.gms.common.api.Status status, java.lang.Exception exc, boolean z9) {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        if ((status == null) == (exc == null)) {
            throw new java.lang.IllegalArgumentException("Status XOR exception should be null");
        }
        java.util.Iterator it = this.f32140g.iterator();
        while (it.hasNext()) {
            x3.a0 a0Var = (x3.a0) it.next();
            if (!z9 || a0Var.f32198a == 2) {
                if (status != null) {
                    a0Var.a(status);
                } else {
                    a0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void i() {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.f32140g);
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            x3.a0 a0Var = (x3.a0) arrayList.get(i9);
            if (!this.f32141h.i()) {
                return;
            }
            if (p(a0Var)) {
                this.f32140g.remove(a0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        E();
        d(com.google.android.gms.common.ConnectionResult.f15721f);
        o();
        java.util.Iterator it = this.f32145l.values().iterator();
        while (it.hasNext()) {
            x3.AbstractC3412O abstractC3412O = (x3.AbstractC3412O) it.next();
            if (c(abstractC3412O.f32177a.b()) != null) {
                it.remove();
            } else {
                try {
                    abstractC3412O.f32177a.c(this.f32141h, new com.google.android.gms.tasks.TaskCompletionSource());
                } catch (android.os.DeadObjectException unused) {
                    f(3);
                    this.f32141h.c("DeadObjectException thrown while calling register listener method.");
                } catch (android.os.RemoteException e9) {
                    e = e9;
                    android.util.Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (java.lang.RuntimeException e10) {
                    e = e10;
                    android.util.Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        i();
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int i9) {
        E();
        this.f32148o = true;
        this.f32143j.e(i9, this.f32141h.m());
        x3.C3419b c3419b = this.f32142i;
        x3.C3423f c3423f = this.f32152s;
        c3423f.f32237n.sendMessageDelayed(android.os.Message.obtain(c3423f.f32237n, 9, c3419b), 5000L);
        x3.C3419b c3419b2 = this.f32142i;
        x3.C3423f c3423f2 = this.f32152s;
        c3423f2.f32237n.sendMessageDelayed(android.os.Message.obtain(c3423f2.f32237n, 11, c3419b2), 120000L);
        this.f32152s.f32230g.c();
        java.util.Iterator it = this.f32145l.values().iterator();
        while (it.hasNext()) {
            ((x3.AbstractC3412O) it.next()).f32179c.run();
        }
    }

    private final void m() {
        this.f32152s.f32237n.removeMessages(12, this.f32142i);
        x3.C3419b c3419b = this.f32142i;
        x3.C3423f c3423f = this.f32152s;
        c3423f.f32237n.sendMessageDelayed(c3423f.f32237n.obtainMessage(12, c3419b), this.f32152s.f32224a);
    }

    private final void n(x3.a0 a0Var) {
        a0Var.d(this.f32143j, a());
        try {
            a0Var.c(this);
        } catch (android.os.DeadObjectException unused) {
            f(1);
            this.f32141h.c("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void o() {
        if (this.f32148o) {
            x3.C3423f c3423f = this.f32152s;
            c3423f.f32237n.removeMessages(11, this.f32142i);
            x3.C3423f c3423f2 = this.f32152s;
            c3423f2.f32237n.removeMessages(9, this.f32142i);
            this.f32148o = false;
        }
    }

    private final boolean p(x3.a0 a0Var) {
        if (!(a0Var instanceof x3.AbstractC3407J)) {
            n(a0Var);
            return true;
        }
        x3.AbstractC3407J abstractC3407J = (x3.AbstractC3407J) a0Var;
        com.google.android.gms.common.Feature c9 = c(abstractC3407J.g(this));
        if (c9 == null) {
            n(a0Var);
            return true;
        }
        android.util.Log.w("GoogleApiManager", this.f32141h.getClass().getName() + " could not execute call because it requires feature (" + c9.getName() + ", " + c9.J2() + ").");
        if (!this.f32152s.f32238o || !abstractC3407J.f(this)) {
            abstractC3407J.b(new w3.j(c9));
            return true;
        }
        x3.C3402E c3402e = new x3.C3402E(this.f32142i, c9, null);
        int indexOf = this.f32149p.indexOf(c3402e);
        if (indexOf >= 0) {
            x3.C3402E c3402e2 = (x3.C3402E) this.f32149p.get(indexOf);
            this.f32152s.f32237n.removeMessages(15, c3402e2);
            x3.C3423f c3423f = this.f32152s;
            c3423f.f32237n.sendMessageDelayed(android.os.Message.obtain(c3423f.f32237n, 15, c3402e2), 5000L);
            return false;
        }
        this.f32149p.add(c3402e);
        x3.C3423f c3423f2 = this.f32152s;
        c3423f2.f32237n.sendMessageDelayed(android.os.Message.obtain(c3423f2.f32237n, 15, c3402e), 5000L);
        x3.C3423f c3423f3 = this.f32152s;
        c3423f3.f32237n.sendMessageDelayed(android.os.Message.obtain(c3423f3.f32237n, 16, c3402e), 120000L);
        com.google.android.gms.common.ConnectionResult connectionResult = new com.google.android.gms.common.ConnectionResult(2, null);
        if (q(connectionResult)) {
            return false;
        }
        this.f32152s.f(connectionResult, this.f32146m);
        return false;
    }

    private final boolean q(com.google.android.gms.common.ConnectionResult connectionResult) {
        synchronized (x3.C3423f.f32221r) {
            try {
                x3.C3423f c3423f = this.f32152s;
                if (c3423f.f32234k == null || !c3423f.f32235l.contains(this.f32142i)) {
                    return false;
                }
                this.f32152s.f32234k.s(connectionResult, this.f32146m);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private final boolean r(boolean z9) {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        if (!this.f32141h.i() || !this.f32145l.isEmpty()) {
            return false;
        }
        if (!this.f32143j.g()) {
            this.f32141h.c("Timing out service connection.");
            return true;
        }
        if (!z9) {
            return false;
        }
        m();
        return false;
    }

    public final void E() {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        this.f32150q = null;
    }

    public final void F() {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        if (this.f32141h.i() || this.f32141h.d()) {
            return;
        }
        try {
            x3.C3423f c3423f = this.f32152s;
            int b9 = c3423f.f32230g.b(c3423f.f32228e, this.f32141h);
            if (b9 == 0) {
                x3.C3423f c3423f2 = this.f32152s;
                com.google.android.gms.common.api.a.f fVar = this.f32141h;
                x3.C3404G c3404g = new x3.C3404G(c3423f2, fVar, this.f32142i);
                if (fVar.n()) {
                    ((x3.BinderC3416T) z3.AbstractC3519k.l(this.f32147n)).P1(c3404g);
                }
                try {
                    this.f32141h.f(c3404g);
                    return;
                } catch (java.lang.SecurityException e9) {
                    I(new com.google.android.gms.common.ConnectionResult(10), e9);
                    return;
                }
            }
            com.google.android.gms.common.ConnectionResult connectionResult = new com.google.android.gms.common.ConnectionResult(b9, null);
            android.util.Log.w("GoogleApiManager", "The service for " + this.f32141h.getClass().getName() + " is not available: " + connectionResult.toString());
            I(connectionResult, null);
        } catch (java.lang.IllegalStateException e10) {
            I(new com.google.android.gms.common.ConnectionResult(10), e10);
        }
    }

    public final void G(x3.a0 a0Var) {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        if (this.f32141h.i()) {
            if (p(a0Var)) {
                m();
                return;
            } else {
                this.f32140g.add(a0Var);
                return;
            }
        }
        this.f32140g.add(a0Var);
        com.google.android.gms.common.ConnectionResult connectionResult = this.f32150q;
        if (connectionResult == null || !connectionResult.M2()) {
            F();
        } else {
            I(this.f32150q, null);
        }
    }

    final void H() {
        this.f32151r++;
    }

    public final void I(com.google.android.gms.common.ConnectionResult connectionResult, java.lang.Exception exc) {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        x3.BinderC3416T binderC3416T = this.f32147n;
        if (binderC3416T != null) {
            binderC3416T.Q1();
        }
        E();
        this.f32152s.f32230g.c();
        d(connectionResult);
        if ((this.f32141h instanceof B3.e) && connectionResult.J2() != 24) {
            this.f32152s.f32225b = true;
            x3.C3423f c3423f = this.f32152s;
            c3423f.f32237n.sendMessageDelayed(c3423f.f32237n.obtainMessage(19), 300000L);
        }
        if (connectionResult.J2() == 4) {
            e(x3.C3423f.f32220q);
            return;
        }
        if (connectionResult.J2() == 25) {
            e(x3.C3423f.g(this.f32142i, connectionResult));
            return;
        }
        if (this.f32140g.isEmpty()) {
            this.f32150q = connectionResult;
            return;
        }
        if (exc != null) {
            z3.AbstractC3519k.d(this.f32152s.f32237n);
            h(null, exc, false);
            return;
        }
        if (!this.f32152s.f32238o) {
            e(x3.C3423f.g(this.f32142i, connectionResult));
            return;
        }
        h(x3.C3423f.g(this.f32142i, connectionResult), null, true);
        if (this.f32140g.isEmpty() || q(connectionResult) || this.f32152s.f(connectionResult, this.f32146m)) {
            return;
        }
        if (connectionResult.J2() == 18) {
            this.f32148o = true;
        }
        if (!this.f32148o) {
            e(x3.C3423f.g(this.f32142i, connectionResult));
            return;
        }
        x3.C3423f c3423f2 = this.f32152s;
        c3423f2.f32237n.sendMessageDelayed(android.os.Message.obtain(c3423f2.f32237n, 9, this.f32142i), 5000L);
    }

    public final void J(com.google.android.gms.common.ConnectionResult connectionResult) {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        com.google.android.gms.common.api.a.f fVar = this.f32141h;
        fVar.c("onSignInFailed for " + fVar.getClass().getName() + " with " + java.lang.String.valueOf(connectionResult));
        I(connectionResult, null);
    }

    public final void K(x3.b0 b0Var) {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        this.f32144k.add(b0Var);
    }

    public final void L() {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        if (this.f32148o) {
            F();
        }
    }

    public final void M() {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        e(x3.C3423f.f32219p);
        this.f32143j.f();
        for (x3.AbstractC3426i abstractC3426i : (x3.AbstractC3426i[]) this.f32145l.keySet().toArray(new x3.AbstractC3426i[0])) {
            G(new x3.Z(abstractC3426i, new com.google.android.gms.tasks.TaskCompletionSource()));
        }
        d(new com.google.android.gms.common.ConnectionResult(4));
        if (this.f32141h.i()) {
            this.f32141h.h(new x3.C3400C(this));
        }
    }

    public final void N() {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        if (this.f32148o) {
            o();
            x3.C3423f c3423f = this.f32152s;
            e(c3423f.f32229f.isGooglePlayServicesAvailable(c3423f.f32228e) == 18 ? new com.google.android.gms.common.api.Status(21, "Connection timed out waiting for Google Play services update to complete.") : new com.google.android.gms.common.api.Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f32141h.c("Timing out connection while resuming.");
        }
    }

    final boolean P() {
        return this.f32141h.i();
    }

    public final boolean a() {
        return this.f32141h.n();
    }

    public final boolean b() {
        return r(true);
    }

    @Override // x3.InterfaceC3422e
    public final void f(int i9) {
        if (android.os.Looper.myLooper() == this.f32152s.f32237n.getLooper()) {
            l(i9);
        } else {
            this.f32152s.f32237n.post(new x3.RunnableC3398A(this, i9));
        }
    }

    @Override // x3.InterfaceC3427j
    public final void g(com.google.android.gms.common.ConnectionResult connectionResult) {
        I(connectionResult, null);
    }

    @Override // x3.InterfaceC3422e
    public final void k(android.os.Bundle bundle) {
        if (android.os.Looper.myLooper() == this.f32152s.f32237n.getLooper()) {
            j();
        } else {
            this.f32152s.f32237n.post(new x3.RunnableC3443z(this));
        }
    }

    public final int s() {
        return this.f32146m;
    }

    final int t() {
        return this.f32151r;
    }

    public final com.google.android.gms.common.ConnectionResult u() {
        z3.AbstractC3519k.d(this.f32152s.f32237n);
        return this.f32150q;
    }

    public final com.google.android.gms.common.api.a.f w() {
        return this.f32141h;
    }

    public final java.util.Map y() {
        return this.f32145l;
    }
}
