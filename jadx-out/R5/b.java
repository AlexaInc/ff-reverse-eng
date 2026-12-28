package R5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final R5.a f3822a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile R5.a f3823b;

    /* renamed from: R5.b$b, reason: collision with other inner class name */
    private static class C0069b implements R5.a {
        private C0069b() {
        }

        @Override // R5.a
        public java.util.concurrent.ExecutorService a(java.util.concurrent.ThreadFactory threadFactory, R5.c cVar) {
            return b(1, threadFactory, cVar);
        }

        public java.util.concurrent.ExecutorService b(int i9, java.util.concurrent.ThreadFactory threadFactory, R5.c cVar) {
            java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(i9, i9, 60L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return java.util.concurrent.Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        R5.b.C0069b c0069b = new R5.b.C0069b();
        f3822a = c0069b;
        f3823b = c0069b;
    }

    public static R5.a a() {
        return f3823b;
    }
}
