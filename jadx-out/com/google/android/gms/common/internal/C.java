package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class C extends com.google.android.gms.common.internal.AbstractC1178d {

    /* renamed from: g, reason: collision with root package name */
    private final java.util.HashMap f15887g = new java.util.HashMap();

    /* renamed from: h, reason: collision with root package name */
    private final android.content.Context f15888h;

    /* renamed from: i, reason: collision with root package name */
    private volatile android.os.Handler f15889i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.common.internal.B f15890j;

    /* renamed from: k, reason: collision with root package name */
    private final G3.a f15891k;

    /* renamed from: l, reason: collision with root package name */
    private final long f15892l;

    /* renamed from: m, reason: collision with root package name */
    private final long f15893m;

    /* renamed from: n, reason: collision with root package name */
    private volatile java.util.concurrent.Executor f15894n;

    C(android.content.Context context, android.os.Looper looper, java.util.concurrent.Executor executor) {
        com.google.android.gms.common.internal.B b9 = new com.google.android.gms.common.internal.B(this, null);
        this.f15890j = b9;
        this.f15888h = context.getApplicationContext();
        this.f15889i = new f4.p(looper, b9);
        this.f15891k = G3.a.b();
        this.f15892l = 5000L;
        this.f15893m = 300000L;
        this.f15894n = executor;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1178d
    protected final com.google.android.gms.common.ConnectionResult c(z3.H h9, android.content.ServiceConnection serviceConnection, java.lang.String str, java.util.concurrent.Executor executor) {
        com.google.android.gms.common.ConnectionResult connectionResult;
        z3.AbstractC3519k.m(serviceConnection, "ServiceConnection must not be null");
        java.util.HashMap hashMap = this.f15887g;
        synchronized (hashMap) {
            try {
                com.google.android.gms.common.internal.A a9 = (com.google.android.gms.common.internal.A) hashMap.get(h9);
                if (executor == null) {
                    executor = this.f15894n;
                }
                if (a9 == null) {
                    a9 = new com.google.android.gms.common.internal.A(this, h9);
                    a9.b(serviceConnection, serviceConnection, str);
                    connectionResult = a9.j(str, executor);
                    hashMap.put(h9, a9);
                } else {
                    this.f15889i.removeMessages(0, h9);
                    if (a9.f(serviceConnection)) {
                        java.lang.String obj = h9.toString();
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(obj.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(obj);
                        throw new java.lang.IllegalStateException(sb.toString());
                    }
                    a9.b(serviceConnection, serviceConnection, str);
                    int e9 = a9.e();
                    if (e9 == 1) {
                        serviceConnection.onServiceConnected(a9.i(), a9.h());
                    } else if (e9 == 2) {
                        connectionResult = a9.j(str, executor);
                    }
                    connectionResult = null;
                }
                if (a9.d()) {
                    return com.google.android.gms.common.ConnectionResult.f15721f;
                }
                if (connectionResult == null) {
                    connectionResult = new com.google.android.gms.common.ConnectionResult(-1);
                }
                return connectionResult;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC1178d
    protected final void e(z3.H h9, android.content.ServiceConnection serviceConnection, java.lang.String str) {
        z3.AbstractC3519k.m(serviceConnection, "ServiceConnection must not be null");
        java.util.HashMap hashMap = this.f15887g;
        synchronized (hashMap) {
            try {
                com.google.android.gms.common.internal.A a9 = (com.google.android.gms.common.internal.A) hashMap.get(h9);
                if (a9 == null) {
                    java.lang.String obj = h9.toString();
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(obj.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(obj);
                    throw new java.lang.IllegalStateException(sb.toString());
                }
                if (!a9.f(serviceConnection)) {
                    java.lang.String obj2 = h9.toString();
                    java.lang.StringBuilder sb2 = new java.lang.StringBuilder(obj2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(obj2);
                    throw new java.lang.IllegalStateException(sb2.toString());
                }
                a9.c(serviceConnection, str);
                if (a9.g()) {
                    this.f15889i.sendMessageDelayed(this.f15889i.obtainMessage(0, h9), this.f15892l);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ java.util.HashMap f() {
        return this.f15887g;
    }

    final /* synthetic */ android.content.Context g() {
        return this.f15888h;
    }

    final /* synthetic */ android.os.Handler h() {
        return this.f15889i;
    }

    final /* synthetic */ G3.a i() {
        return this.f15891k;
    }

    final /* synthetic */ long j() {
        return this.f15893m;
    }
}
