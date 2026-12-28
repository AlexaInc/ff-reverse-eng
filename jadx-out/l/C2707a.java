package l;

/* renamed from: l.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C2707a {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f27458a;

    /* renamed from: b, reason: collision with root package name */
    private final l.C2707a.ServiceConnectionC0347a f27459b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f27460c;

    /* renamed from: d, reason: collision with root package name */
    private final m.InterfaceC2926a f27461d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicLong f27462e = new java.util.concurrent.atomic.AtomicLong(0);

    /* renamed from: l.a$a, reason: collision with other inner class name */
    class ServiceConnectionC0347a implements android.content.ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.concurrent.BlockingQueue f27463a = new java.util.concurrent.LinkedBlockingQueue();

        ServiceConnectionC0347a() {
        }

        android.os.IBinder a() {
            android.os.IBinder iBinder = (android.os.IBinder) this.f27463a.poll(10L, java.util.concurrent.TimeUnit.SECONDS);
            if (iBinder != null) {
                return iBinder;
            }
            throw new java.util.concurrent.TimeoutException("Timed out waiting for the service connection");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            this.f27463a.add(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName componentName) {
            l.C2707a.this.b();
        }
    }

    public C2707a(android.content.Context context) {
        this.f27458a = context;
        android.content.ComponentName f9 = f(context);
        this.f27459b = g(f9);
        this.f27461d = d();
        this.f27460c = f9.getPackageName();
    }

    private static android.content.ComponentName f(android.content.Context context) {
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        android.content.pm.ServiceInfo e9 = k.e.e(k.e.a(packageManager), packageManager);
        if (e9 != null) {
            return new android.content.ComponentName(e9.packageName, e9.name);
        }
        throw new k.d("No compatible AndroidX Advertising ID Provider available.");
    }

    public long a() {
        return this.f27462e.incrementAndGet();
    }

    void b() {
        if (this.f27462e.getAndSet(Long.MIN_VALUE) >= 0) {
            this.f27458a.unbindService(this.f27459b);
        }
    }

    public m.InterfaceC2926a c() {
        return this.f27461d;
    }

    m.InterfaceC2926a d() {
        return m.InterfaceC2926a.AbstractBinderC0350a.f(this.f27459b.a());
    }

    public java.lang.String e() {
        return this.f27460c;
    }

    l.C2707a.ServiceConnectionC0347a g(android.content.ComponentName componentName) {
        android.content.Intent intent = new android.content.Intent("androidx.ads.identifier.provider.GET_AD_ID");
        intent.setComponent(componentName);
        l.C2707a.ServiceConnectionC0347a serviceConnectionC0347a = new l.C2707a.ServiceConnectionC0347a();
        if (this.f27458a.bindService(intent, serviceConnectionC0347a, 1)) {
            return serviceConnectionC0347a;
        }
        throw new java.io.IOException("Connection failure");
    }

    public boolean h() {
        return this.f27462e.get() >= 0;
    }

    public boolean i(long j9) {
        if (!this.f27462e.compareAndSet(j9, Long.MIN_VALUE)) {
            return !h();
        }
        this.f27458a.unbindService(this.f27459b);
        return true;
    }
}
