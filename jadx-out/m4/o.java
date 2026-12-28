package m4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o {

    /* renamed from: n, reason: collision with root package name */
    private static final java.util.Map f28809n = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f28810a;

    /* renamed from: b, reason: collision with root package name */
    private final m4.C2937d f28811b;

    /* renamed from: g, reason: collision with root package name */
    private boolean f28816g;

    /* renamed from: h, reason: collision with root package name */
    private final android.content.Intent f28817h;

    /* renamed from: l, reason: collision with root package name */
    private android.content.ServiceConnection f28821l;

    /* renamed from: m, reason: collision with root package name */
    private android.os.IInterface f28822m;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f28813d = new java.util.ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Set f28814e = new java.util.HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.Object f28815f = new java.lang.Object();

    /* renamed from: j, reason: collision with root package name */
    private final android.os.IBinder.DeathRecipient f28819j = new android.os.IBinder.DeathRecipient() { // from class: m4.f
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            m4.o.j(m4.o.this);
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f28820k = new java.util.concurrent.atomic.AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f28812c = "AgeSignalsService";

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.ref.WeakReference f28818i = new java.lang.ref.WeakReference(null);

    public o(android.content.Context context, m4.C2937d c2937d, java.lang.String str, android.content.Intent intent, com.google.android.play.agesignals.k kVar, m4.InterfaceC2943j interfaceC2943j) {
        this.f28810a = context;
        this.f28811b = c2937d;
        this.f28817h = intent;
    }

    public static /* synthetic */ void j(m4.o oVar) {
        m4.C2937d c2937d = oVar.f28811b;
        c2937d.c("reportBinderDeath", new java.lang.Object[0]);
        android.support.v4.media.session.b.a(oVar.f28818i.get());
        c2937d.c("%s : Binder has died.", oVar.f28812c);
        java.util.List list = oVar.f28813d;
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((m4.AbstractRunnableC2938e) it.next()).a(oVar.v());
        }
        list.clear();
        synchronized (oVar.f28815f) {
            oVar.w();
        }
    }

    public static /* synthetic */ void k(m4.o oVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, com.google.android.gms.tasks.Task task) {
        synchronized (oVar.f28815f) {
            oVar.f28814e.remove(taskCompletionSource);
        }
    }

    static /* bridge */ /* synthetic */ void o(final m4.o oVar, final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        oVar.f28814e.add(taskCompletionSource);
        taskCompletionSource.a().addOnCompleteListener(new com.google.android.gms.tasks.OnCompleteListener() { // from class: m4.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(com.google.android.gms.tasks.Task task) {
                m4.o.k(m4.o.this, taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(m4.o oVar, m4.AbstractRunnableC2938e abstractRunnableC2938e) {
        if (oVar.f28822m != null || oVar.f28816g) {
            if (!oVar.f28816g) {
                abstractRunnableC2938e.run();
                return;
            } else {
                oVar.f28811b.c("Waiting to bind to the service.", new java.lang.Object[0]);
                oVar.f28813d.add(abstractRunnableC2938e);
                return;
            }
        }
        m4.C2937d c2937d = oVar.f28811b;
        c2937d.c("Initiate binding to the service.", new java.lang.Object[0]);
        java.util.List list = oVar.f28813d;
        list.add(abstractRunnableC2938e);
        m4.ServiceConnectionC2946m serviceConnectionC2946m = new m4.ServiceConnectionC2946m(oVar, null);
        oVar.f28821l = serviceConnectionC2946m;
        oVar.f28816g = true;
        if (oVar.f28810a.bindService(oVar.f28817h, serviceConnectionC2946m, 1)) {
            return;
        }
        c2937d.c("Failed to bind to the service.", new java.lang.Object[0]);
        oVar.f28816g = false;
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((m4.AbstractRunnableC2938e) it.next()).a(new m4.p());
        }
        list.clear();
    }

    static /* bridge */ /* synthetic */ void r(m4.o oVar) {
        oVar.f28811b.c("linkToDeath", new java.lang.Object[0]);
        try {
            oVar.f28822m.asBinder().linkToDeath(oVar.f28819j, 0);
        } catch (android.os.RemoteException e9) {
            oVar.f28811b.b(e9, "linkToDeath failed", new java.lang.Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(m4.o oVar) {
        oVar.f28811b.c("unlinkToDeath", new java.lang.Object[0]);
        oVar.f28822m.asBinder().unlinkToDeath(oVar.f28819j, 0);
    }

    private final android.os.RemoteException v() {
        return new android.os.RemoteException(java.lang.String.valueOf(this.f28812c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        java.util.Set set = this.f28814e;
        java.util.Iterator it = set.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.tasks.TaskCompletionSource) it.next()).d(v());
        }
        set.clear();
    }

    public final android.os.Handler c() {
        android.os.Handler handler;
        java.util.Map map = f28809n;
        synchronized (map) {
            try {
                java.lang.String str = this.f28812c;
                if (!map.containsKey(str)) {
                    android.os.HandlerThread handlerThread = new android.os.HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new android.os.Handler(handlerThread.getLooper()));
                }
                handler = (android.os.Handler) map.get(str);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final android.os.IInterface e() {
        return this.f28822m;
    }

    public final void t(m4.AbstractRunnableC2938e abstractRunnableC2938e, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        c().post(new m4.C2941h(this, abstractRunnableC2938e.c(), taskCompletionSource, abstractRunnableC2938e));
    }

    public final void u(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        synchronized (this.f28815f) {
            this.f28814e.remove(taskCompletionSource);
        }
        c().post(new m4.C2942i(this));
    }
}
