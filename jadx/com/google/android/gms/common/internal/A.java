package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import z3.H;
import z3.I;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A implements ServiceConnection, I {

    /* renamed from: a, reason: collision with root package name */
    private final Map f12795a;

    /* renamed from: b, reason: collision with root package name */
    private int f12796b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f12797c;

    /* renamed from: d, reason: collision with root package name */
    private IBinder f12798d;

    /* renamed from: e, reason: collision with root package name */
    private final H f12799e;

    /* renamed from: f, reason: collision with root package name */
    private ComponentName f12800f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ C f12801g;

    public A(C c5, H h5) {
        Objects.requireNonNull(c5);
        this.f12801g = c5;
        this.f12799e = h5;
        this.f12795a = new HashMap();
        this.f12796b = 2;
    }

    public final void a(String str) {
        H h5 = this.f12799e;
        C c5 = this.f12801g;
        c5.h().removeMessages(1, h5);
        c5.i().c(c5.g(), this);
        this.f12797c = false;
        this.f12796b = 2;
    }

    public final void b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f12795a.put(serviceConnection, serviceConnection2);
    }

    public final void c(ServiceConnection serviceConnection, String str) {
        this.f12795a.remove(serviceConnection);
    }

    public final boolean d() {
        return this.f12797c;
    }

    public final int e() {
        return this.f12796b;
    }

    public final boolean f(ServiceConnection serviceConnection) {
        return this.f12795a.containsKey(serviceConnection);
    }

    public final boolean g() {
        return this.f12795a.isEmpty();
    }

    public final IBinder h() {
        return this.f12798d;
    }

    public final ComponentName i() {
        return this.f12800f;
    }

    final /* synthetic */ ConnectionResult j(String str, Executor executor) {
        C c5;
        G3.a i5;
        Context g5;
        H h5;
        try {
            Intent a5 = p.a(this.f12801g.g(), this.f12799e);
            this.f12796b = 3;
            StrictMode.VmPolicy a6 = com.google.android.gms.common.util.x.a();
            try {
                c5 = this.f12801g;
                i5 = c5.i();
                g5 = c5.g();
                h5 = this.f12799e;
            } catch (Throwable th) {
                th = th;
            }
            try {
                boolean d5 = i5.d(g5, str, a5, this, 4225, executor);
                this.f12797c = d5;
                if (d5) {
                    c5.h().sendMessageDelayed(c5.h().obtainMessage(1, h5), c5.j());
                    ConnectionResult connectionResult = ConnectionResult.f12638f;
                    StrictMode.setVmPolicy(a6);
                    return connectionResult;
                }
                this.f12796b = 2;
                try {
                    c5.i().c(c5.g(), this);
                } catch (IllegalArgumentException unused) {
                }
                ConnectionResult connectionResult2 = new ConnectionResult(16);
                StrictMode.setVmPolicy(a6);
                return connectionResult2;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                StrictMode.setVmPolicy(a6);
                throw th3;
            }
        } catch (z3.E e5) {
            return e5.f24130a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C c5 = this.f12801g;
        synchronized (c5.f()) {
            try {
                c5.h().removeMessages(1, this.f12799e);
                this.f12798d = iBinder;
                this.f12800f = componentName;
                Iterator it = this.f12795a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f12796b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C c5 = this.f12801g;
        synchronized (c5.f()) {
            try {
                c5.h().removeMessages(1, this.f12799e);
                this.f12798d = null;
                this.f12800f = componentName;
                Iterator it = this.f12795a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f12796b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
