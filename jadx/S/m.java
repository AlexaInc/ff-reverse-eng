package S;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class m {

    private static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private String f2342a;

        /* renamed from: b, reason: collision with root package name */
        private int f2343b;

        /* renamed from: S.m$a$a, reason: collision with other inner class name */
        private static class C0045a extends Thread {

            /* renamed from: a, reason: collision with root package name */
            private final int f2344a;

            C0045a(Runnable runnable, String str, int i5) {
                super(runnable, str);
                this.f2344a = i5;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f2344a);
                super.run();
            }
        }

        a(String str, int i5) {
            this.f2342a = str;
            this.f2343b = i5;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0045a(runnable, this.f2342a, this.f2343b);
        }
    }

    private static class b implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f2345a;

        b(Handler handler) {
            this.f2345a = (Handler) V.g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f2345a.post((Runnable) V.g.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f2345a + " is shutting down");
        }
    }

    private static class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private Callable f2346a;

        /* renamed from: b, reason: collision with root package name */
        private V.a f2347b;

        /* renamed from: c, reason: collision with root package name */
        private Handler f2348c;

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ V.a f2349a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f2350b;

            a(V.a aVar, Object obj) {
                this.f2349a = aVar;
                this.f2350b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2349a.accept(this.f2350b);
            }
        }

        c(Handler handler, Callable callable, V.a aVar) {
            this.f2346a = callable;
            this.f2347b = aVar;
            this.f2348c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f2346a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f2348c.post(new a(this.f2347b, obj));
        }
    }

    static ThreadPoolExecutor a(String str, int i5, int i6) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i6, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i5));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static void c(Executor executor, Callable callable, V.a aVar) {
        executor.execute(new c(S.b.a(), callable, aVar));
    }

    static Object d(ExecutorService executorService, Callable callable, int i5) {
        try {
            return executorService.submit(callable).get(i5, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e5) {
            throw e5;
        } catch (ExecutionException e6) {
            throw new RuntimeException(e6);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
