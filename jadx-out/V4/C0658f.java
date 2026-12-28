package V4;

/* renamed from: V4.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0658f {

    /* renamed from: o, reason: collision with root package name */
    private static final java.util.Map f5084o = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f5085a;

    /* renamed from: b, reason: collision with root package name */
    private final V4.z f5086b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f5087c;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5091g;

    /* renamed from: h, reason: collision with root package name */
    private final android.content.Intent f5092h;

    /* renamed from: i, reason: collision with root package name */
    private final V4.G f5093i;

    /* renamed from: m, reason: collision with root package name */
    private android.content.ServiceConnection f5097m;

    /* renamed from: n, reason: collision with root package name */
    private android.os.IInterface f5098n;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f5088d = new java.util.ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Set f5089e = new java.util.HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.Object f5090f = new java.lang.Object();

    /* renamed from: k, reason: collision with root package name */
    private final android.os.IBinder.DeathRecipient f5095k = new android.os.IBinder.DeathRecipient() { // from class: V4.B
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            V4.C0658f.k(V4.C0658f.this);
        }
    };

    /* renamed from: l, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f5096l = new java.util.concurrent.atomic.AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.ref.WeakReference f5094j = new java.lang.ref.WeakReference(null);

    public C0658f(android.content.Context context, V4.z zVar, java.lang.String str, android.content.Intent intent, V4.G g9, V4.F f9) {
        this.f5085a = context;
        this.f5086b = zVar;
        this.f5087c = str;
        this.f5092h = intent;
        this.f5093i = g9;
    }

    public static /* synthetic */ void k(V4.C0658f c0658f) {
        c0658f.f5086b.c("reportBinderDeath", new java.lang.Object[0]);
        android.support.v4.media.session.b.a(c0658f.f5094j.get());
        c0658f.f5086b.c("%s : Binder has died.", c0658f.f5087c);
        java.util.Iterator it = c0658f.f5088d.iterator();
        while (it.hasNext()) {
            ((V4.A) it.next()).a(c0658f.w());
        }
        c0658f.f5088d.clear();
        synchronized (c0658f.f5090f) {
            c0658f.x();
        }
    }

    static /* bridge */ /* synthetic */ void o(final V4.C0658f c0658f, final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        c0658f.f5089e.add(taskCompletionSource);
        taskCompletionSource.a().addOnCompleteListener(new com.google.android.gms.tasks.OnCompleteListener() { // from class: V4.C
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(com.google.android.gms.tasks.Task task) {
                V4.C0658f.this.u(taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(V4.C0658f c0658f, V4.A a9) {
        if (c0658f.f5098n != null || c0658f.f5091g) {
            if (!c0658f.f5091g) {
                a9.run();
                return;
            } else {
                c0658f.f5086b.c("Waiting to bind to the service.", new java.lang.Object[0]);
                c0658f.f5088d.add(a9);
                return;
            }
        }
        c0658f.f5086b.c("Initiate binding to the service.", new java.lang.Object[0]);
        c0658f.f5088d.add(a9);
        V4.ServiceConnectionC0657e serviceConnectionC0657e = new V4.ServiceConnectionC0657e(c0658f, null);
        c0658f.f5097m = serviceConnectionC0657e;
        c0658f.f5091g = true;
        if (c0658f.f5085a.bindService(c0658f.f5092h, serviceConnectionC0657e, 1)) {
            return;
        }
        c0658f.f5086b.c("Failed to bind to the service.", new java.lang.Object[0]);
        c0658f.f5091g = false;
        java.util.Iterator it = c0658f.f5088d.iterator();
        while (it.hasNext()) {
            ((V4.A) it.next()).a(new V4.C0659g());
        }
        c0658f.f5088d.clear();
    }

    static /* bridge */ /* synthetic */ void r(V4.C0658f c0658f) {
        c0658f.f5086b.c("linkToDeath", new java.lang.Object[0]);
        try {
            c0658f.f5098n.asBinder().linkToDeath(c0658f.f5095k, 0);
        } catch (android.os.RemoteException e9) {
            c0658f.f5086b.b(e9, "linkToDeath failed", new java.lang.Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(V4.C0658f c0658f) {
        c0658f.f5086b.c("unlinkToDeath", new java.lang.Object[0]);
        c0658f.f5098n.asBinder().unlinkToDeath(c0658f.f5095k, 0);
    }

    private final android.os.RemoteException w() {
        return new android.os.RemoteException(java.lang.String.valueOf(this.f5087c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        java.util.Iterator it = this.f5089e.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.tasks.TaskCompletionSource) it.next()).d(w());
        }
        this.f5089e.clear();
    }

    public final android.os.Handler c() {
        android.os.Handler handler;
        java.util.Map map = f5084o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f5087c)) {
                    android.os.HandlerThread handlerThread = new android.os.HandlerThread(this.f5087c, 10);
                    handlerThread.start();
                    map.put(this.f5087c, new android.os.Handler(handlerThread.getLooper()));
                }
                handler = (android.os.Handler) map.get(this.f5087c);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final android.os.IInterface e() {
        return this.f5098n;
    }

    public final void t(V4.A a9, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        c().post(new V4.D(this, a9.c(), taskCompletionSource, a9));
    }

    final /* synthetic */ void u(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, com.google.android.gms.tasks.Task task) {
        synchronized (this.f5090f) {
            this.f5089e.remove(taskCompletionSource);
        }
    }

    public final void v(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        synchronized (this.f5090f) {
            this.f5089e.remove(taskCompletionSource);
        }
        c().post(new V4.E(this));
    }
}
