package c1;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f implements Closeable, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9277a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final List f9278b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f9279c = c.d();

    /* renamed from: d, reason: collision with root package name */
    private ScheduledFuture f9280d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9281e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f9282f;

    private void b() {
        ScheduledFuture scheduledFuture = this.f9280d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f9280d = null;
        }
    }

    private void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a();
        }
    }

    private void g() {
        if (this.f9282f) {
            throw new IllegalStateException("Object already closed");
        }
    }

    public void a() {
        synchronized (this.f9277a) {
            try {
                g();
                if (this.f9281e) {
                    return;
                }
                b();
                this.f9281e = true;
                e(new ArrayList(this.f9278b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public d c() {
        d dVar;
        synchronized (this.f9277a) {
            g();
            dVar = new d(this);
        }
        return dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f9277a) {
            try {
                if (this.f9282f) {
                    return;
                }
                b();
                Iterator it = this.f9278b.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).close();
                }
                this.f9278b.clear();
                this.f9282f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d() {
        boolean z5;
        synchronized (this.f9277a) {
            g();
            z5 = this.f9281e;
        }
        return z5;
    }

    e f(Runnable runnable) {
        e eVar;
        synchronized (this.f9277a) {
            try {
                g();
                eVar = new e(this, runnable);
                if (this.f9281e) {
                    eVar.a();
                } else {
                    this.f9278b.add(eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    void h(e eVar) {
        synchronized (this.f9277a) {
            g();
            this.f9278b.remove(eVar);
        }
    }

    public String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", getClass().getName(), Integer.toHexString(hashCode()), Boolean.toString(d()));
    }
}
