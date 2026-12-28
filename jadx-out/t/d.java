package t;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d extends t.e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f30768a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ExecutorService f30769b = java.util.concurrent.Executors.newFixedThreadPool(4, new t.d.a());

    /* renamed from: c, reason: collision with root package name */
    private volatile android.os.Handler f30770c;

    class a implements java.util.concurrent.ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicInteger f30771a = new java.util.concurrent.atomic.AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable runnable) {
            java.lang.Thread thread = new java.lang.Thread(runnable);
            thread.setName("arch_disk_io_" + this.f30771a.getAndIncrement());
            return thread;
        }
    }

    private static class b {
        public static android.os.Handler a(android.os.Looper looper) {
            return android.os.Handler.createAsync(looper);
        }
    }

    private static android.os.Handler d(android.os.Looper looper) {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return t.d.b.a(looper);
        }
        try {
            return (android.os.Handler) android.os.Handler.class.getDeclaredConstructor(android.os.Looper.class, android.os.Handler.Callback.class, java.lang.Boolean.TYPE).newInstance(looper, null, java.lang.Boolean.TRUE);
        } catch (java.lang.IllegalAccessException | java.lang.InstantiationException | java.lang.NoSuchMethodException unused) {
            return new android.os.Handler(looper);
        } catch (java.lang.reflect.InvocationTargetException unused2) {
            return new android.os.Handler(looper);
        }
    }

    @Override // t.e
    public void a(java.lang.Runnable runnable) {
        this.f30769b.execute(runnable);
    }

    @Override // t.e
    public boolean b() {
        return android.os.Looper.getMainLooper().getThread() == java.lang.Thread.currentThread();
    }

    @Override // t.e
    public void c(java.lang.Runnable runnable) {
        if (this.f30770c == null) {
            synchronized (this.f30768a) {
                try {
                    if (this.f30770c == null) {
                        this.f30770c = d(android.os.Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f30770c.post(runnable);
    }
}
