package l;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import k.d;
import k.e;
import m.InterfaceC2164a;

/* renamed from: l.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1974a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f20643a;

    /* renamed from: b, reason: collision with root package name */
    private final ServiceConnectionC0231a f20644b;

    /* renamed from: c, reason: collision with root package name */
    private final String f20645c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC2164a f20646d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicLong f20647e = new AtomicLong(0);

    /* renamed from: l.a$a, reason: collision with other inner class name */
    class ServiceConnectionC0231a implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final BlockingQueue f20648a = new LinkedBlockingQueue();

        ServiceConnectionC0231a() {
        }

        IBinder a() {
            IBinder iBinder = (IBinder) this.f20648a.poll(10L, TimeUnit.SECONDS);
            if (iBinder != null) {
                return iBinder;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.f20648a.add(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C1974a.this.b();
        }
    }

    public C1974a(Context context) {
        this.f20643a = context;
        ComponentName f5 = f(context);
        this.f20644b = g(f5);
        this.f20646d = d();
        this.f20645c = f5.getPackageName();
    }

    private static ComponentName f(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ServiceInfo e5 = e.e(e.a(packageManager), packageManager);
        if (e5 != null) {
            return new ComponentName(e5.packageName, e5.name);
        }
        throw new d("No compatible AndroidX Advertising ID Provider available.");
    }

    public long a() {
        return this.f20647e.incrementAndGet();
    }

    void b() {
        if (this.f20647e.getAndSet(Long.MIN_VALUE) >= 0) {
            this.f20643a.unbindService(this.f20644b);
        }
    }

    public InterfaceC2164a c() {
        return this.f20646d;
    }

    InterfaceC2164a d() {
        return InterfaceC2164a.AbstractBinderC0232a.f(this.f20644b.a());
    }

    public String e() {
        return this.f20645c;
    }

    ServiceConnectionC0231a g(ComponentName componentName) {
        Intent intent = new Intent("androidx.ads.identifier.provider.GET_AD_ID");
        intent.setComponent(componentName);
        ServiceConnectionC0231a serviceConnectionC0231a = new ServiceConnectionC0231a();
        if (this.f20643a.bindService(intent, serviceConnectionC0231a, 1)) {
            return serviceConnectionC0231a;
        }
        throw new IOException("Connection failure");
    }

    public boolean h() {
        return this.f20647e.get() >= 0;
    }

    public boolean i(long j5) {
        if (!this.f20647e.compareAndSet(j5, Long.MIN_VALUE)) {
            return !h();
        }
        this.f20643a.unbindService(this.f20644b);
        return true;
    }
}
