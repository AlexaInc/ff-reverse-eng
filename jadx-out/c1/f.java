package c1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f12269a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f12270b = new java.util.ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f12271c = c1.c.d();

    /* renamed from: d, reason: collision with root package name */
    private java.util.concurrent.ScheduledFuture f12272d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f12273e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f12274f;

    private void b() {
        java.util.concurrent.ScheduledFuture scheduledFuture = this.f12272d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f12272d = null;
        }
    }

    private void e(java.util.List list) {
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((c1.e) it.next()).a();
        }
    }

    private void g() {
        if (this.f12274f) {
            throw new java.lang.IllegalStateException("Object already closed");
        }
    }

    public void a() {
        synchronized (this.f12269a) {
            try {
                g();
                if (this.f12273e) {
                    return;
                }
                b();
                this.f12273e = true;
                e(new java.util.ArrayList(this.f12270b));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public c1.d c() {
        c1.d dVar;
        synchronized (this.f12269a) {
            g();
            dVar = new c1.d(this);
        }
        return dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f12269a) {
            try {
                if (this.f12274f) {
                    return;
                }
                b();
                java.util.Iterator it = this.f12270b.iterator();
                while (it.hasNext()) {
                    ((c1.e) it.next()).close();
                }
                this.f12270b.clear();
                this.f12274f = true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean d() {
        boolean z9;
        synchronized (this.f12269a) {
            g();
            z9 = this.f12273e;
        }
        return z9;
    }

    c1.e f(java.lang.Runnable runnable) {
        c1.e eVar;
        synchronized (this.f12269a) {
            try {
                g();
                eVar = new c1.e(this, runnable);
                if (this.f12273e) {
                    eVar.a();
                } else {
                    this.f12270b.add(eVar);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    void h(c1.e eVar) {
        synchronized (this.f12269a) {
            g();
            this.f12270b.remove(eVar);
        }
    }

    public java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "%s@%s[cancellationRequested=%s]", getClass().getName(), java.lang.Integer.toHexString(hashCode()), java.lang.Boolean.toString(d()));
    }
}
