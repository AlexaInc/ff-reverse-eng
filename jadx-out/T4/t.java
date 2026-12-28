package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class t {

    /* renamed from: o, reason: collision with root package name */
    private static final java.util.Map f4393o = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f4394a;

    /* renamed from: b, reason: collision with root package name */
    private final T4.i f4395b;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4400g;

    /* renamed from: h, reason: collision with root package name */
    private final android.content.Intent f4401h;

    /* renamed from: l, reason: collision with root package name */
    private android.content.ServiceConnection f4405l;

    /* renamed from: m, reason: collision with root package name */
    private android.os.IInterface f4406m;

    /* renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.review.f f4407n;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f4397d = new java.util.ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Set f4398e = new java.util.HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.Object f4399f = new java.lang.Object();

    /* renamed from: j, reason: collision with root package name */
    private final android.os.IBinder.DeathRecipient f4403j = new android.os.IBinder.DeathRecipient() { // from class: T4.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            T4.t.h(T4.t.this);
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f4404k = new java.util.concurrent.atomic.AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f4396c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.ref.WeakReference f4402i = new java.lang.ref.WeakReference(null);

    public t(android.content.Context context, T4.i iVar, java.lang.String str, android.content.Intent intent, com.google.android.play.core.review.f fVar, T4.o oVar, byte[] bArr) {
        this.f4394a = context;
        this.f4395b = iVar;
        this.f4401h = intent;
        this.f4407n = fVar;
    }

    public static /* synthetic */ void h(T4.t tVar) {
        tVar.f4395b.d("reportBinderDeath", new java.lang.Object[0]);
        android.support.v4.media.session.b.a(tVar.f4402i.get());
        tVar.f4395b.d("%s : Binder has died.", tVar.f4396c);
        java.util.Iterator it = tVar.f4397d.iterator();
        while (it.hasNext()) {
            ((T4.j) it.next()).c(tVar.s());
        }
        tVar.f4397d.clear();
        tVar.t();
    }

    static /* bridge */ /* synthetic */ void m(T4.t tVar, T4.j jVar) {
        if (tVar.f4406m != null || tVar.f4400g) {
            if (!tVar.f4400g) {
                jVar.run();
                return;
            } else {
                tVar.f4395b.d("Waiting to bind to the service.", new java.lang.Object[0]);
                tVar.f4397d.add(jVar);
                return;
            }
        }
        tVar.f4395b.d("Initiate binding to the service.", new java.lang.Object[0]);
        tVar.f4397d.add(jVar);
        T4.s sVar = new T4.s(tVar, null);
        tVar.f4405l = sVar;
        tVar.f4400g = true;
        if (tVar.f4394a.bindService(tVar.f4401h, sVar, 1)) {
            return;
        }
        tVar.f4395b.d("Failed to bind to the service.", new java.lang.Object[0]);
        tVar.f4400g = false;
        java.util.Iterator it = tVar.f4397d.iterator();
        while (it.hasNext()) {
            ((T4.j) it.next()).c(new T4.u());
        }
        tVar.f4397d.clear();
    }

    static /* bridge */ /* synthetic */ void n(T4.t tVar) {
        tVar.f4395b.d("linkToDeath", new java.lang.Object[0]);
        try {
            tVar.f4406m.asBinder().linkToDeath(tVar.f4403j, 0);
        } catch (android.os.RemoteException e9) {
            tVar.f4395b.c(e9, "linkToDeath failed", new java.lang.Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void o(T4.t tVar) {
        tVar.f4395b.d("unlinkToDeath", new java.lang.Object[0]);
        tVar.f4406m.asBinder().unlinkToDeath(tVar.f4403j, 0);
    }

    private final android.os.RemoteException s() {
        return new android.os.RemoteException(java.lang.String.valueOf(this.f4396c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        synchronized (this.f4399f) {
            try {
                java.util.Iterator it = this.f4398e.iterator();
                while (it.hasNext()) {
                    ((com.google.android.gms.tasks.TaskCompletionSource) it.next()).d(s());
                }
                this.f4398e.clear();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final android.os.Handler c() {
        android.os.Handler handler;
        java.util.Map map = f4393o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f4396c)) {
                    android.os.HandlerThread handlerThread = new android.os.HandlerThread(this.f4396c, 10);
                    handlerThread.start();
                    map.put(this.f4396c, new android.os.Handler(handlerThread.getLooper()));
                }
                handler = (android.os.Handler) map.get(this.f4396c);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final android.os.IInterface e() {
        return this.f4406m;
    }

    public final void p(T4.j jVar, final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        synchronized (this.f4399f) {
            this.f4398e.add(taskCompletionSource);
            taskCompletionSource.a().addOnCompleteListener(new com.google.android.gms.tasks.OnCompleteListener() { // from class: T4.k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(com.google.android.gms.tasks.Task task) {
                    T4.t.this.q(taskCompletionSource, task);
                }
            });
        }
        synchronized (this.f4399f) {
            try {
                if (this.f4404k.getAndIncrement() > 0) {
                    this.f4395b.a("Already connected to the service.", new java.lang.Object[0]);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        c().post(new T4.m(this, jVar.b(), jVar));
    }

    final /* synthetic */ void q(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, com.google.android.gms.tasks.Task task) {
        synchronized (this.f4399f) {
            this.f4398e.remove(taskCompletionSource);
        }
    }

    public final void r(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        synchronized (this.f4399f) {
            this.f4398e.remove(taskCompletionSource);
        }
        synchronized (this.f4399f) {
            try {
                if (this.f4404k.get() > 0 && this.f4404k.decrementAndGet() > 0) {
                    this.f4395b.d("Leaving the connection open for other ongoing calls.", new java.lang.Object[0]);
                } else {
                    c().post(new T4.n(this));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
