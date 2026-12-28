package c1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b {

    /* renamed from: b, reason: collision with root package name */
    private static final b f9262b = new b();

    /* renamed from: c, reason: collision with root package name */
    private static final int f9263c;

    /* renamed from: d, reason: collision with root package name */
    static final int f9264d;

    /* renamed from: e, reason: collision with root package name */
    static final int f9265e;

    /* renamed from: a, reason: collision with root package name */
    private final Executor f9266a = new ExecutorC0147b();

    /* renamed from: c1.b$b, reason: collision with other inner class name */
    private static class ExecutorC0147b implements Executor {
        private ExecutorC0147b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f9263c = availableProcessors;
        f9264d = availableProcessors + 1;
        f9265e = (availableProcessors * 2) + 1;
    }

    private b() {
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor, boolean z5) {
        threadPoolExecutor.allowCoreThreadTimeOut(z5);
    }

    public static ExecutorService b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f9264d, f9265e, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        a(threadPoolExecutor, true);
        return threadPoolExecutor;
    }

    public static Executor c() {
        return f9262b.f9266a;
    }
}
