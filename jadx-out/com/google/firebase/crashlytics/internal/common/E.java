package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class E {

    class a implements java.util.concurrent.ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f22013a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.atomic.AtomicLong f22014b;

        /* renamed from: com.google.firebase.crashlytics.internal.common.E$a$a, reason: collision with other inner class name */
        class C0272a extends com.google.firebase.crashlytics.internal.common.AbstractRunnableC1838c {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ java.lang.Runnable f22015a;

            C0272a(java.lang.Runnable runnable) {
                this.f22015a = runnable;
            }

            @Override // com.google.firebase.crashlytics.internal.common.AbstractRunnableC1838c
            public void a() {
                this.f22015a.run();
            }
        }

        a(java.lang.String str, java.util.concurrent.atomic.AtomicLong atomicLong) {
            this.f22013a = str;
            this.f22014b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable runnable) {
            java.lang.Thread newThread = java.util.concurrent.Executors.defaultThreadFactory().newThread(new com.google.firebase.crashlytics.internal.common.E.a.C0272a(runnable));
            newThread.setName(this.f22013a + this.f22014b.getAndIncrement());
            return newThread;
        }
    }

    class b extends com.google.firebase.crashlytics.internal.common.AbstractRunnableC1838c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f22017a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.ExecutorService f22018b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f22019c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.TimeUnit f22020d;

        b(java.lang.String str, java.util.concurrent.ExecutorService executorService, long j9, java.util.concurrent.TimeUnit timeUnit) {
            this.f22017a = str;
            this.f22018b = executorService;
            this.f22019c = j9;
            this.f22020d = timeUnit;
        }

        @Override // com.google.firebase.crashlytics.internal.common.AbstractRunnableC1838c
        public void a() {
            try {
                s5.f.f().b("Executing shutdown hook for " + this.f22017a);
                this.f22018b.shutdown();
                if (this.f22018b.awaitTermination(this.f22019c, this.f22020d)) {
                    return;
                }
                s5.f.f().b(this.f22017a + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f22018b.shutdownNow();
            } catch (java.lang.InterruptedException unused) {
                s5.f.f().b(java.lang.String.format(java.util.Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f22017a));
                this.f22018b.shutdownNow();
            }
        }
    }

    private static void a(java.lang.String str, java.util.concurrent.ExecutorService executorService) {
        b(str, executorService, 2L, java.util.concurrent.TimeUnit.SECONDS);
    }

    private static void b(java.lang.String str, java.util.concurrent.ExecutorService executorService, long j9, java.util.concurrent.TimeUnit timeUnit) {
        java.lang.Runtime.getRuntime().addShutdownHook(new java.lang.Thread(new com.google.firebase.crashlytics.internal.common.E.b(str, executorService, j9, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static java.util.concurrent.ExecutorService c(java.lang.String str) {
        java.util.concurrent.ExecutorService e9 = e(d(str), new java.util.concurrent.ThreadPoolExecutor.DiscardPolicy());
        a(str, e9);
        return e9;
    }

    public static java.util.concurrent.ThreadFactory d(java.lang.String str) {
        return new com.google.firebase.crashlytics.internal.common.E.a(str, new java.util.concurrent.atomic.AtomicLong(1L));
    }

    private static java.util.concurrent.ExecutorService e(java.util.concurrent.ThreadFactory threadFactory, java.util.concurrent.RejectedExecutionHandler rejectedExecutionHandler) {
        return java.util.concurrent.Executors.unconfigurableExecutorService(new java.util.concurrent.ThreadPoolExecutor(1, 1, 0L, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
