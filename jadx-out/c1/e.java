package c1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f12265a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private c1.f f12266b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Runnable f12267c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f12268d;

    e(c1.f fVar, java.lang.Runnable runnable) {
        this.f12266b = fVar;
        this.f12267c = runnable;
    }

    private void b() {
        if (this.f12268d) {
            throw new java.lang.IllegalStateException("Object already closed");
        }
    }

    void a() {
        synchronized (this.f12265a) {
            b();
            this.f12267c.run();
            close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f12265a) {
            try {
                if (this.f12268d) {
                    return;
                }
                this.f12268d = true;
                this.f12266b.h(this);
                this.f12266b = null;
                this.f12267c = null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
