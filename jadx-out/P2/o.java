package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicInteger f3334a = new java.util.concurrent.atomic.AtomicInteger(1);

    /* renamed from: b, reason: collision with root package name */
    private static final android.os.Handler f3335b = new android.os.Handler(android.os.Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.ScheduledThreadPoolExecutor f3336c = c();

    public static /* synthetic */ java.lang.Thread a(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "VodkaNetwork-" + f3334a.getAndIncrement());
        thread.setDaemon(true);
        return thread;
    }

    public static /* synthetic */ void b(java.lang.Runnable runnable) {
        try {
            runnable.run();
        } catch (java.lang.Throwable th) {
            O8.a.c(th, "Uncaught throwable on network thread", new java.lang.Object[0]);
            throw th;
        }
    }

    private static java.util.concurrent.ScheduledThreadPoolExecutor c() {
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(3, d());
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        return scheduledThreadPoolExecutor;
    }

    private static java.util.concurrent.ThreadFactory d() {
        return new java.util.concurrent.ThreadFactory() { // from class: P2.n
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return P2.o.a(runnable);
            }
        };
    }

    private static java.lang.Runnable e(final java.lang.Runnable runnable) {
        return new java.lang.Runnable() { // from class: P2.m
            @Override // java.lang.Runnable
            public final void run() {
                P2.o.b(runnable);
            }
        };
    }

    public static void f(java.lang.Runnable runnable) {
        if (android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) {
            runnable.run();
        } else {
            f3335b.post(runnable);
        }
    }

    public static void g(java.lang.Runnable runnable) {
        f3336c.execute(e(runnable));
    }

    public static java.util.concurrent.ScheduledFuture h(java.lang.Runnable runnable, long j9, java.util.concurrent.TimeUnit timeUnit) {
        return f3336c.schedule(e(runnable), j9, timeUnit);
    }

    public static java.util.concurrent.ScheduledFuture i(java.lang.Runnable runnable, long j9, long j10, java.util.concurrent.TimeUnit timeUnit) {
        return f3336c.scheduleWithFixedDelay(e(runnable), j9, j10, timeUnit);
    }
}
