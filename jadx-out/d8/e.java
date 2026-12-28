package d8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e {

    /* renamed from: h, reason: collision with root package name */
    public static final d8.e.b f23412h = new d8.e.b(null);

    /* renamed from: i, reason: collision with root package name */
    public static final d8.e f23413i = new d8.e(new d8.e.c(a8.d.N(a8.d.f6928i + " TaskRunner", true)));

    /* renamed from: j, reason: collision with root package name */
    private static final java.util.logging.Logger f23414j;

    /* renamed from: a, reason: collision with root package name */
    private final d8.e.a f23415a;

    /* renamed from: b, reason: collision with root package name */
    private int f23416b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f23417c;

    /* renamed from: d, reason: collision with root package name */
    private long f23418d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f23419e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f23420f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.Runnable f23421g;

    public interface a {
        void a(d8.e eVar);

        long b();

        void c(d8.e eVar, long j9);

        void execute(java.lang.Runnable runnable);
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.util.logging.Logger a() {
            return d8.e.f23414j;
        }

        private b() {
        }
    }

    public static final class c implements d8.e.a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.concurrent.ThreadPoolExecutor f23422a;

        public c(java.util.concurrent.ThreadFactory threadFactory) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
            this.f23422a = new java.util.concurrent.ThreadPoolExecutor(0, com.google.protobuf.Reader.READ_DONE, 60L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), threadFactory);
        }

        @Override // d8.e.a
        public void a(d8.e taskRunner) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // d8.e.a
        public long b() {
            return java.lang.System.nanoTime();
        }

        @Override // d8.e.a
        public void c(d8.e taskRunner, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            long j10 = j9 / 1000000;
            long j11 = j9 - (1000000 * j10);
            if (j10 > 0 || j9 > 0) {
                taskRunner.wait(j10, (int) j11);
            }
        }

        @Override // d8.e.a
        public void execute(java.lang.Runnable runnable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f23422a.execute(runnable);
        }
    }

    public static final class d implements java.lang.Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d8.AbstractC1917a d9;
            long j9;
            while (true) {
                d8.e eVar = d8.e.this;
                synchronized (eVar) {
                    d9 = eVar.d();
                }
                if (d9 == null) {
                    return;
                }
                d8.C1920d d10 = d9.d();
                kotlin.jvm.internal.Intrinsics.c(d10);
                d8.e eVar2 = d8.e.this;
                boolean isLoggable = d8.e.f23412h.a().isLoggable(java.util.logging.Level.FINE);
                if (isLoggable) {
                    j9 = d10.h().g().b();
                    d8.AbstractC1918b.c(d9, d10, "starting");
                } else {
                    j9 = -1;
                }
                try {
                    try {
                        eVar2.j(d9);
                        kotlin.Unit unit = kotlin.Unit.f27331a;
                        if (isLoggable) {
                            d8.AbstractC1918b.c(d9, d10, "finished run in " + d8.AbstractC1918b.b(d10.h().g().b() - j9));
                        }
                    } finally {
                    }
                } catch (java.lang.Throwable th) {
                    if (isLoggable) {
                        d8.AbstractC1918b.c(d9, d10, "failed a run in " + d8.AbstractC1918b.b(d10.h().g().b() - j9));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        java.util.logging.Logger logger = java.util.logging.Logger.getLogger(d8.e.class.getName());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(logger, "getLogger(TaskRunner::class.java.name)");
        f23414j = logger;
    }

    public e(d8.e.a backend) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backend, "backend");
        this.f23415a = backend;
        this.f23416b = com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER;
        this.f23419e = new java.util.ArrayList();
        this.f23420f = new java.util.ArrayList();
        this.f23421g = new d8.e.d();
    }

    private final void c(d8.AbstractC1917a abstractC1917a, long j9) {
        if (a8.d.f6927h && !java.lang.Thread.holdsLock(this)) {
            throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        d8.C1920d d9 = abstractC1917a.d();
        kotlin.jvm.internal.Intrinsics.c(d9);
        if (d9.c() != abstractC1917a) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        boolean d10 = d9.d();
        d9.m(false);
        d9.l(null);
        this.f23419e.remove(d9);
        if (j9 != -1 && !d10 && !d9.g()) {
            d9.k(abstractC1917a, j9, true);
        }
        if (d9.e().isEmpty()) {
            return;
        }
        this.f23420f.add(d9);
    }

    private final void e(d8.AbstractC1917a abstractC1917a) {
        if (a8.d.f6927h && !java.lang.Thread.holdsLock(this)) {
            throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        abstractC1917a.g(-1L);
        d8.C1920d d9 = abstractC1917a.d();
        kotlin.jvm.internal.Intrinsics.c(d9);
        d9.e().remove(abstractC1917a);
        this.f23420f.remove(d9);
        d9.l(abstractC1917a);
        this.f23419e.add(d9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(d8.AbstractC1917a abstractC1917a) {
        if (a8.d.f6927h && java.lang.Thread.holdsLock(this)) {
            throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        java.lang.Thread currentThread = java.lang.Thread.currentThread();
        java.lang.String name = currentThread.getName();
        currentThread.setName(abstractC1917a.b());
        try {
            long f9 = abstractC1917a.f();
            synchronized (this) {
                c(abstractC1917a, f9);
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
            currentThread.setName(name);
        } catch (java.lang.Throwable th) {
            synchronized (this) {
                c(abstractC1917a, -1L);
                kotlin.Unit unit2 = kotlin.Unit.f27331a;
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final d8.AbstractC1917a d() {
        boolean z9;
        if (a8.d.f6927h && !java.lang.Thread.holdsLock(this)) {
            throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f23420f.isEmpty()) {
            long b9 = this.f23415a.b();
            java.util.Iterator it = this.f23420f.iterator();
            long j9 = Long.MAX_VALUE;
            d8.AbstractC1917a abstractC1917a = null;
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                d8.AbstractC1917a abstractC1917a2 = (d8.AbstractC1917a) ((d8.C1920d) it.next()).e().get(0);
                long max = java.lang.Math.max(0L, abstractC1917a2.c() - b9);
                if (max > 0) {
                    j9 = java.lang.Math.min(max, j9);
                } else {
                    if (abstractC1917a != null) {
                        z9 = true;
                        break;
                    }
                    abstractC1917a = abstractC1917a2;
                }
            }
            if (abstractC1917a != null) {
                e(abstractC1917a);
                if (z9 || (!this.f23417c && !this.f23420f.isEmpty())) {
                    this.f23415a.execute(this.f23421g);
                }
                return abstractC1917a;
            }
            if (this.f23417c) {
                if (j9 < this.f23418d - b9) {
                    this.f23415a.a(this);
                }
                return null;
            }
            this.f23417c = true;
            this.f23418d = b9 + j9;
            try {
                try {
                    this.f23415a.c(this, j9);
                } catch (java.lang.InterruptedException unused) {
                    f();
                }
            } finally {
                this.f23417c = false;
            }
        }
        return null;
    }

    public final void f() {
        int size = this.f23419e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((d8.C1920d) this.f23419e.get(size)).b();
            }
        }
        for (int size2 = this.f23420f.size() - 1; -1 < size2; size2--) {
            d8.C1920d c1920d = (d8.C1920d) this.f23420f.get(size2);
            c1920d.b();
            if (c1920d.e().isEmpty()) {
                this.f23420f.remove(size2);
            }
        }
    }

    public final d8.e.a g() {
        return this.f23415a;
    }

    public final void h(d8.C1920d taskQueue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        if (a8.d.f6927h && !java.lang.Thread.holdsLock(this)) {
            throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.c() == null) {
            if (taskQueue.e().isEmpty()) {
                this.f23420f.remove(taskQueue);
            } else {
                a8.d.c(this.f23420f, taskQueue);
            }
        }
        if (this.f23417c) {
            this.f23415a.a(this);
        } else {
            this.f23415a.execute(this.f23421g);
        }
    }

    public final d8.C1920d i() {
        int i9;
        synchronized (this) {
            i9 = this.f23416b;
            this.f23416b = i9 + 1;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('Q');
        sb.append(i9);
        return new d8.C1920d(this, sb.toString());
    }
}
