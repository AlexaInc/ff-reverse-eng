package androidx.lifecycle;

/* renamed from: androidx.lifecycle.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0865x {

    /* renamed from: k, reason: collision with root package name */
    static final java.lang.Object f10332k = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    final java.lang.Object f10333a;

    /* renamed from: b, reason: collision with root package name */
    private u.C3309b f10334b;

    /* renamed from: c, reason: collision with root package name */
    int f10335c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10336d;

    /* renamed from: e, reason: collision with root package name */
    private volatile java.lang.Object f10337e;

    /* renamed from: f, reason: collision with root package name */
    volatile java.lang.Object f10338f;

    /* renamed from: g, reason: collision with root package name */
    private int f10339g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f10340h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f10341i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.Runnable f10342j;

    /* renamed from: androidx.lifecycle.x$a */
    class a implements java.lang.Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            java.lang.Object obj;
            synchronized (androidx.lifecycle.AbstractC0865x.this.f10333a) {
                obj = androidx.lifecycle.AbstractC0865x.this.f10338f;
                androidx.lifecycle.AbstractC0865x.this.f10338f = androidx.lifecycle.AbstractC0865x.f10332k;
            }
            androidx.lifecycle.AbstractC0865x.this.o(obj);
        }
    }

    /* renamed from: androidx.lifecycle.x$b */
    private class b extends androidx.lifecycle.AbstractC0865x.d {
        b(androidx.lifecycle.B b9) {
            super(b9);
        }

        @Override // androidx.lifecycle.AbstractC0865x.d
        boolean k() {
            return true;
        }
    }

    /* renamed from: androidx.lifecycle.x$c */
    class c extends androidx.lifecycle.AbstractC0865x.d implements androidx.lifecycle.InterfaceC0857o {

        /* renamed from: e, reason: collision with root package name */
        final androidx.lifecycle.r f10345e;

        c(androidx.lifecycle.r rVar, androidx.lifecycle.B b9) {
            super(b9);
            this.f10345e = rVar;
        }

        @Override // androidx.lifecycle.InterfaceC0857o
        public void d(androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a aVar) {
            androidx.lifecycle.AbstractC0853k.b b9 = this.f10345e.getLifecycle().b();
            if (b9 == androidx.lifecycle.AbstractC0853k.b.DESTROYED) {
                androidx.lifecycle.AbstractC0865x.this.n(this.f10347a);
                return;
            }
            androidx.lifecycle.AbstractC0853k.b bVar = null;
            while (bVar != b9) {
                c(k());
                bVar = b9;
                b9 = this.f10345e.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.AbstractC0865x.d
        void i() {
            this.f10345e.getLifecycle().d(this);
        }

        @Override // androidx.lifecycle.AbstractC0865x.d
        boolean j(androidx.lifecycle.r rVar) {
            return this.f10345e == rVar;
        }

        @Override // androidx.lifecycle.AbstractC0865x.d
        boolean k() {
            return this.f10345e.getLifecycle().b().b(androidx.lifecycle.AbstractC0853k.b.STARTED);
        }
    }

    /* renamed from: androidx.lifecycle.x$d */
    private abstract class d {

        /* renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.B f10347a;

        /* renamed from: b, reason: collision with root package name */
        boolean f10348b;

        /* renamed from: c, reason: collision with root package name */
        int f10349c = -1;

        d(androidx.lifecycle.B b9) {
            this.f10347a = b9;
        }

        void c(boolean z9) {
            if (z9 == this.f10348b) {
                return;
            }
            this.f10348b = z9;
            androidx.lifecycle.AbstractC0865x.this.c(z9 ? 1 : -1);
            if (this.f10348b) {
                androidx.lifecycle.AbstractC0865x.this.e(this);
            }
        }

        void i() {
        }

        boolean j(androidx.lifecycle.r rVar) {
            return false;
        }

        abstract boolean k();
    }

    public AbstractC0865x(java.lang.Object obj) {
        this.f10333a = new java.lang.Object();
        this.f10334b = new u.C3309b();
        this.f10335c = 0;
        this.f10338f = f10332k;
        this.f10342j = new androidx.lifecycle.AbstractC0865x.a();
        this.f10337e = obj;
        this.f10339g = 0;
    }

    static void b(java.lang.String str) {
        if (t.c.g().b()) {
            return;
        }
        throw new java.lang.IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(androidx.lifecycle.AbstractC0865x.d dVar) {
        if (dVar.f10348b) {
            if (!dVar.k()) {
                dVar.c(false);
                return;
            }
            int i9 = dVar.f10349c;
            int i10 = this.f10339g;
            if (i9 >= i10) {
                return;
            }
            dVar.f10349c = i10;
            dVar.f10347a.d(this.f10337e);
        }
    }

    void c(int i9) {
        int i10 = this.f10335c;
        this.f10335c = i9 + i10;
        if (this.f10336d) {
            return;
        }
        this.f10336d = true;
        while (true) {
            try {
                int i11 = this.f10335c;
                if (i10 == i11) {
                    this.f10336d = false;
                    return;
                }
                boolean z9 = i10 == 0 && i11 > 0;
                boolean z10 = i10 > 0 && i11 == 0;
                if (z9) {
                    k();
                } else if (z10) {
                    l();
                }
                i10 = i11;
            } catch (java.lang.Throwable th) {
                this.f10336d = false;
                throw th;
            }
        }
    }

    void e(androidx.lifecycle.AbstractC0865x.d dVar) {
        if (this.f10340h) {
            this.f10341i = true;
            return;
        }
        this.f10340h = true;
        do {
            this.f10341i = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                u.C3309b.d e9 = this.f10334b.e();
                while (e9.hasNext()) {
                    d((androidx.lifecycle.AbstractC0865x.d) ((java.util.Map.Entry) e9.next()).getValue());
                    if (this.f10341i) {
                        break;
                    }
                }
            }
        } while (this.f10341i);
        this.f10340h = false;
    }

    public java.lang.Object f() {
        java.lang.Object obj = this.f10337e;
        if (obj != f10332k) {
            return obj;
        }
        return null;
    }

    int g() {
        return this.f10339g;
    }

    public boolean h() {
        return this.f10335c > 0;
    }

    public void i(androidx.lifecycle.r rVar, androidx.lifecycle.B b9) {
        b("observe");
        if (rVar.getLifecycle().b() == androidx.lifecycle.AbstractC0853k.b.DESTROYED) {
            return;
        }
        androidx.lifecycle.AbstractC0865x.c cVar = new androidx.lifecycle.AbstractC0865x.c(rVar, b9);
        androidx.lifecycle.AbstractC0865x.d dVar = (androidx.lifecycle.AbstractC0865x.d) this.f10334b.h(b9, cVar);
        if (dVar != null && !dVar.j(rVar)) {
            throw new java.lang.IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        rVar.getLifecycle().a(cVar);
    }

    public void j(androidx.lifecycle.B b9) {
        b("observeForever");
        androidx.lifecycle.AbstractC0865x.b bVar = new androidx.lifecycle.AbstractC0865x.b(b9);
        androidx.lifecycle.AbstractC0865x.d dVar = (androidx.lifecycle.AbstractC0865x.d) this.f10334b.h(b9, bVar);
        if (dVar instanceof androidx.lifecycle.AbstractC0865x.c) {
            throw new java.lang.IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        bVar.c(true);
    }

    protected void k() {
    }

    protected void l() {
    }

    protected void m(java.lang.Object obj) {
        boolean z9;
        synchronized (this.f10333a) {
            z9 = this.f10338f == f10332k;
            this.f10338f = obj;
        }
        if (z9) {
            t.c.g().c(this.f10342j);
        }
    }

    public void n(androidx.lifecycle.B b9) {
        b("removeObserver");
        androidx.lifecycle.AbstractC0865x.d dVar = (androidx.lifecycle.AbstractC0865x.d) this.f10334b.j(b9);
        if (dVar == null) {
            return;
        }
        dVar.i();
        dVar.c(false);
    }

    protected void o(java.lang.Object obj) {
        b("setValue");
        this.f10339g++;
        this.f10337e = obj;
        e(null);
    }

    public AbstractC0865x() {
        this.f10333a = new java.lang.Object();
        this.f10334b = new u.C3309b();
        this.f10335c = 0;
        java.lang.Object obj = f10332k;
        this.f10338f = obj;
        this.f10342j = new androidx.lifecycle.AbstractC0865x.a();
        this.f10337e = obj;
        this.f10339g = -1;
    }
}
