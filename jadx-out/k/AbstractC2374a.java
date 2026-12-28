package k;

/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2374a {

    /* renamed from: a, reason: collision with root package name */
    static final java.util.concurrent.ExecutorService f26128a = java.util.concurrent.Executors.newCachedThreadPool();

    /* renamed from: b, reason: collision with root package name */
    static final java.util.concurrent.ScheduledExecutorService f26129b = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f26130c = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    static final java.util.concurrent.atomic.AtomicReference f26131d = new java.util.concurrent.atomic.AtomicReference(null);

    /* renamed from: k.a$a, reason: collision with other inner class name */
    class C0338a implements androidx.concurrent.futures.c.InterfaceC0153c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.content.Context f26132a;

        C0338a(android.content.Context context) {
            this.f26132a = context;
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0153c
        public java.lang.Object a(androidx.concurrent.futures.c.a aVar) {
            k.AbstractC2374a.g(this.f26132a, aVar);
            return "getAdvertisingIdInfo";
        }
    }

    /* renamed from: k.a$b */
    class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.content.Context f26133a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f26134b;

        b(android.content.Context context, androidx.concurrent.futures.c.a aVar) {
            this.f26133a = context;
            this.f26134b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k.AbstractC2374a.e b9 = k.AbstractC2374a.b(this.f26133a);
                k.AbstractC2374a.e(b9);
                this.f26134b.c(k.AbstractC2374a.c(b9.a()));
            } catch (java.io.IOException | java.lang.InterruptedException | java.util.concurrent.TimeoutException | k.d e9) {
                this.f26134b.f(e9);
            }
        }
    }

    /* renamed from: k.a$c */
    class c implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.Future f26135a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f26136b;

        c(java.util.concurrent.Future future, androidx.concurrent.futures.c.a aVar) {
            this.f26135a = future;
            this.f26136b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26135a.isDone()) {
                return;
            }
            this.f26136b.f(new java.util.concurrent.TimeoutException());
            this.f26135a.cancel(true);
        }
    }

    /* renamed from: k.a$d */
    class d implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.AbstractC2374a.e f26137a;

        d(k.AbstractC2374a.e eVar) {
            this.f26137a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.C2707a a9 = this.f26137a.a();
            if (a9.i(this.f26137a.b())) {
                k.b.a(k.AbstractC2374a.f26131d, a9, null);
            }
        }
    }

    /* renamed from: k.a$e */
    static abstract class e {
        e() {
        }

        static k.AbstractC2374a.e c(l.C2707a c2707a, long j9) {
            return new k.f(c2707a, j9);
        }

        abstract l.C2707a a();

        abstract long b();
    }

    public static Y4.d a(android.content.Context context) {
        return androidx.concurrent.futures.c.a(new k.AbstractC2374a.C0338a(context.getApplicationContext()));
    }

    static k.AbstractC2374a.e b(android.content.Context context) {
        k.AbstractC2374a.e h9;
        k.AbstractC2374a.e h10 = h();
        if (h10 != null) {
            return h10;
        }
        synchronized (f26130c) {
            try {
                h9 = h();
                if (h9 == null) {
                    l.C2707a c2707a = new l.C2707a(context);
                    f26131d.set(c2707a);
                    h9 = k.AbstractC2374a.e.c(c2707a, 0L);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return h9;
    }

    static k.c c(l.C2707a c2707a) {
        m.InterfaceC2926a c9 = c2707a.c();
        try {
            java.lang.String id = c9.getId();
            if (id == null || id.trim().isEmpty()) {
                throw new k.d("Advertising ID Provider does not returns an Advertising ID.");
            }
            return k.c.a().b(id).d(c2707a.e()).c(c9.d0()).a();
        } catch (android.os.RemoteException e9) {
            throw new java.io.IOException("Remote exception", e9);
        } catch (java.lang.RuntimeException e10) {
            throw new k.d("Advertising ID Provider throws a exception.", e10);
        }
    }

    public static boolean d(android.content.Context context) {
        return !k.e.a(context.getPackageManager()).isEmpty();
    }

    static void e(k.AbstractC2374a.e eVar) {
        f26129b.schedule(new k.AbstractC2374a.d(eVar), 30L, java.util.concurrent.TimeUnit.SECONDS);
    }

    private static void f(java.util.concurrent.Future future, androidx.concurrent.futures.c.a aVar) {
        f26129b.schedule(new k.AbstractC2374a.c(future, aVar), 20L, java.util.concurrent.TimeUnit.SECONDS);
    }

    static void g(android.content.Context context, androidx.concurrent.futures.c.a aVar) {
        f(f26128a.submit(new k.AbstractC2374a.b(context, aVar)), aVar);
    }

    private static k.AbstractC2374a.e h() {
        l.C2707a c2707a = (l.C2707a) f26131d.get();
        if (c2707a == null) {
            return null;
        }
        long a9 = c2707a.a();
        if (a9 >= 0) {
            return k.AbstractC2374a.e.c(c2707a, a9);
        }
        return null;
    }
}
