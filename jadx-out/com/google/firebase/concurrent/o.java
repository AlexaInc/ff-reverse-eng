package com.google.firebase.concurrent;

/* loaded from: /home/user/ff_apk/classes3.dex */
class o implements java.util.concurrent.ScheduledExecutorService, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ExecutorService f21935a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f21936b;

    o(java.util.concurrent.ExecutorService executorService, java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        this.f21935a = executorService;
        this.f21936b = scheduledExecutorService;
    }

    public static /* synthetic */ void e(java.util.concurrent.Callable callable, com.google.firebase.concurrent.p.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (java.lang.Exception e9) {
            bVar.a(e9);
        }
    }

    public static /* synthetic */ void f(java.lang.Runnable runnable, com.google.firebase.concurrent.p.b bVar) {
        try {
            runnable.run();
        } catch (java.lang.Exception e9) {
            bVar.a(e9);
            throw e9;
        }
    }

    public static /* synthetic */ void i(java.lang.Runnable runnable, com.google.firebase.concurrent.p.b bVar) {
        try {
            runnable.run();
        } catch (java.lang.Exception e9) {
            bVar.a(e9);
        }
    }

    public static /* synthetic */ void k(java.lang.Runnable runnable, com.google.firebase.concurrent.p.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (java.lang.Exception e9) {
            bVar.a(e9);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j9, java.util.concurrent.TimeUnit timeUnit) {
        return this.f21935a.awaitTermination(j9, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        S.h.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable runnable) {
        this.f21935a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public java.util.List invokeAll(java.util.Collection collection) {
        return this.f21935a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public java.lang.Object invokeAny(java.util.Collection collection) {
        return this.f21935a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f21935a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f21935a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public java.util.concurrent.ScheduledFuture schedule(final java.lang.Runnable runnable, final long j9, final java.util.concurrent.TimeUnit timeUnit) {
        return new com.google.firebase.concurrent.p(new com.google.firebase.concurrent.p.c() { // from class: com.google.firebase.concurrent.c
            @Override // com.google.firebase.concurrent.p.c
            public final java.util.concurrent.ScheduledFuture a(com.google.firebase.concurrent.p.b bVar) {
                java.util.concurrent.ScheduledFuture schedule;
                schedule = r0.f21936b.schedule(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.firebase.concurrent.o.this.f21935a.execute(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.google.firebase.concurrent.o.k(r1, r2);
                            }
                        });
                    }
                }, j9, timeUnit);
                return schedule;
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public java.util.concurrent.ScheduledFuture scheduleAtFixedRate(final java.lang.Runnable runnable, final long j9, final long j10, final java.util.concurrent.TimeUnit timeUnit) {
        return new com.google.firebase.concurrent.p(new com.google.firebase.concurrent.p.c() { // from class: com.google.firebase.concurrent.f
            @Override // com.google.firebase.concurrent.p.c
            public final java.util.concurrent.ScheduledFuture a(com.google.firebase.concurrent.p.b bVar) {
                java.util.concurrent.ScheduledFuture scheduleAtFixedRate;
                scheduleAtFixedRate = r0.f21936b.scheduleAtFixedRate(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.firebase.concurrent.o.this.f21935a.execute(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.google.firebase.concurrent.o.f(r1, r2);
                            }
                        });
                    }
                }, j9, j10, timeUnit);
                return scheduleAtFixedRate;
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(final java.lang.Runnable runnable, final long j9, final long j10, final java.util.concurrent.TimeUnit timeUnit) {
        return new com.google.firebase.concurrent.p(new com.google.firebase.concurrent.p.c() { // from class: com.google.firebase.concurrent.g
            @Override // com.google.firebase.concurrent.p.c
            public final java.util.concurrent.ScheduledFuture a(com.google.firebase.concurrent.p.b bVar) {
                java.util.concurrent.ScheduledFuture scheduleWithFixedDelay;
                scheduleWithFixedDelay = r0.f21936b.scheduleWithFixedDelay(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.firebase.concurrent.o.this.f21935a.execute(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.google.firebase.concurrent.o.i(r1, r2);
                            }
                        });
                    }
                }, j9, j10, timeUnit);
                return scheduleWithFixedDelay;
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new java.lang.UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public java.util.List shutdownNow() {
        throw new java.lang.UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public java.util.concurrent.Future submit(java.util.concurrent.Callable callable) {
        return this.f21935a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public java.util.List invokeAll(java.util.Collection collection, long j9, java.util.concurrent.TimeUnit timeUnit) {
        return this.f21935a.invokeAll(collection, j9, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public java.lang.Object invokeAny(java.util.Collection collection, long j9, java.util.concurrent.TimeUnit timeUnit) {
        return this.f21935a.invokeAny(collection, j9, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public java.util.concurrent.ScheduledFuture schedule(final java.util.concurrent.Callable callable, final long j9, final java.util.concurrent.TimeUnit timeUnit) {
        return new com.google.firebase.concurrent.p(new com.google.firebase.concurrent.p.c() { // from class: com.google.firebase.concurrent.h
            @Override // com.google.firebase.concurrent.p.c
            public final java.util.concurrent.ScheduledFuture a(com.google.firebase.concurrent.p.b bVar) {
                java.util.concurrent.ScheduledFuture schedule;
                schedule = r0.f21936b.schedule(new java.util.concurrent.Callable() { // from class: com.google.firebase.concurrent.k
                    @Override // java.util.concurrent.Callable
                    public final java.lang.Object call() {
                        java.util.concurrent.Future submit;
                        submit = com.google.firebase.concurrent.o.this.f21935a.submit(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.n
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.google.firebase.concurrent.o.e(r1, r2);
                            }
                        });
                        return submit;
                    }
                }, j9, timeUnit);
                return schedule;
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public java.util.concurrent.Future submit(java.lang.Runnable runnable, java.lang.Object obj) {
        return this.f21935a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public java.util.concurrent.Future submit(java.lang.Runnable runnable) {
        return this.f21935a.submit(runnable);
    }
}
