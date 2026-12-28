package c1;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class c {

    /* renamed from: d, reason: collision with root package name */
    private static final c f9267d = new c();

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f9268a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f9269b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f9270c;

    private static class b implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private ThreadLocal f9271a;

        private b() {
            this.f9271a = new ThreadLocal();
        }

        private int a() {
            Integer num = (Integer) this.f9271a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f9271a.remove();
                return intValue;
            }
            this.f9271a.set(Integer.valueOf(intValue));
            return intValue;
        }

        private int b() {
            Integer num = (Integer) this.f9271a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            this.f9271a.set(Integer.valueOf(intValue));
            return intValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    c.a().execute(runnable);
                }
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    private c() {
        this.f9268a = !c() ? Executors.newCachedThreadPool() : c1.b.b();
        this.f9269b = Executors.newSingleThreadScheduledExecutor();
        this.f9270c = new b();
    }

    public static ExecutorService a() {
        return f9267d.f9268a;
    }

    static Executor b() {
        return f9267d.f9270c;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }

    static ScheduledExecutorService d() {
        return f9267d.f9269b;
    }
}
