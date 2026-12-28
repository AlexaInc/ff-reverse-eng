package androidx.work.impl.foreground;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SystemForegroundService extends androidx.lifecycle.AbstractServiceC0863v implements androidx.work.impl.foreground.a.b {

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.String f11781e = P0.AbstractC0581u.i("SystemFgService");

    /* renamed from: f, reason: collision with root package name */
    private static androidx.work.impl.foreground.SystemForegroundService f11782f = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f11783b;

    /* renamed from: c, reason: collision with root package name */
    androidx.work.impl.foreground.a f11784c;

    /* renamed from: d, reason: collision with root package name */
    android.app.NotificationManager f11785d;

    static class a {
        static void a(android.app.Service service, int i9, android.app.Notification notification, int i10) {
            service.startForeground(i9, notification, i10);
        }
    }

    static class b {
        static void a(android.app.Service service, int i9, android.app.Notification notification, int i10) {
            try {
                service.startForeground(i9, notification, i10);
            } catch (android.app.ForegroundServiceStartNotAllowedException e9) {
                P0.AbstractC0581u.e().l(androidx.work.impl.foreground.SystemForegroundService.f11781e, "Unable to start foreground service", e9);
            } catch (java.lang.SecurityException e10) {
                P0.AbstractC0581u.e().l(androidx.work.impl.foreground.SystemForegroundService.f11781e, "Unable to start foreground service", e10);
            }
        }
    }

    private void g() {
        this.f11785d = (android.app.NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f11784c = aVar;
        aVar.o(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i9, int i10, android.app.Notification notification) {
        int i11 = android.os.Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            androidx.work.impl.foreground.SystemForegroundService.b.a(this, i9, notification, i10);
        } else if (i11 >= 29) {
            androidx.work.impl.foreground.SystemForegroundService.a.a(this, i9, notification, i10);
        } else {
            startForeground(i9, notification);
        }
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i9, android.app.Notification notification) {
        this.f11785d.notify(i9, notification);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void e(int i9) {
        this.f11785d.cancel(i9);
    }

    @Override // androidx.lifecycle.AbstractServiceC0863v, android.app.Service
    public void onCreate() {
        super.onCreate();
        f11782f = this;
        g();
    }

    @Override // androidx.lifecycle.AbstractServiceC0863v, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f11784c.l();
    }

    @Override // androidx.lifecycle.AbstractServiceC0863v, android.app.Service
    public int onStartCommand(android.content.Intent intent, int i9, int i10) {
        super.onStartCommand(intent, i9, i10);
        if (this.f11783b) {
            P0.AbstractC0581u.e().f(f11781e, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f11784c.l();
            g();
            this.f11783b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f11784c.m(intent);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f11784c.n(i9, 2048);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.f11783b = true;
        P0.AbstractC0581u.e().a(f11781e, "Shutting down.");
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f11782f = null;
        stopSelf();
    }

    public void onTimeout(int i9, int i10) {
        this.f11784c.n(i9, i10);
    }
}
