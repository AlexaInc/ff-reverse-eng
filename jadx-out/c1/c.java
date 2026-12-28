package c1;

/* loaded from: /home/user/ff_apk/classes.dex */
final class c {

    /* renamed from: d, reason: collision with root package name */
    private static final c1.c f12259d = new c1.c();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ExecutorService f12260a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f12261b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Executor f12262c;

    private static class b implements java.util.concurrent.Executor {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.ThreadLocal f12263a;

        private b() {
            this.f12263a = new java.lang.ThreadLocal();
        }

        private int a() {
            java.lang.Integer num = (java.lang.Integer) this.f12263a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f12263a.remove();
                return intValue;
            }
            this.f12263a.set(java.lang.Integer.valueOf(intValue));
            return intValue;
        }

        private int b() {
            java.lang.Integer num = (java.lang.Integer) this.f12263a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            this.f12263a.set(java.lang.Integer.valueOf(intValue));
            return intValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    c1.c.a().execute(runnable);
                }
                a();
            } catch (java.lang.Throwable th) {
                a();
                throw th;
            }
        }
    }

    private c() {
        this.f12260a = !c() ? java.util.concurrent.Executors.newCachedThreadPool() : c1.b.b();
        this.f12261b = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        this.f12262c = new c1.c.b();
    }

    public static java.util.concurrent.ExecutorService a() {
        return f12259d.f12260a;
    }

    static java.util.concurrent.Executor b() {
        return f12259d.f12262c;
    }

    private static boolean c() {
        java.lang.String property = java.lang.System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(java.util.Locale.US).contains("android");
    }

    static java.util.concurrent.ScheduledExecutorService d() {
        return f12259d.f12261b;
    }
}
