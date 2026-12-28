package P2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f1946a = new AtomicInteger(1);

    /* renamed from: b, reason: collision with root package name */
    private static final Handler f1947b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private static final ScheduledThreadPoolExecutor f1948c = c();

    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "VodkaNetwork-" + f1946a.getAndIncrement());
        thread.setDaemon(true);
        return thread;
    }

    public static /* synthetic */ void b(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            O8.a.c(th, "Uncaught throwable on network thread", new Object[0]);
            throw th;
        }
    }

    private static ScheduledThreadPoolExecutor c() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(3, d());
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        return scheduledThreadPoolExecutor;
    }

    private static ThreadFactory d() {
        return new ThreadFactory() { // from class: P2.n
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return o.a(runnable);
            }
        };
    }

    private static Runnable e(final Runnable runnable) {
        return new Runnable() { // from class: P2.m
            @Override // java.lang.Runnable
            public final void run() {
                o.b(runnable);
            }
        };
    }

    public static void f(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f1947b.post(runnable);
        }
    }

    public static void g(Runnable runnable) {
        f1948c.execute(e(runnable));
    }

    public static ScheduledFuture h(Runnable runnable, long j5, TimeUnit timeUnit) {
        return f1948c.schedule(e(runnable), j5, timeUnit);
    }

    public static ScheduledFuture i(Runnable runnable, long j5, long j6, TimeUnit timeUnit) {
        return f1948c.scheduleWithFixedDelay(e(runnable), j5, j6, timeUnit);
    }
}
