package c1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class i {

    /* renamed from: i, reason: collision with root package name */
    public static final java.util.concurrent.ExecutorService f12275i = c1.c.a();

    /* renamed from: j, reason: collision with root package name */
    private static final java.util.concurrent.Executor f12276j = c1.c.b();

    /* renamed from: k, reason: collision with root package name */
    public static final java.util.concurrent.Executor f12277k = c1.b.c();

    /* renamed from: l, reason: collision with root package name */
    private static c1.i f12278l = new c1.i((java.lang.Object) null);

    /* renamed from: m, reason: collision with root package name */
    private static c1.i f12279m = new c1.i(java.lang.Boolean.TRUE);

    /* renamed from: n, reason: collision with root package name */
    private static c1.i f12280n = new c1.i(java.lang.Boolean.FALSE);

    /* renamed from: o, reason: collision with root package name */
    private static c1.i f12281o = new c1.i(true);

    /* renamed from: b, reason: collision with root package name */
    private boolean f12283b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f12284c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.Object f12285d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Exception f12286e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f12287f;

    /* renamed from: g, reason: collision with root package name */
    private c1.k f12288g;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f12282a = new java.lang.Object();

    /* renamed from: h, reason: collision with root package name */
    private java.util.List f12289h = new java.util.ArrayList();

    class a implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f12290a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f12291b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.Executor f12292c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c1.d f12293d;

        a(c1.j jVar, c1.g gVar, java.util.concurrent.Executor executor, c1.d dVar) {
            this.f12290a = jVar;
            this.f12291b = gVar;
            this.f12292c = executor;
            this.f12293d = dVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.Void a(c1.i iVar) {
            c1.i.j(this.f12290a, this.f12291b, iVar, this.f12292c, this.f12293d);
            return null;
        }
    }

    class b implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f12295a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f12296b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.Executor f12297c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c1.d f12298d;

        b(c1.j jVar, c1.g gVar, java.util.concurrent.Executor executor, c1.d dVar) {
            this.f12295a = jVar;
            this.f12296b = gVar;
            this.f12297c = executor;
            this.f12298d = dVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.Void a(c1.i iVar) {
            c1.i.i(this.f12295a, this.f12296b, iVar, this.f12297c, this.f12298d);
            return null;
        }
    }

    class c implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f12300a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f12301b;

        c(c1.d dVar, c1.g gVar) {
            this.f12300a = dVar;
            this.f12301b = gVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c1.i a(c1.i iVar) {
            c1.d dVar = this.f12300a;
            return (dVar == null || !dVar.a()) ? iVar.z() ? c1.i.s(iVar.u()) : iVar.x() ? c1.i.h() : iVar.k(this.f12301b) : c1.i.h();
        }
    }

    class d implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f12303a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f12304b;

        d(c1.d dVar, c1.g gVar) {
            this.f12303a = dVar;
            this.f12304b = gVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c1.i a(c1.i iVar) {
            c1.d dVar = this.f12303a;
            return (dVar == null || !dVar.a()) ? iVar.z() ? c1.i.s(iVar.u()) : iVar.x() ? c1.i.h() : iVar.n(this.f12304b) : c1.i.h();
        }
    }

    static class e implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f12306a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f12307b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1.g f12308c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c1.i f12309d;

        e(c1.d dVar, c1.j jVar, c1.g gVar, c1.i iVar) {
            this.f12306a = dVar;
            this.f12307b = jVar;
            this.f12308c = gVar;
            this.f12309d = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.d dVar = this.f12306a;
            if (dVar != null && dVar.a()) {
                this.f12307b.b();
                return;
            }
            try {
                this.f12307b.d(this.f12308c.a(this.f12309d));
            } catch (java.util.concurrent.CancellationException unused) {
                this.f12307b.b();
            } catch (java.lang.Exception e9) {
                this.f12307b.c(e9);
            }
        }
    }

    static class f implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f12310a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f12311b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1.g f12312c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c1.i f12313d;

        class a implements c1.g {
            a() {
            }

            @Override // c1.g
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public java.lang.Void a(c1.i iVar) {
                c1.d dVar = c1.i.f.this.f12310a;
                if (dVar != null && dVar.a()) {
                    c1.i.f.this.f12311b.b();
                    return null;
                }
                if (iVar.x()) {
                    c1.i.f.this.f12311b.b();
                } else if (iVar.z()) {
                    c1.i.f.this.f12311b.c(iVar.u());
                } else {
                    c1.i.f.this.f12311b.d(iVar.v());
                }
                return null;
            }
        }

        f(c1.d dVar, c1.j jVar, c1.g gVar, c1.i iVar) {
            this.f12310a = dVar;
            this.f12311b = jVar;
            this.f12312c = gVar;
            this.f12313d = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.d dVar = this.f12310a;
            if (dVar != null && dVar.a()) {
                this.f12311b.b();
                return;
            }
            try {
                c1.i iVar = (c1.i) this.f12312c.a(this.f12313d);
                if (iVar == null) {
                    this.f12311b.d(null);
                } else {
                    iVar.k(new c1.i.f.a());
                }
            } catch (java.util.concurrent.CancellationException unused) {
                this.f12311b.b();
            } catch (java.lang.Exception e9) {
                this.f12311b.c(e9);
            }
        }
    }

    static class g implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f12315a;

        g(c1.j jVar) {
            this.f12315a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12315a.g(null);
        }
    }

    static class h implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.ScheduledFuture f12316a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f12317b;

        h(java.util.concurrent.ScheduledFuture scheduledFuture, c1.j jVar) {
            this.f12316a = scheduledFuture;
            this.f12317b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12316a.cancel(true);
            this.f12317b.e();
        }
    }

    /* renamed from: c1.i$i, reason: collision with other inner class name */
    static class RunnableC0213i implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f12318a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f12319b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.Callable f12320c;

        RunnableC0213i(c1.d dVar, c1.j jVar, java.util.concurrent.Callable callable) {
            this.f12318a = dVar;
            this.f12319b = jVar;
            this.f12320c = callable;
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.d dVar = this.f12318a;
            if (dVar != null && dVar.a()) {
                this.f12319b.b();
                return;
            }
            try {
                this.f12319b.d(this.f12320c.call());
            } catch (java.util.concurrent.CancellationException unused) {
                this.f12319b.b();
            } catch (java.lang.Exception e9) {
                this.f12319b.c(e9);
            }
        }
    }

    static class j implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean f12321a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f12322b;

        j(java.util.concurrent.atomic.AtomicBoolean atomicBoolean, c1.j jVar) {
            this.f12321a = atomicBoolean;
            this.f12322b = jVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.Void a(c1.i iVar) {
            if (this.f12321a.compareAndSet(false, true)) {
                this.f12322b.d(iVar);
                return null;
            }
            iVar.u();
            return null;
        }
    }

    static class k implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.Collection f12323a;

        k(java.util.Collection collection) {
            this.f12323a = collection;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.util.List a(c1.i iVar) {
            if (this.f12323a.size() == 0) {
                return java.util.Collections.EMPTY_LIST;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.Iterator it = this.f12323a.iterator();
            while (it.hasNext()) {
                arrayList.add(((c1.i) it.next()).v());
            }
            return arrayList;
        }
    }

    static class l implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f12324a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.util.ArrayList f12325b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean f12326c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.atomic.AtomicInteger f12327d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ c1.j f12328e;

        l(java.lang.Object obj, java.util.ArrayList arrayList, java.util.concurrent.atomic.AtomicBoolean atomicBoolean, java.util.concurrent.atomic.AtomicInteger atomicInteger, c1.j jVar) {
            this.f12324a = obj;
            this.f12325b = arrayList;
            this.f12326c = atomicBoolean;
            this.f12327d = atomicInteger;
            this.f12328e = jVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.Void a(c1.i iVar) {
            if (iVar.z()) {
                synchronized (this.f12324a) {
                    this.f12325b.add(iVar.u());
                }
            }
            if (iVar.x()) {
                this.f12326c.set(true);
            }
            if (this.f12327d.decrementAndGet() == 0) {
                if (this.f12325b.size() != 0) {
                    if (this.f12325b.size() == 1) {
                        this.f12328e.c((java.lang.Exception) this.f12325b.get(0));
                    } else {
                        this.f12328e.c(new c1.C0974a(java.lang.String.format("There were %d exceptions.", java.lang.Integer.valueOf(this.f12325b.size())), this.f12325b));
                    }
                } else if (this.f12326c.get()) {
                    this.f12328e.b();
                } else {
                    this.f12328e.d(null);
                }
            }
            return null;
        }
    }

    public interface m {
    }

    i() {
    }

    private void G() {
        synchronized (this.f12282a) {
            java.util.Iterator it = this.f12289h.iterator();
            while (it.hasNext()) {
                try {
                    ((c1.g) it.next()).a(this);
                } catch (java.lang.RuntimeException e9) {
                    throw e9;
                } catch (java.lang.Exception e10) {
                    throw new java.lang.RuntimeException(e10);
                }
            }
            this.f12289h = null;
        }
    }

    public static c1.i L(java.util.Collection collection) {
        if (collection.size() == 0) {
            return t(null);
        }
        c1.j jVar = new c1.j();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.Object obj = new java.lang.Object();
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(collection.size());
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((c1.i) it.next()).k(new c1.i.l(obj, arrayList, atomicBoolean, atomicInteger, jVar));
        }
        return jVar.a();
    }

    public static c1.i M(java.util.Collection collection) {
        return L(collection).A(new c1.i.k(collection));
    }

    public static c1.i N(java.util.Collection collection) {
        if (collection.size() == 0) {
            return t(null);
        }
        c1.j jVar = new c1.j();
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((c1.i) it.next()).k(new c1.i.j(atomicBoolean, jVar));
        }
        return jVar.a();
    }

    public static c1.i c(java.util.concurrent.Callable callable, c1.d dVar) {
        return e(callable, f12276j, dVar);
    }

    public static c1.i d(java.util.concurrent.Callable callable, java.util.concurrent.Executor executor) {
        return e(callable, executor, null);
    }

    public static c1.i e(java.util.concurrent.Callable callable, java.util.concurrent.Executor executor, c1.d dVar) {
        c1.j jVar = new c1.j();
        try {
            executor.execute(new c1.i.RunnableC0213i(dVar, jVar, callable));
        } catch (java.lang.Exception e9) {
            jVar.c(new c1.h(e9));
        }
        return jVar.a();
    }

    public static c1.i f(java.util.concurrent.Callable callable) {
        return e(callable, f12275i, null);
    }

    public static c1.i g(java.util.concurrent.Callable callable, c1.d dVar) {
        return e(callable, f12275i, dVar);
    }

    public static c1.i h() {
        return f12281o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(c1.j jVar, c1.g gVar, c1.i iVar, java.util.concurrent.Executor executor, c1.d dVar) {
        try {
            executor.execute(new c1.i.f(dVar, jVar, gVar, iVar));
        } catch (java.lang.Exception e9) {
            jVar.c(new c1.h(e9));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(c1.j jVar, c1.g gVar, c1.i iVar, java.util.concurrent.Executor executor, c1.d dVar) {
        try {
            executor.execute(new c1.i.e(dVar, jVar, gVar, iVar));
        } catch (java.lang.Exception e9) {
            jVar.c(new c1.h(e9));
        }
    }

    public static c1.i q(long j9, c1.d dVar) {
        return r(j9, c1.c.d(), dVar);
    }

    static c1.i r(long j9, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, c1.d dVar) {
        if (dVar != null && dVar.a()) {
            return h();
        }
        if (j9 <= 0) {
            return t(null);
        }
        c1.j jVar = new c1.j();
        java.util.concurrent.ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new c1.i.g(jVar), j9, java.util.concurrent.TimeUnit.MILLISECONDS);
        if (dVar != null) {
            dVar.b(new c1.i.h(schedule, jVar));
        }
        return jVar.a();
    }

    public static c1.i s(java.lang.Exception exc) {
        c1.j jVar = new c1.j();
        jVar.c(exc);
        return jVar.a();
    }

    public static c1.i t(java.lang.Object obj) {
        if (obj == null) {
            return f12278l;
        }
        if (obj instanceof java.lang.Boolean) {
            return ((java.lang.Boolean) obj).booleanValue() ? f12279m : f12280n;
        }
        c1.j jVar = new c1.j();
        jVar.d(obj);
        return jVar.a();
    }

    public static c1.i.m w() {
        return null;
    }

    public c1.i A(c1.g gVar) {
        return B(gVar, f12276j, null);
    }

    public c1.i B(c1.g gVar, java.util.concurrent.Executor executor, c1.d dVar) {
        return o(new c1.i.c(dVar, gVar), executor);
    }

    public c1.i C(c1.g gVar) {
        return E(gVar, f12276j);
    }

    public c1.i D(c1.g gVar, c1.d dVar) {
        return F(gVar, f12276j, dVar);
    }

    public c1.i E(c1.g gVar, java.util.concurrent.Executor executor) {
        return F(gVar, executor, null);
    }

    public c1.i F(c1.g gVar, java.util.concurrent.Executor executor, c1.d dVar) {
        return o(new c1.i.d(dVar, gVar), executor);
    }

    boolean H() {
        synchronized (this.f12282a) {
            try {
                if (this.f12283b) {
                    return false;
                }
                this.f12283b = true;
                this.f12284c = true;
                this.f12282a.notifyAll();
                G();
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    boolean I(java.lang.Exception exc) {
        synchronized (this.f12282a) {
            try {
                if (this.f12283b) {
                    return false;
                }
                this.f12283b = true;
                this.f12286e = exc;
                this.f12287f = false;
                this.f12282a.notifyAll();
                G();
                if (!this.f12287f) {
                    w();
                }
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    boolean J(java.lang.Object obj) {
        synchronized (this.f12282a) {
            try {
                if (this.f12283b) {
                    return false;
                }
                this.f12283b = true;
                this.f12285d = obj;
                this.f12282a.notifyAll();
                G();
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void K() {
        synchronized (this.f12282a) {
            try {
                if (!y()) {
                    this.f12282a.wait();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public c1.i k(c1.g gVar) {
        return m(gVar, f12276j, null);
    }

    public c1.i l(c1.g gVar, java.util.concurrent.Executor executor) {
        return m(gVar, executor, null);
    }

    public c1.i m(c1.g gVar, java.util.concurrent.Executor executor, c1.d dVar) {
        c1.g gVar2;
        java.util.concurrent.Executor executor2;
        c1.d dVar2;
        c1.j jVar = new c1.j();
        synchronized (this.f12282a) {
            try {
                try {
                    boolean y9 = y();
                    if (y9) {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                    } else {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                        this.f12289h.add(new c1.i.a(jVar, gVar2, executor2, dVar2));
                    }
                    if (y9) {
                        j(jVar, gVar2, this, executor2, dVar2);
                    }
                    return jVar.a();
                } catch (java.lang.Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        }
    }

    public c1.i n(c1.g gVar) {
        return p(gVar, f12276j, null);
    }

    public c1.i o(c1.g gVar, java.util.concurrent.Executor executor) {
        return p(gVar, executor, null);
    }

    public c1.i p(c1.g gVar, java.util.concurrent.Executor executor, c1.d dVar) {
        c1.g gVar2;
        java.util.concurrent.Executor executor2;
        c1.d dVar2;
        c1.j jVar = new c1.j();
        synchronized (this.f12282a) {
            try {
                try {
                    boolean y9 = y();
                    if (y9) {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                    } else {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                        this.f12289h.add(new c1.i.b(jVar, gVar2, executor2, dVar2));
                    }
                    if (y9) {
                        i(jVar, gVar2, this, executor2, dVar2);
                    }
                    return jVar.a();
                } catch (java.lang.Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        }
    }

    public java.lang.Exception u() {
        java.lang.Exception exc;
        synchronized (this.f12282a) {
            try {
                if (this.f12286e != null) {
                    this.f12287f = true;
                }
                exc = this.f12286e;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public java.lang.Object v() {
        java.lang.Object obj;
        synchronized (this.f12282a) {
            obj = this.f12285d;
        }
        return obj;
    }

    public boolean x() {
        boolean z9;
        synchronized (this.f12282a) {
            z9 = this.f12284c;
        }
        return z9;
    }

    public boolean y() {
        boolean z9;
        synchronized (this.f12282a) {
            z9 = this.f12283b;
        }
        return z9;
    }

    public boolean z() {
        boolean z9;
        synchronized (this.f12282a) {
            z9 = u() != null;
        }
        return z9;
    }

    private i(java.lang.Object obj) {
        J(obj);
    }

    private i(boolean z9) {
        if (z9) {
            H();
        } else {
            J(null);
        }
    }
}
