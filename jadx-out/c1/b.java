package c1;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b {

    /* renamed from: b, reason: collision with root package name */
    private static final c1.b f12254b = new c1.b();

    /* renamed from: c, reason: collision with root package name */
    private static final int f12255c;

    /* renamed from: d, reason: collision with root package name */
    static final int f12256d;

    /* renamed from: e, reason: collision with root package name */
    static final int f12257e;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f12258a = new c1.b.ExecutorC0212b();

    /* renamed from: c1.b$b, reason: collision with other inner class name */
    private static class ExecutorC0212b implements java.util.concurrent.Executor {
        private ExecutorC0212b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable runnable) {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int availableProcessors = java.lang.Runtime.getRuntime().availableProcessors();
        f12255c = availableProcessors;
        f12256d = availableProcessors + 1;
        f12257e = (availableProcessors * 2) + 1;
    }

    private b() {
    }

    public static void a(java.util.concurrent.ThreadPoolExecutor threadPoolExecutor, boolean z9) {
        threadPoolExecutor.allowCoreThreadTimeOut(z9);
    }

    public static java.util.concurrent.ExecutorService b() {
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(f12256d, f12257e, 1L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue());
        a(threadPoolExecutor, true);
        return threadPoolExecutor;
    }

    public static java.util.concurrent.Executor c() {
        return f12254b.f12258a;
    }
}
