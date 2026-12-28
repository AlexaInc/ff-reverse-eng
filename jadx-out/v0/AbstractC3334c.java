package v0;

/* renamed from: v0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC3334c {

    /* renamed from: e, reason: collision with root package name */
    private static android.os.Handler f31086e;

    /* renamed from: b, reason: collision with root package name */
    private volatile v0.AbstractC3334c.e f31088b = v0.AbstractC3334c.e.PENDING;

    /* renamed from: c, reason: collision with root package name */
    final java.util.concurrent.atomic.AtomicBoolean f31089c = new java.util.concurrent.atomic.AtomicBoolean();

    /* renamed from: d, reason: collision with root package name */
    final java.util.concurrent.atomic.AtomicBoolean f31090d = new java.util.concurrent.atomic.AtomicBoolean();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.FutureTask f31087a = new v0.AbstractC3334c.b(new v0.AbstractC3334c.a());

    /* renamed from: v0.c$a */
    class a implements java.util.concurrent.Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public java.lang.Object call() {
            v0.AbstractC3334c.this.f31090d.set(true);
            java.lang.Object obj = null;
            try {
                android.os.Process.setThreadPriority(10);
                obj = v0.AbstractC3334c.this.b();
                android.os.Binder.flushPendingCommands();
                return obj;
            } finally {
            }
        }
    }

    /* renamed from: v0.c$b */
    class b extends java.util.concurrent.FutureTask {
        b(java.util.concurrent.Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                v0.AbstractC3334c.this.j(get());
            } catch (java.lang.InterruptedException e9) {
                android.util.Log.w("AsyncTask", e9);
            } catch (java.util.concurrent.CancellationException unused) {
                v0.AbstractC3334c.this.j(null);
            } catch (java.util.concurrent.ExecutionException e10) {
                throw new java.lang.RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
            } catch (java.lang.Throwable th) {
                throw new java.lang.RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* renamed from: v0.c$c, reason: collision with other inner class name */
    class RunnableC0394c implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f31093a;

        RunnableC0394c(java.lang.Object obj) {
            this.f31093a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            v0.AbstractC3334c.this.d(this.f31093a);
        }
    }

    /* renamed from: v0.c$d */
    static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31095a;

        static {
            int[] iArr = new int[v0.AbstractC3334c.e.values().length];
            f31095a = iArr;
            try {
                iArr[v0.AbstractC3334c.e.RUNNING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f31095a[v0.AbstractC3334c.e.FINISHED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: v0.c$e */
    public enum e {
        PENDING,
        RUNNING,
        FINISHED
    }

    AbstractC3334c() {
    }

    private static android.os.Handler e() {
        android.os.Handler handler;
        synchronized (v0.AbstractC3334c.class) {
            try {
                if (f31086e == null) {
                    f31086e = new android.os.Handler(android.os.Looper.getMainLooper());
                }
                handler = f31086e;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final boolean a(boolean z9) {
        this.f31089c.set(true);
        return this.f31087a.cancel(z9);
    }

    protected abstract java.lang.Object b();

    public final void c(java.util.concurrent.Executor executor) {
        if (this.f31088b == v0.AbstractC3334c.e.PENDING) {
            this.f31088b = v0.AbstractC3334c.e.RUNNING;
            executor.execute(this.f31087a);
            return;
        }
        int i9 = v0.AbstractC3334c.d.f31095a[this.f31088b.ordinal()];
        if (i9 == 1) {
            throw new java.lang.IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i9 == 2) {
            throw new java.lang.IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new java.lang.IllegalStateException("We should never reach this state");
    }

    void d(java.lang.Object obj) {
        if (f()) {
            g(obj);
        } else {
            h(obj);
        }
        this.f31088b = v0.AbstractC3334c.e.FINISHED;
    }

    public final boolean f() {
        return this.f31089c.get();
    }

    protected abstract void g(java.lang.Object obj);

    protected abstract void h(java.lang.Object obj);

    void i(java.lang.Object obj) {
        e().post(new v0.AbstractC3334c.RunnableC0394c(obj));
    }

    void j(java.lang.Object obj) {
        if (this.f31090d.get()) {
            return;
        }
        i(obj);
    }
}
