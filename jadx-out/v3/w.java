package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w {

    /* renamed from: e, reason: collision with root package name */
    private static v3.w f31136e;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f31137a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f31138b;

    /* renamed from: c, reason: collision with root package name */
    private v3.q f31139c = new v3.q(this, null);

    /* renamed from: d, reason: collision with root package name */
    private int f31140d = 1;

    w(android.content.Context context, java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        this.f31138b = scheduledExecutorService;
        this.f31137a = context.getApplicationContext();
    }

    public static synchronized v3.w b(android.content.Context context) {
        v3.w wVar;
        synchronized (v3.w.class) {
            try {
                if (f31136e == null) {
                    e4.e.a();
                    f31136e = new v3.w(context, java.util.concurrent.Executors.unconfigurableScheduledExecutorService(java.util.concurrent.Executors.newScheduledThreadPool(1, new H3.a("MessengerIpcClient"))));
                }
                wVar = f31136e;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return wVar;
    }

    private final synchronized int f() {
        int i9;
        i9 = this.f31140d;
        this.f31140d = i9 + 1;
        return i9;
    }

    private final synchronized com.google.android.gms.tasks.Task g(v3.t tVar) {
        try {
            if (android.util.Log.isLoggable("MessengerIpcClient", 3)) {
                android.util.Log.d("MessengerIpcClient", "Queueing ".concat(tVar.toString()));
            }
            if (!this.f31139c.g(tVar)) {
                v3.q qVar = new v3.q(this, null);
                this.f31139c = qVar;
                qVar.g(tVar);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return tVar.f31133b.a();
    }

    public final com.google.android.gms.tasks.Task c(int i9, android.os.Bundle bundle) {
        return g(new v3.s(f(), i9, bundle));
    }

    public final com.google.android.gms.tasks.Task d(int i9, android.os.Bundle bundle) {
        return g(new v3.v(f(), i9, bundle));
    }
}
