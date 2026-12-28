package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class A implements android.content.ServiceConnection, z3.I {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f15878a;

    /* renamed from: b, reason: collision with root package name */
    private int f15879b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15880c;

    /* renamed from: d, reason: collision with root package name */
    private android.os.IBinder f15881d;

    /* renamed from: e, reason: collision with root package name */
    private final z3.H f15882e;

    /* renamed from: f, reason: collision with root package name */
    private android.content.ComponentName f15883f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.C f15884g;

    public A(com.google.android.gms.common.internal.C c9, z3.H h9) {
        j$.util.Objects.requireNonNull(c9);
        this.f15884g = c9;
        this.f15882e = h9;
        this.f15878a = new java.util.HashMap();
        this.f15879b = 2;
    }

    public final void a(java.lang.String str) {
        z3.H h9 = this.f15882e;
        com.google.android.gms.common.internal.C c9 = this.f15884g;
        c9.h().removeMessages(1, h9);
        c9.i().c(c9.g(), this);
        this.f15880c = false;
        this.f15879b = 2;
    }

    public final void b(android.content.ServiceConnection serviceConnection, android.content.ServiceConnection serviceConnection2, java.lang.String str) {
        this.f15878a.put(serviceConnection, serviceConnection2);
    }

    public final void c(android.content.ServiceConnection serviceConnection, java.lang.String str) {
        this.f15878a.remove(serviceConnection);
    }

    public final boolean d() {
        return this.f15880c;
    }

    public final int e() {
        return this.f15879b;
    }

    public final boolean f(android.content.ServiceConnection serviceConnection) {
        return this.f15878a.containsKey(serviceConnection);
    }

    public final boolean g() {
        return this.f15878a.isEmpty();
    }

    public final android.os.IBinder h() {
        return this.f15881d;
    }

    public final android.content.ComponentName i() {
        return this.f15883f;
    }

    final /* synthetic */ com.google.android.gms.common.ConnectionResult j(java.lang.String str, java.util.concurrent.Executor executor) {
        com.google.android.gms.common.internal.C c9;
        G3.a i9;
        android.content.Context g9;
        z3.H h9;
        try {
            android.content.Intent a9 = com.google.android.gms.common.internal.p.a(this.f15884g.g(), this.f15882e);
            this.f15879b = 3;
            android.os.StrictMode.VmPolicy a10 = com.google.android.gms.common.util.x.a();
            try {
                c9 = this.f15884g;
                i9 = c9.i();
                g9 = c9.g();
                h9 = this.f15882e;
            } catch (java.lang.Throwable th) {
                th = th;
            }
            try {
                boolean d9 = i9.d(g9, str, a9, this, 4225, executor);
                this.f15880c = d9;
                if (d9) {
                    c9.h().sendMessageDelayed(c9.h().obtainMessage(1, h9), c9.j());
                    com.google.android.gms.common.ConnectionResult connectionResult = com.google.android.gms.common.ConnectionResult.f15721f;
                    android.os.StrictMode.setVmPolicy(a10);
                    return connectionResult;
                }
                this.f15879b = 2;
                try {
                    c9.i().c(c9.g(), this);
                } catch (java.lang.IllegalArgumentException unused) {
                }
                com.google.android.gms.common.ConnectionResult connectionResult2 = new com.google.android.gms.common.ConnectionResult(16);
                android.os.StrictMode.setVmPolicy(a10);
                return connectionResult2;
            } catch (java.lang.Throwable th2) {
                th = th2;
                java.lang.Throwable th3 = th;
                android.os.StrictMode.setVmPolicy(a10);
                throw th3;
            }
        } catch (z3.E e9) {
            return e9.f33048a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(android.content.ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        com.google.android.gms.common.internal.C c9 = this.f15884g;
        synchronized (c9.f()) {
            try {
                c9.h().removeMessages(1, this.f15882e);
                this.f15881d = iBinder;
                this.f15883f = componentName;
                java.util.Iterator it = this.f15878a.values().iterator();
                while (it.hasNext()) {
                    ((android.content.ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f15879b = 1;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        com.google.android.gms.common.internal.C c9 = this.f15884g;
        synchronized (c9.f()) {
            try {
                c9.h().removeMessages(1, this.f15882e);
                this.f15881d = null;
                this.f15883f = componentName;
                java.util.Iterator it = this.f15878a.values().iterator();
                while (it.hasNext()) {
                    ((android.content.ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f15879b = 2;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
