package androidx.work.impl.foreground;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a implements Q0.InterfaceC0588f, U0.f {

    /* renamed from: k, reason: collision with root package name */
    static final java.lang.String f11786k = P0.AbstractC0581u.i("SystemFgDispatcher");

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f11787a;

    /* renamed from: b, reason: collision with root package name */
    private Q0.S f11788b;

    /* renamed from: c, reason: collision with root package name */
    private final a1.c f11789c;

    /* renamed from: d, reason: collision with root package name */
    final java.lang.Object f11790d = new java.lang.Object();

    /* renamed from: e, reason: collision with root package name */
    Y0.n f11791e;

    /* renamed from: f, reason: collision with root package name */
    final java.util.Map f11792f;

    /* renamed from: g, reason: collision with root package name */
    final java.util.Map f11793g;

    /* renamed from: h, reason: collision with root package name */
    final java.util.Map f11794h;

    /* renamed from: i, reason: collision with root package name */
    final U0.k f11795i;

    /* renamed from: j, reason: collision with root package name */
    private androidx.work.impl.foreground.a.b f11796j;

    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    class RunnableC0200a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f11797a;

        RunnableC0200a(java.lang.String str) {
            this.f11797a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Y0.w g9 = androidx.work.impl.foreground.a.this.f11788b.n().g(this.f11797a);
            if (g9 == null || !g9.l()) {
                return;
            }
            synchronized (androidx.work.impl.foreground.a.this.f11790d) {
                androidx.work.impl.foreground.a.this.f11793g.put(Y0.z.a(g9), g9);
                androidx.work.impl.foreground.a aVar = androidx.work.impl.foreground.a.this;
                androidx.work.impl.foreground.a.this.f11794h.put(Y0.z.a(g9), U0.l.c(aVar.f11795i, g9, aVar.f11789c.a(), androidx.work.impl.foreground.a.this));
            }
        }
    }

    interface b {
        void c(int i9, int i10, android.app.Notification notification);

        void d(int i9, android.app.Notification notification);

        void e(int i9);

        void stop();
    }

    a(android.content.Context context) {
        this.f11787a = context;
        Q0.S l9 = Q0.S.l(context);
        this.f11788b = l9;
        this.f11789c = l9.r();
        this.f11791e = null;
        this.f11792f = new java.util.LinkedHashMap();
        this.f11794h = new java.util.HashMap();
        this.f11793g = new java.util.HashMap();
        this.f11795i = new U0.k(this.f11788b.p());
        this.f11788b.n().e(this);
    }

    public static android.content.Intent d(android.content.Context context, Y0.n nVar, P0.C0571j c0571j) {
        android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) androidx.work.impl.foreground.SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c0571j.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c0571j.a());
        intent.putExtra("KEY_NOTIFICATION", c0571j.b());
        intent.putExtra("KEY_WORKSPEC_ID", nVar.b());
        intent.putExtra("KEY_GENERATION", nVar.a());
        return intent;
    }

    public static android.content.Intent f(android.content.Context context, Y0.n nVar, P0.C0571j c0571j) {
        android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) androidx.work.impl.foreground.SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", nVar.b());
        intent.putExtra("KEY_GENERATION", nVar.a());
        intent.putExtra("KEY_NOTIFICATION_ID", c0571j.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c0571j.a());
        intent.putExtra("KEY_NOTIFICATION", c0571j.b());
        return intent;
    }

    public static android.content.Intent g(android.content.Context context) {
        android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) androidx.work.impl.foreground.SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(android.content.Intent intent) {
        P0.AbstractC0581u.e().f(f11786k, "Stopping foreground work for " + intent);
        java.lang.String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || android.text.TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f11788b.h(java.util.UUID.fromString(stringExtra));
    }

    private void i(android.content.Intent intent) {
        if (this.f11796j == null) {
            throw new java.lang.IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i9 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        java.lang.String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Y0.n nVar = new Y0.n(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        android.app.Notification notification = (android.app.Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        P0.AbstractC0581u.e().a(f11786k, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new java.lang.IllegalArgumentException("Notification passed in the intent was null.");
        }
        P0.C0571j c0571j = new P0.C0571j(intExtra, notification, intExtra2);
        this.f11792f.put(nVar, c0571j);
        P0.C0571j c0571j2 = (P0.C0571j) this.f11792f.get(this.f11791e);
        if (c0571j2 == null) {
            this.f11791e = nVar;
        } else {
            this.f11796j.d(intExtra, notification);
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                java.util.Iterator it = this.f11792f.entrySet().iterator();
                while (it.hasNext()) {
                    i9 |= ((P0.C0571j) ((java.util.Map.Entry) it.next()).getValue()).a();
                }
                c0571j = new P0.C0571j(c0571j2.c(), c0571j2.b(), i9);
            } else {
                c0571j = c0571j2;
            }
        }
        this.f11796j.c(c0571j.c(), c0571j.a(), c0571j.b());
    }

    private void j(android.content.Intent intent) {
        P0.AbstractC0581u.e().f(f11786k, "Started foreground service " + intent);
        this.f11789c.d(new androidx.work.impl.foreground.a.RunnableC0200a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // Q0.InterfaceC0588f
    public void a(Y0.n nVar, boolean z9) {
        java.util.Map.Entry entry;
        synchronized (this.f11790d) {
            try {
                O7.InterfaceC0550r0 interfaceC0550r0 = ((Y0.w) this.f11793g.remove(nVar)) != null ? (O7.InterfaceC0550r0) this.f11794h.remove(nVar) : null;
                if (interfaceC0550r0 != null) {
                    interfaceC0550r0.c(null);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        P0.C0571j c0571j = (P0.C0571j) this.f11792f.remove(nVar);
        if (nVar.equals(this.f11791e)) {
            if (this.f11792f.size() > 0) {
                java.util.Iterator it = this.f11792f.entrySet().iterator();
                java.lang.Object next = it.next();
                while (true) {
                    entry = (java.util.Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f11791e = (Y0.n) entry.getKey();
                if (this.f11796j != null) {
                    P0.C0571j c0571j2 = (P0.C0571j) entry.getValue();
                    this.f11796j.c(c0571j2.c(), c0571j2.a(), c0571j2.b());
                    this.f11796j.e(c0571j2.c());
                }
            } else {
                this.f11791e = null;
            }
        }
        androidx.work.impl.foreground.a.b bVar = this.f11796j;
        if (c0571j == null || bVar == null) {
            return;
        }
        P0.AbstractC0581u.e().a(f11786k, "Removing Notification (id: " + c0571j.c() + ", workSpecId: " + nVar + ", notificationType: " + c0571j.a());
        bVar.e(c0571j.c());
    }

    @Override // U0.f
    public void e(Y0.w wVar, U0.b bVar) {
        if (bVar instanceof U0.b.C0098b) {
            java.lang.String str = wVar.f5712a;
            P0.AbstractC0581u.e().a(f11786k, "Constraints unmet for WorkSpec " + str);
            this.f11788b.v(Y0.z.a(wVar), ((U0.b.C0098b) bVar).a());
        }
    }

    void k(android.content.Intent intent) {
        P0.AbstractC0581u.e().f(f11786k, "Stopping foreground service");
        androidx.work.impl.foreground.a.b bVar = this.f11796j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void l() {
        this.f11796j = null;
        synchronized (this.f11790d) {
            try {
                java.util.Iterator it = this.f11794h.values().iterator();
                while (it.hasNext()) {
                    ((O7.InterfaceC0550r0) it.next()).c(null);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        this.f11788b.n().m(this);
    }

    void m(android.content.Intent intent) {
        java.lang.String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    void n(int i9, int i10) {
        P0.AbstractC0581u.e().f(f11786k, "Foreground service timed out, FGS type: " + i10);
        for (java.util.Map.Entry entry : this.f11792f.entrySet()) {
            if (((P0.C0571j) entry.getValue()).a() == i10) {
                this.f11788b.v((Y0.n) entry.getKey(), -128);
            }
        }
        androidx.work.impl.foreground.a.b bVar = this.f11796j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void o(androidx.work.impl.foreground.a.b bVar) {
        if (this.f11796j != null) {
            P0.AbstractC0581u.e().c(f11786k, "A callback already exists.");
        } else {
            this.f11796j = bVar;
        }
    }
}
