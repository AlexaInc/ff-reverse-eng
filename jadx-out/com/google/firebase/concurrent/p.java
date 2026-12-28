package com.google.firebase.concurrent;

/* loaded from: /home/user/ff_apk/classes3.dex */
class p extends androidx.concurrent.futures.a implements java.util.concurrent.ScheduledFuture {

    /* renamed from: h, reason: collision with root package name */
    private final java.util.concurrent.ScheduledFuture f21937h;

    class a implements com.google.firebase.concurrent.p.b {
        a() {
        }

        @Override // com.google.firebase.concurrent.p.b
        public void a(java.lang.Throwable th) {
            com.google.firebase.concurrent.p.this.u(th);
        }

        @Override // com.google.firebase.concurrent.p.b
        public void set(java.lang.Object obj) {
            com.google.firebase.concurrent.p.this.t(obj);
        }
    }

    interface b {
        void a(java.lang.Throwable th);

        void set(java.lang.Object obj);
    }

    interface c {
        java.util.concurrent.ScheduledFuture a(com.google.firebase.concurrent.p.b bVar);
    }

    p(com.google.firebase.concurrent.p.c cVar) {
        this.f21937h = cVar.a(new com.google.firebase.concurrent.p.a());
    }

    @Override // androidx.concurrent.futures.a
    protected void d() {
        this.f21937h.cancel(w());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(java.util.concurrent.TimeUnit timeUnit) {
        return this.f21937h.getDelay(timeUnit);
    }

    @Override // java.lang.Comparable
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public int compareTo(java.util.concurrent.Delayed delayed) {
        return this.f21937h.compareTo(delayed);
    }
}
