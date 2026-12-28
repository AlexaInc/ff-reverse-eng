package B6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final int f163a;

    /* renamed from: b, reason: collision with root package name */
    private static final int f164b;

    /* renamed from: c, reason: collision with root package name */
    private static final int f165c;

    class a implements java.util.concurrent.ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f166a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.atomic.AtomicLong f167b;

        a(java.lang.String str, java.util.concurrent.atomic.AtomicLong atomicLong) {
            this.f166a = str;
            this.f167b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable runnable) {
            java.lang.Thread newThread = java.util.concurrent.Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName(this.f166a + this.f167b.getAndIncrement());
            return newThread;
        }
    }

    class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.ExecutorService f168a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f169b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.TimeUnit f170c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ java.lang.String f171d;

        b(java.util.concurrent.ExecutorService executorService, long j9, java.util.concurrent.TimeUnit timeUnit, java.lang.String str) {
            this.f168a = executorService;
            this.f169b = j9;
            this.f170c = timeUnit;
            this.f171d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f168a.shutdown();
                if (this.f168a.awaitTermination(this.f169b, this.f170c)) {
                    return;
                }
                com.twitter.sdk.android.core.l.g().c("Twitter", this.f171d + " did not shutdown in the allocated time. Requesting immediate shutdown.");
                this.f168a.shutdownNow();
            } catch (java.lang.InterruptedException unused) {
                com.twitter.sdk.android.core.l.g().c("Twitter", java.lang.String.format(java.util.Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f171d));
                this.f168a.shutdownNow();
            }
        }
    }

    static {
        int availableProcessors = java.lang.Runtime.getRuntime().availableProcessors();
        f163a = availableProcessors;
        f164b = availableProcessors + 1;
        f165c = (availableProcessors * 2) + 1;
    }

    static void a(java.lang.String str, java.util.concurrent.ExecutorService executorService) {
        b(str, executorService, 1L, java.util.concurrent.TimeUnit.SECONDS);
    }

    static void b(java.lang.String str, java.util.concurrent.ExecutorService executorService, long j9, java.util.concurrent.TimeUnit timeUnit) {
        java.lang.Runtime.getRuntime().addShutdownHook(new java.lang.Thread(new B6.c.b(executorService, j9, timeUnit, str), "Twitter Shutdown Hook for " + str));
    }

    public static java.util.concurrent.ExecutorService c(java.lang.String str) {
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(f164b, f165c, 1L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), d(str));
        a(str, threadPoolExecutor);
        return threadPoolExecutor;
    }

    static java.util.concurrent.ThreadFactory d(java.lang.String str) {
        return new B6.c.a(str, new java.util.concurrent.atomic.AtomicLong(1L));
    }
}
