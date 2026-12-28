package com.garena.android.vodka.engine;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    private final c f11771a;

    /* renamed from: b, reason: collision with root package name */
    private final b f11772b;

    /* renamed from: c, reason: collision with root package name */
    private volatile long f11773c = 500;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f11774d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private final AtomicReference f11775e = new AtomicReference();

    /* renamed from: f, reason: collision with root package name */
    private final AtomicLong f11776f = new AtomicLong();

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final long f11777a;

        /* renamed from: b, reason: collision with root package name */
        volatile ScheduledFuture f11778b;

        a(long j5) {
            this.f11777a = j5;
        }
    }

    interface b {
        ScheduledFuture schedule(Runnable runnable, long j5, TimeUnit timeUnit);
    }

    interface c {
        void a(boolean z5);
    }

    e(c cVar, b bVar) {
        this.f11771a = cVar;
        this.f11772b = bVar;
    }

    private void b() {
        a aVar = (a) this.f11775e.getAndSet(null);
        if (aVar == null || aVar.f11778b == null) {
            return;
        }
        aVar.f11778b.cancel(false);
    }

    private void c() {
        if (this.f11774d.get() && this.f11775e.get() == null) {
            long incrementAndGet = this.f11776f.incrementAndGet();
            final a aVar = new a(incrementAndGet);
            ScheduledFuture schedule = this.f11772b.schedule(new Runnable() { // from class: com.garena.android.vodka.engine.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.g(aVar);
                }
            }, this.f11773c, TimeUnit.MILLISECONDS);
            aVar.f11778b = schedule;
            if (!k.b.a(this.f11775e, null, aVar)) {
                schedule.cancel(false);
            } else {
                if (this.f11776f.get() == incrementAndGet || !k.b.a(this.f11775e, aVar, null)) {
                    return;
                }
                schedule.cancel(false);
            }
        }
    }

    private void d() {
        b();
        this.f11776f.incrementAndGet();
        if (this.f11774d.compareAndSet(false, true)) {
            this.f11771a.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(a aVar) {
        if (this.f11776f.get() == aVar.f11777a && k.b.a(this.f11775e, aVar, null) && this.f11774d.getAndSet(false)) {
            this.f11771a.a(false);
        }
    }

    boolean e() {
        return this.f11774d.get();
    }

    void f() {
        b();
        this.f11776f.incrementAndGet();
        this.f11774d.set(false);
    }

    void h(long j5) {
        this.f11773c = j5;
    }

    void i(boolean z5) {
        if (z5) {
            d();
        } else {
            c();
        }
    }
}
