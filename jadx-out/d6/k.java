package d6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class k {

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f23342b = new java.util.concurrent.atomic.AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f23343c = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    protected final d6.n f23341a = new d6.n();

    public com.google.android.gms.tasks.Task a(final java.util.concurrent.Executor executor, final java.util.concurrent.Callable callable, final v4.AbstractC3339a abstractC3339a) {
        z3.AbstractC3519k.p(this.f23342b.get() > 0);
        if (abstractC3339a.a()) {
            return com.google.android.gms.tasks.AbstractC1789c.d();
        }
        final com.google.android.gms.tasks.C1787a c1787a = new com.google.android.gms.tasks.C1787a();
        final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource(c1787a.b());
        this.f23341a.a(new java.util.concurrent.Executor() { // from class: d6.y
            @Override // java.util.concurrent.Executor
            public final void execute(java.lang.Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (java.lang.RuntimeException e9) {
                    if (abstractC3339a.a()) {
                        c1787a.a();
                    } else {
                        taskCompletionSource.b(e9);
                    }
                    throw e9;
                }
            }
        }, new java.lang.Runnable() { // from class: d6.z
            @Override // java.lang.Runnable
            public final void run() {
                d6.k.this.g(abstractC3339a, c1787a, callable, taskCompletionSource);
            }
        });
        return taskCompletionSource.a();
    }

    public abstract void b();

    public void c() {
        this.f23342b.incrementAndGet();
    }

    protected abstract void d();

    public void e(java.util.concurrent.Executor executor) {
        f(executor);
    }

    public com.google.android.gms.tasks.Task f(java.util.concurrent.Executor executor) {
        z3.AbstractC3519k.p(this.f23342b.get() > 0);
        final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        this.f23341a.a(executor, new java.lang.Runnable() { // from class: d6.x
            @Override // java.lang.Runnable
            public final void run() {
                d6.k.this.h(taskCompletionSource);
            }
        });
        return taskCompletionSource.a();
    }

    final /* synthetic */ void g(v4.AbstractC3339a abstractC3339a, com.google.android.gms.tasks.C1787a c1787a, java.util.concurrent.Callable callable, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        try {
            if (abstractC3339a.a()) {
                c1787a.a();
                return;
            }
            try {
                if (!this.f23343c.get()) {
                    b();
                    this.f23343c.set(true);
                }
                if (abstractC3339a.a()) {
                    c1787a.a();
                    return;
                }
                java.lang.Object call = callable.call();
                if (abstractC3339a.a()) {
                    c1787a.a();
                } else {
                    taskCompletionSource.c(call);
                }
            } catch (java.lang.RuntimeException e9) {
                throw new Z5.a("Internal error has occurred when executing ML Kit tasks", 13, e9);
            }
        } catch (java.lang.Exception e10) {
            if (abstractC3339a.a()) {
                c1787a.a();
            } else {
                taskCompletionSource.b(e10);
            }
        }
    }

    final /* synthetic */ void h(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        int decrementAndGet = this.f23342b.decrementAndGet();
        z3.AbstractC3519k.p(decrementAndGet >= 0);
        if (decrementAndGet == 0) {
            d();
            this.f23343c.set(false);
        }
        j4.AbstractC2360x.a();
        taskCompletionSource.c(null);
    }
}
