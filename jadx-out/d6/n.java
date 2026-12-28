package d6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class n {

    /* renamed from: b, reason: collision with root package name */
    private boolean f23375b;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f23374a = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Queue f23376c = new java.util.ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f23377d = new java.util.concurrent.atomic.AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        synchronized (this.f23374a) {
            try {
                if (this.f23376c.isEmpty()) {
                    this.f23375b = false;
                } else {
                    d6.H h9 = (d6.H) this.f23376c.remove();
                    e(h9.f23324a, h9.f23325b);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private final void e(java.util.concurrent.Executor executor, final java.lang.Runnable runnable) {
        try {
            executor.execute(new java.lang.Runnable() { // from class: d6.F
                @Override // java.lang.Runnable
                public final void run() {
                    d6.J j9 = new d6.J(d6.n.this, null);
                    try {
                        runnable.run();
                        j9.close();
                    } catch (java.lang.Throwable th) {
                        try {
                            j9.close();
                        } catch (java.lang.Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (java.util.concurrent.RejectedExecutionException unused) {
            d();
        }
    }

    public void a(java.util.concurrent.Executor executor, java.lang.Runnable runnable) {
        synchronized (this.f23374a) {
            try {
                if (this.f23375b) {
                    this.f23376c.add(new d6.H(executor, runnable, null));
                } else {
                    this.f23375b = true;
                    e(executor, runnable);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
