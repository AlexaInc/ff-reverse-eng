package d6;

/* renamed from: d6.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C1915j extends j4.AbstractExecutorServiceC2357u {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.ThreadLocal f23339b = new java.lang.ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ThreadPoolExecutor f23340a;

    public C1915j() {
        final java.util.concurrent.ThreadFactory defaultThreadFactory = java.util.concurrent.Executors.defaultThreadFactory();
        int availableProcessors = java.lang.Runtime.getRuntime().availableProcessors();
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), new java.util.concurrent.ThreadFactory() { // from class: d6.v
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(final java.lang.Runnable runnable) {
                return defaultThreadFactory.newThread(new java.lang.Runnable() { // from class: d6.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        d6.C1915j.e(runnable);
                    }
                });
            }
        });
        this.f23340a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    static /* synthetic */ void e(java.lang.Runnable runnable) {
        f23339b.set(new java.util.ArrayDeque());
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(java.util.Deque deque, java.lang.Runnable runnable) {
        z3.AbstractC3519k.l(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (java.lang.Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // j4.Y
    protected final /* synthetic */ java.lang.Object a() {
        return this.f23340a;
    }

    @Override // j4.AbstractExecutorServiceC2357u
    protected final java.util.concurrent.ExecutorService b() {
        return this.f23340a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final java.lang.Runnable runnable) {
        java.util.Deque deque = (java.util.Deque) f23339b.get();
        if (deque == null || deque.size() > 1) {
            this.f23340a.execute(new java.lang.Runnable() { // from class: d6.u
                @Override // java.lang.Runnable
                public final void run() {
                    d6.C1915j.f((java.util.Deque) d6.C1915j.f23339b.get(), runnable);
                }
            });
        } else {
            f(deque, runnable);
        }
    }
}
