package c1;

import java.io.Closeable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e implements Closeable, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9273a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private f f9274b;

    /* renamed from: c, reason: collision with root package name */
    private Runnable f9275c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f9276d;

    e(f fVar, Runnable runnable) {
        this.f9274b = fVar;
        this.f9275c = runnable;
    }

    private void b() {
        if (this.f9276d) {
            throw new IllegalStateException("Object already closed");
        }
    }

    void a() {
        synchronized (this.f9273a) {
            b();
            this.f9275c.run();
            close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f9273a) {
            try {
                if (this.f9276d) {
                    return;
                }
                this.f9276d = true;
                this.f9274b.h(this);
                this.f9274b = null;
                this.f9275c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
