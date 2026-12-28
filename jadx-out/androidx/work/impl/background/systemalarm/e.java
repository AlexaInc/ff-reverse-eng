package androidx.work.impl.background.systemalarm;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e implements Q0.InterfaceC0588f {

    /* renamed from: l, reason: collision with root package name */
    static final java.lang.String f11755l = P0.AbstractC0581u.i("SystemAlarmDispatcher");

    /* renamed from: a, reason: collision with root package name */
    final android.content.Context f11756a;

    /* renamed from: b, reason: collision with root package name */
    final a1.c f11757b;

    /* renamed from: c, reason: collision with root package name */
    private final Z0.K f11758c;

    /* renamed from: d, reason: collision with root package name */
    private final Q0.C0601t f11759d;

    /* renamed from: e, reason: collision with root package name */
    private final Q0.S f11760e;

    /* renamed from: f, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f11761f;

    /* renamed from: g, reason: collision with root package name */
    final java.util.List f11762g;

    /* renamed from: h, reason: collision with root package name */
    android.content.Intent f11763h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.work.impl.background.systemalarm.e.c f11764i;

    /* renamed from: j, reason: collision with root package name */
    private Q0.A f11765j;

    /* renamed from: k, reason: collision with root package name */
    private final Q0.M f11766k;

    class a implements java.lang.Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (androidx.work.impl.background.systemalarm.e.this.f11762g) {
                androidx.work.impl.background.systemalarm.e eVar = androidx.work.impl.background.systemalarm.e.this;
                eVar.f11763h = (android.content.Intent) eVar.f11762g.get(0);
            }
            android.content.Intent intent = androidx.work.impl.background.systemalarm.e.this.f11763h;
            if (intent != null) {
                java.lang.String action = intent.getAction();
                int intExtra = androidx.work.impl.background.systemalarm.e.this.f11763h.getIntExtra("KEY_START_ID", 0);
                P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
                java.lang.String str = androidx.work.impl.background.systemalarm.e.f11755l;
                e9.a(str, "Processing command " + androidx.work.impl.background.systemalarm.e.this.f11763h + ", " + intExtra);
                android.os.PowerManager.WakeLock b9 = Z0.E.b(androidx.work.impl.background.systemalarm.e.this.f11756a, action + " (" + intExtra + ")");
                try {
                    P0.AbstractC0581u.e().a(str, "Acquiring operation wake lock (" + action + ") " + b9);
                    b9.acquire();
                    androidx.work.impl.background.systemalarm.e eVar2 = androidx.work.impl.background.systemalarm.e.this;
                    eVar2.f11761f.q(eVar2.f11763h, intExtra, eVar2);
                    P0.AbstractC0581u.e().a(str, "Releasing operation wake lock (" + action + ") " + b9);
                    b9.release();
                    androidx.work.impl.background.systemalarm.e.this.f11757b.b().execute(new androidx.work.impl.background.systemalarm.e.d(androidx.work.impl.background.systemalarm.e.this));
                } catch (java.lang.Throwable th) {
                    try {
                        P0.AbstractC0581u e10 = P0.AbstractC0581u.e();
                        java.lang.String str2 = androidx.work.impl.background.systemalarm.e.f11755l;
                        e10.d(str2, "Unexpected error in onHandleIntent", th);
                        P0.AbstractC0581u.e().a(str2, "Releasing operation wake lock (" + action + ") " + b9);
                        b9.release();
                        androidx.work.impl.background.systemalarm.e.this.f11757b.b().execute(new androidx.work.impl.background.systemalarm.e.d(androidx.work.impl.background.systemalarm.e.this));
                    } catch (java.lang.Throwable th2) {
                        P0.AbstractC0581u.e().a(androidx.work.impl.background.systemalarm.e.f11755l, "Releasing operation wake lock (" + action + ") " + b9);
                        b9.release();
                        androidx.work.impl.background.systemalarm.e.this.f11757b.b().execute(new androidx.work.impl.background.systemalarm.e.d(androidx.work.impl.background.systemalarm.e.this));
                        throw th2;
                    }
                }
            }
        }
    }

    static class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.work.impl.background.systemalarm.e f11768a;

        /* renamed from: b, reason: collision with root package name */
        private final android.content.Intent f11769b;

        /* renamed from: c, reason: collision with root package name */
        private final int f11770c;

        b(androidx.work.impl.background.systemalarm.e eVar, android.content.Intent intent, int i9) {
            this.f11768a = eVar;
            this.f11769b = intent;
            this.f11770c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11768a.b(this.f11769b, this.f11770c);
        }
    }

    interface c {
        void a();
    }

    static class d implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.work.impl.background.systemalarm.e f11771a;

        d(androidx.work.impl.background.systemalarm.e eVar) {
            this.f11771a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11771a.d();
        }
    }

    e(android.content.Context context) {
        this(context, null, null, null);
    }

    private void c() {
        if (android.os.Looper.getMainLooper().getThread() != java.lang.Thread.currentThread()) {
            throw new java.lang.IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean j(java.lang.String str) {
        c();
        synchronized (this.f11762g) {
            try {
                java.util.Iterator it = this.f11762g.iterator();
                while (it.hasNext()) {
                    if (str.equals(((android.content.Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        c();
        android.os.PowerManager.WakeLock b9 = Z0.E.b(this.f11756a, "ProcessCommand");
        try {
            b9.acquire();
            this.f11760e.r().d(new androidx.work.impl.background.systemalarm.e.a());
        } finally {
            b9.release();
        }
    }

    @Override // Q0.InterfaceC0588f
    public void a(Y0.n nVar, boolean z9) {
        this.f11757b.b().execute(new androidx.work.impl.background.systemalarm.e.b(this, androidx.work.impl.background.systemalarm.b.d(this.f11756a, nVar, z9), 0));
    }

    public boolean b(android.content.Intent intent, int i9) {
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        java.lang.String str = f11755l;
        e9.a(str, "Adding command " + intent + " (" + i9 + ")");
        c();
        java.lang.String action = intent.getAction();
        if (android.text.TextUtils.isEmpty(action)) {
            P0.AbstractC0581u.e().k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i9);
        synchronized (this.f11762g) {
            try {
                boolean isEmpty = this.f11762g.isEmpty();
                this.f11762g.add(intent);
                if (isEmpty) {
                    l();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return true;
    }

    void d() {
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        java.lang.String str = f11755l;
        e9.a(str, "Checking if commands are complete.");
        c();
        synchronized (this.f11762g) {
            try {
                if (this.f11763h != null) {
                    P0.AbstractC0581u.e().a(str, "Removing command " + this.f11763h);
                    if (!((android.content.Intent) this.f11762g.remove(0)).equals(this.f11763h)) {
                        throw new java.lang.IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f11763h = null;
                }
                a1.InterfaceExecutorC0748a c9 = this.f11757b.c();
                if (!this.f11761f.p() && this.f11762g.isEmpty() && !c9.l()) {
                    P0.AbstractC0581u.e().a(str, "No more commands & intents.");
                    androidx.work.impl.background.systemalarm.e.c cVar = this.f11764i;
                    if (cVar != null) {
                        cVar.a();
                    }
                } else if (!this.f11762g.isEmpty()) {
                    l();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    Q0.C0601t e() {
        return this.f11759d;
    }

    a1.c f() {
        return this.f11757b;
    }

    Q0.S g() {
        return this.f11760e;
    }

    Z0.K h() {
        return this.f11758c;
    }

    Q0.M i() {
        return this.f11766k;
    }

    void k() {
        P0.AbstractC0581u.e().a(f11755l, "Destroying SystemAlarmDispatcher");
        this.f11759d.m(this);
        this.f11764i = null;
    }

    void m(androidx.work.impl.background.systemalarm.e.c cVar) {
        if (this.f11764i != null) {
            P0.AbstractC0581u.e().c(f11755l, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f11764i = cVar;
        }
    }

    e(android.content.Context context, Q0.C0601t c0601t, Q0.S s9, Q0.M m9) {
        android.content.Context applicationContext = context.getApplicationContext();
        this.f11756a = applicationContext;
        this.f11765j = Q0.AbstractC0607z.b();
        s9 = s9 == null ? Q0.S.l(context) : s9;
        this.f11760e = s9;
        this.f11761f = new androidx.work.impl.background.systemalarm.b(applicationContext, s9.j().a(), this.f11765j);
        this.f11758c = new Z0.K(s9.j().k());
        c0601t = c0601t == null ? s9.n() : c0601t;
        this.f11759d = c0601t;
        a1.c r9 = s9.r();
        this.f11757b = r9;
        this.f11766k = m9 == null ? new Q0.O(c0601t, r9) : m9;
        c0601t.e(this);
        this.f11762g = new java.util.ArrayList();
        this.f11763h = null;
    }
}
