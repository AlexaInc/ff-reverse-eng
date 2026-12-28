package com.garena.android.vodka.engine;

/* loaded from: /home/user/ff_apk/classes.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    private final com.garena.android.vodka.engine.e.c f14854a;

    /* renamed from: b, reason: collision with root package name */
    private final com.garena.android.vodka.engine.e.b f14855b;

    /* renamed from: c, reason: collision with root package name */
    private volatile long f14856c = 500;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f14857d = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f14858e = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: f, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicLong f14859f = new java.util.concurrent.atomic.AtomicLong();

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final long f14860a;

        /* renamed from: b, reason: collision with root package name */
        volatile java.util.concurrent.ScheduledFuture f14861b;

        a(long j9) {
            this.f14860a = j9;
        }
    }

    interface b {
        java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable runnable, long j9, java.util.concurrent.TimeUnit timeUnit);
    }

    interface c {
        void a(boolean z9);
    }

    e(com.garena.android.vodka.engine.e.c cVar, com.garena.android.vodka.engine.e.b bVar) {
        this.f14854a = cVar;
        this.f14855b = bVar;
    }

    private void b() {
        com.garena.android.vodka.engine.e.a aVar = (com.garena.android.vodka.engine.e.a) this.f14858e.getAndSet(null);
        if (aVar == null || aVar.f14861b == null) {
            return;
        }
        aVar.f14861b.cancel(false);
    }

    private void c() {
        if (this.f14857d.get() && this.f14858e.get() == null) {
            long incrementAndGet = this.f14859f.incrementAndGet();
            final com.garena.android.vodka.engine.e.a aVar = new com.garena.android.vodka.engine.e.a(incrementAndGet);
            java.util.concurrent.ScheduledFuture schedule = this.f14855b.schedule(new java.lang.Runnable() { // from class: com.garena.android.vodka.engine.d
                @Override // java.lang.Runnable
                public final void run() {
                    com.garena.android.vodka.engine.e.this.g(aVar);
                }
            }, this.f14856c, java.util.concurrent.TimeUnit.MILLISECONDS);
            aVar.f14861b = schedule;
            if (!k.b.a(this.f14858e, null, aVar)) {
                schedule.cancel(false);
            } else {
                if (this.f14859f.get() == incrementAndGet || !k.b.a(this.f14858e, aVar, null)) {
                    return;
                }
                schedule.cancel(false);
            }
        }
    }

    private void d() {
        b();
        this.f14859f.incrementAndGet();
        if (this.f14857d.compareAndSet(false, true)) {
            this.f14854a.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(com.garena.android.vodka.engine.e.a aVar) {
        if (this.f14859f.get() == aVar.f14860a && k.b.a(this.f14858e, aVar, null) && this.f14857d.getAndSet(false)) {
            this.f14854a.a(false);
        }
    }

    boolean e() {
        return this.f14857d.get();
    }

    void f() {
        b();
        this.f14859f.incrementAndGet();
        this.f14857d.set(false);
    }

    void h(long j9) {
        this.f14856c = j9;
    }

    void i(boolean z9) {
        if (z9) {
            d();
        } else {
            c();
        }
    }
}
