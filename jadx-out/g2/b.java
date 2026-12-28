package g2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final g2.b.a f24048b = new g2.b.a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final g2.b f24049c = new g2.b();

    /* renamed from: d, reason: collision with root package name */
    private static final int f24050d;

    /* renamed from: e, reason: collision with root package name */
    private static final int f24051e;

    /* renamed from: f, reason: collision with root package name */
    private static final int f24052f;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f24053a = new g2.b.ExecutorC0315b();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.util.concurrent.ExecutorService a() {
            java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(g2.b.f24051e, g2.b.f24052f, 1L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return threadPoolExecutor;
        }

        public final java.util.concurrent.Executor b() {
            return g2.b.f24049c.f24053a;
        }

        private a() {
        }
    }

    /* renamed from: g2.b$b, reason: collision with other inner class name */
    private static final class ExecutorC0315b implements java.util.concurrent.Executor {
        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable command) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
            new android.os.Handler(android.os.Looper.getMainLooper()).post(command);
        }
    }

    static {
        int availableProcessors = java.lang.Runtime.getRuntime().availableProcessors();
        f24050d = availableProcessors;
        f24051e = availableProcessors + 1;
        f24052f = (availableProcessors * 2) + 1;
    }

    private b() {
    }
}
