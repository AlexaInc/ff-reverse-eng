package androidx.work.impl.foreground;

import P0.AbstractC0299u;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.lifecycle.AbstractServiceC0525v;
import androidx.work.impl.foreground.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SystemForegroundService extends AbstractServiceC0525v implements a.b {

    /* renamed from: e, reason: collision with root package name */
    private static final String f8815e = AbstractC0299u.i("SystemFgService");

    /* renamed from: f, reason: collision with root package name */
    private static SystemForegroundService f8816f = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8817b;

    /* renamed from: c, reason: collision with root package name */
    androidx.work.impl.foreground.a f8818c;

    /* renamed from: d, reason: collision with root package name */
    NotificationManager f8819d;

    static class a {
        static void a(Service service, int i5, Notification notification, int i6) {
            service.startForeground(i5, notification, i6);
        }
    }

    static class b {
        static void a(Service service, int i5, Notification notification, int i6) {
            try {
                service.startForeground(i5, notification, i6);
            } catch (ForegroundServiceStartNotAllowedException e5) {
                AbstractC0299u.e().l(SystemForegroundService.f8815e, "Unable to start foreground service", e5);
            } catch (SecurityException e6) {
                AbstractC0299u.e().l(SystemForegroundService.f8815e, "Unable to start foreground service", e6);
            }
        }
    }

    private void g() {
        this.f8819d = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f8818c = aVar;
        aVar.o(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i5, int i6, Notification notification) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 31) {
            b.a(this, i5, notification, i6);
        } else if (i7 >= 29) {
            a.a(this, i5, notification, i6);
        } else {
            startForeground(i5, notification);
        }
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i5, Notification notification) {
        this.f8819d.notify(i5, notification);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void e(int i5) {
        this.f8819d.cancel(i5);
    }

    @Override // androidx.lifecycle.AbstractServiceC0525v, android.app.Service
    public void onCreate() {
        super.onCreate();
        f8816f = this;
        g();
    }

    @Override // androidx.lifecycle.AbstractServiceC0525v, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f8818c.l();
    }

    @Override // androidx.lifecycle.AbstractServiceC0525v, android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        super.onStartCommand(intent, i5, i6);
        if (this.f8817b) {
            AbstractC0299u.e().f(f8815e, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f8818c.l();
            g();
            this.f8817b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f8818c.m(intent);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i5) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f8818c.n(i5, 2048);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.f8817b = true;
        AbstractC0299u.e().a(f8815e, "Shutting down.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f8816f = null;
        stopSelf();
    }

    public void onTimeout(int i5, int i6) {
        this.f8818c.n(i5, i6);
    }
}
