package G3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f1098b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private static volatile G3.a f1099c;

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.concurrent.ConcurrentHashMap f1100a = new j$.util.concurrent.ConcurrentHashMap();

    private a() {
    }

    public static G3.a b() {
        if (f1099c == null) {
            synchronized (f1098b) {
                try {
                    if (f1099c == null) {
                        f1099c = new G3.a();
                    }
                } finally {
                }
            }
        }
        G3.a aVar = f1099c;
        z3.AbstractC3519k.l(aVar);
        return aVar;
    }

    private final boolean e(android.content.Context context, java.lang.String str, android.content.Intent intent, android.content.ServiceConnection serviceConnection, int i9, boolean z9, java.util.concurrent.Executor executor) {
        android.content.ComponentName component = intent.getComponent();
        if (component != null) {
            java.lang.String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((I3.e.a(context).c(packageName, 0).flags & 2097152) != 0) {
                    android.util.Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            }
        }
        if (!f(serviceConnection)) {
            return h(context, intent, serviceConnection, i9, executor);
        }
        android.content.ServiceConnection serviceConnection2 = (android.content.ServiceConnection) this.f1100a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            android.util.Log.w("ConnectionTracker", java.lang.String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean h9 = h(context, intent, serviceConnection, i9, executor);
            if (h9) {
                return h9;
            }
            return false;
        } finally {
            this.f1100a.remove(serviceConnection, serviceConnection);
        }
    }

    private static boolean f(android.content.ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof z3.I);
    }

    private static void g(android.content.Context context, android.content.ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (java.lang.IllegalArgumentException | java.lang.IllegalStateException | java.util.NoSuchElementException unused) {
        }
    }

    private static final boolean h(android.content.Context context, android.content.Intent intent, android.content.ServiceConnection serviceConnection, int i9, java.util.concurrent.Executor executor) {
        boolean bindService;
        if (executor == null) {
            executor = null;
        }
        if (!com.google.android.gms.common.util.o.i() || executor == null) {
            return context.bindService(intent, serviceConnection, i9);
        }
        bindService = context.bindService(intent, i9, executor, serviceConnection);
        return bindService;
    }

    public boolean a(android.content.Context context, android.content.Intent intent, android.content.ServiceConnection serviceConnection, int i9) {
        return e(context, context.getClass().getName(), intent, serviceConnection, i9, true, null);
    }

    public void c(android.content.Context context, android.content.ServiceConnection serviceConnection) {
        if (f(serviceConnection)) {
            j$.util.concurrent.ConcurrentHashMap concurrentHashMap = this.f1100a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    g(context, (android.content.ServiceConnection) concurrentHashMap.get(serviceConnection));
                    return;
                } finally {
                    this.f1100a.remove(serviceConnection);
                }
            }
        }
        g(context, serviceConnection);
    }

    public final boolean d(android.content.Context context, java.lang.String str, android.content.Intent intent, android.content.ServiceConnection serviceConnection, int i9, java.util.concurrent.Executor executor) {
        return e(context, str, intent, serviceConnection, 4225, true, executor);
    }
}
