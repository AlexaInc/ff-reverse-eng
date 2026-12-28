package S;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class m {

    private static class a implements java.util.concurrent.ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f4015a;

        /* renamed from: b, reason: collision with root package name */
        private int f4016b;

        /* renamed from: S.m$a$a, reason: collision with other inner class name */
        private static class C0076a extends java.lang.Thread {

            /* renamed from: a, reason: collision with root package name */
            private final int f4017a;

            C0076a(java.lang.Runnable runnable, java.lang.String str, int i9) {
                super(runnable, str);
                this.f4017a = i9;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                android.os.Process.setThreadPriority(this.f4017a);
                super.run();
            }
        }

        a(java.lang.String str, int i9) {
            this.f4015a = str;
            this.f4016b = i9;
        }

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable runnable) {
            return new S.m.a.C0076a(runnable, this.f4015a, this.f4016b);
        }
    }

    private static class b implements java.util.concurrent.Executor {

        /* renamed from: a, reason: collision with root package name */
        private final android.os.Handler f4018a;

        b(android.os.Handler handler) {
            this.f4018a = (android.os.Handler) V.g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable runnable) {
            if (this.f4018a.post((java.lang.Runnable) V.g.g(runnable))) {
                return;
            }
            throw new java.util.concurrent.RejectedExecutionException(this.f4018a + " is shutting down");
        }
    }

    private static class c implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private java.util.concurrent.Callable f4019a;

        /* renamed from: b, reason: collision with root package name */
        private V.a f4020b;

        /* renamed from: c, reason: collision with root package name */
        private android.os.Handler f4021c;

        class a implements java.lang.Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ V.a f4022a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ java.lang.Object f4023b;

            a(V.a aVar, java.lang.Object obj) {
                this.f4022a = aVar;
                this.f4023b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f4022a.accept(this.f4023b);
            }
        }

        c(android.os.Handler handler, java.util.concurrent.Callable callable, V.a aVar) {
            this.f4019a = callable;
            this.f4020b = aVar;
            this.f4021c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            java.lang.Object obj;
            try {
                obj = this.f4019a.call();
            } catch (java.lang.Exception unused) {
                obj = null;
            }
            this.f4021c.post(new S.m.c.a(this.f4020b, obj));
        }
    }

    static java.util.concurrent.ThreadPoolExecutor a(java.lang.String str, int i9, int i10) {
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(0, 1, i10, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.LinkedBlockingDeque(), new S.m.a(str, i9));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static java.util.concurrent.Executor b(android.os.Handler handler) {
        return new S.m.b(handler);
    }

    static void c(java.util.concurrent.Executor executor, java.util.concurrent.Callable callable, V.a aVar) {
        executor.execute(new S.m.c(S.b.a(), callable, aVar));
    }

    static java.lang.Object d(java.util.concurrent.ExecutorService executorService, java.util.concurrent.Callable callable, int i9) {
        try {
            return executorService.submit(callable).get(i9, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.lang.InterruptedException e9) {
            throw e9;
        } catch (java.util.concurrent.ExecutionException e10) {
            throw new java.lang.RuntimeException(e10);
        } catch (java.util.concurrent.TimeoutException unused) {
            throw new java.lang.InterruptedException("timeout");
        }
    }
}
