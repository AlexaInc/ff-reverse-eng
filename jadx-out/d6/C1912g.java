package d6;

/* renamed from: d6.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C1912g {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f23333b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private static d6.C1912g f23334c;

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f23335a;

    private C1912g(android.os.Looper looper) {
        this.f23335a = new j4.HandlerC2338a(looper);
    }

    public static d6.C1912g a() {
        d6.C1912g c1912g;
        synchronized (f23333b) {
            try {
                if (f23334c == null) {
                    android.os.HandlerThread handlerThread = new android.os.HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f23334c = new d6.C1912g(handlerThread.getLooper());
                }
                c1912g = f23334c;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c1912g;
    }

    public static java.util.concurrent.Executor d() {
        return d6.t.f23384a;
    }

    public com.google.android.gms.tasks.Task b(final java.util.concurrent.Callable callable) {
        final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        c(new java.lang.Runnable() { // from class: d6.s
            @Override // java.lang.Runnable
            public final void run() {
                java.util.concurrent.Callable callable2 = callable;
                com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                try {
                    taskCompletionSource2.c(callable2.call());
                } catch (Z5.a e9) {
                    taskCompletionSource2.b(e9);
                } catch (java.lang.Exception e10) {
                    taskCompletionSource2.b(new Z5.a("Internal error has occurred when executing ML Kit tasks", 13, e10));
                }
            }
        });
        return taskCompletionSource.a();
    }

    public void c(java.lang.Runnable runnable) {
        d().execute(runnable);
    }
}
