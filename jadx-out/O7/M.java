package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class M extends O7.AbstractC0521c0 implements java.lang.Runnable {
    private static volatile java.lang.Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: i, reason: collision with root package name */
    public static final O7.M f3099i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f3100j;

    static {
        java.lang.Long l9;
        O7.M m9 = new O7.M();
        f3099i = m9;
        O7.AbstractC0519b0.a0(m9, false, 1, null);
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
        try {
            l9 = java.lang.Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (java.lang.SecurityException unused) {
            l9 = 1000L;
        }
        f3100j = timeUnit.toNanos(l9.longValue());
    }

    private M() {
    }

    private final synchronized void V0() {
        if (Z0()) {
            debugStatus = 3;
            M0();
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized java.lang.Thread W0() {
        java.lang.Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new java.lang.Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(O7.M.class.getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean X0() {
        return debugStatus == 4;
    }

    private final boolean Z0() {
        int i9 = debugStatus;
        return i9 == 2 || i9 == 3;
    }

    private final synchronized boolean c1() {
        if (Z0()) {
            return false;
        }
        debugStatus = 1;
        kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void d1() {
        throw new java.util.concurrent.RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // O7.AbstractC0523d0
    protected java.lang.Thread k0() {
        java.lang.Thread thread = _thread;
        return thread == null ? W0() : thread;
    }

    @Override // O7.AbstractC0523d0
    protected void o0(long j9, O7.AbstractC0521c0.b bVar) {
        d1();
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean G02;
        O7.O0.f3103a.d(this);
        O7.AbstractC0520c.a();
        try {
            if (!c1()) {
                if (G02) {
                    return;
                } else {
                    return;
                }
            }
            long j9 = Long.MAX_VALUE;
            while (true) {
                java.lang.Thread.interrupted();
                long e02 = e0();
                if (e02 == Long.MAX_VALUE) {
                    O7.AbstractC0520c.a();
                    long nanoTime = java.lang.System.nanoTime();
                    if (j9 == Long.MAX_VALUE) {
                        j9 = f3100j + nanoTime;
                    }
                    long j10 = j9 - nanoTime;
                    if (j10 <= 0) {
                        _thread = null;
                        V0();
                        O7.AbstractC0520c.a();
                        if (G0()) {
                            return;
                        }
                        k0();
                        return;
                    }
                    e02 = kotlin.ranges.d.e(e02, j10);
                } else {
                    j9 = Long.MAX_VALUE;
                }
                if (e02 > 0) {
                    if (Z0()) {
                        _thread = null;
                        V0();
                        O7.AbstractC0520c.a();
                        if (G0()) {
                            return;
                        }
                        k0();
                        return;
                    }
                    O7.AbstractC0520c.a();
                    java.util.concurrent.locks.LockSupport.parkNanos(this, e02);
                }
            }
        } finally {
            _thread = null;
            V0();
            O7.AbstractC0520c.a();
            if (!G0()) {
                k0();
            }
        }
    }

    @Override // O7.AbstractC0521c0, O7.AbstractC0519b0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // O7.AbstractC0521c0
    public void v0(java.lang.Runnable runnable) {
        if (X0()) {
            d1();
        }
        super.v0(runnable);
    }
}
