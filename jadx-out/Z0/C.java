package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class C implements a1.InterfaceExecutorC0748a {

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.Executor f5883b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Runnable f5884c;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.ArrayDeque f5882a = new java.util.ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    final java.lang.Object f5885d = new java.lang.Object();

    static class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final Z0.C f5886a;

        /* renamed from: b, reason: collision with root package name */
        final java.lang.Runnable f5887b;

        a(Z0.C c9, java.lang.Runnable runnable) {
            this.f5886a = c9;
            this.f5887b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5887b.run();
                synchronized (this.f5886a.f5885d) {
                    this.f5886a.a();
                }
            } catch (java.lang.Throwable th) {
                synchronized (this.f5886a.f5885d) {
                    this.f5886a.a();
                    throw th;
                }
            }
        }
    }

    public C(java.util.concurrent.Executor executor) {
        this.f5883b = executor;
    }

    void a() {
        java.lang.Runnable runnable = (java.lang.Runnable) this.f5882a.poll();
        this.f5884c = runnable;
        if (runnable != null) {
            this.f5883b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable runnable) {
        synchronized (this.f5885d) {
            try {
                this.f5882a.add(new Z0.C.a(this, runnable));
                if (this.f5884c == null) {
                    a();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // a1.InterfaceExecutorC0748a
    public boolean l() {
        boolean z9;
        synchronized (this.f5885d) {
            z9 = !this.f5882a.isEmpty();
        }
        return z9;
    }
}
