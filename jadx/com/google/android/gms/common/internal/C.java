package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.concurrent.Executor;
import z3.AbstractC2546k;
import z3.H;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C extends AbstractC0818d {

    /* renamed from: g, reason: collision with root package name */
    private final HashMap f12804g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    private final Context f12805h;

    /* renamed from: i, reason: collision with root package name */
    private volatile Handler f12806i;

    /* renamed from: j, reason: collision with root package name */
    private final B f12807j;

    /* renamed from: k, reason: collision with root package name */
    private final G3.a f12808k;

    /* renamed from: l, reason: collision with root package name */
    private final long f12809l;

    /* renamed from: m, reason: collision with root package name */
    private final long f12810m;

    /* renamed from: n, reason: collision with root package name */
    private volatile Executor f12811n;

    C(Context context, Looper looper, Executor executor) {
        B b5 = new B(this, null);
        this.f12807j = b5;
        this.f12805h = context.getApplicationContext();
        this.f12806i = new f4.p(looper, b5);
        this.f12808k = G3.a.b();
        this.f12809l = 5000L;
        this.f12810m = 300000L;
        this.f12811n = executor;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0818d
    protected final ConnectionResult c(H h5, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResult;
        AbstractC2546k.m(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.f12804g;
        synchronized (hashMap) {
            try {
                A a5 = (A) hashMap.get(h5);
                if (executor == null) {
                    executor = this.f12811n;
                }
                if (a5 == null) {
                    a5 = new A(this, h5);
                    a5.b(serviceConnection, serviceConnection, str);
                    connectionResult = a5.j(str, executor);
                    hashMap.put(h5, a5);
                } else {
                    this.f12806i.removeMessages(0, h5);
                    if (a5.f(serviceConnection)) {
                        String obj = h5.toString();
                        StringBuilder sb = new StringBuilder(obj.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(obj);
                        throw new IllegalStateException(sb.toString());
                    }
                    a5.b(serviceConnection, serviceConnection, str);
                    int e5 = a5.e();
                    if (e5 == 1) {
                        serviceConnection.onServiceConnected(a5.i(), a5.h());
                    } else if (e5 == 2) {
                        connectionResult = a5.j(str, executor);
                    }
                    connectionResult = null;
                }
                if (a5.d()) {
                    return ConnectionResult.f12638f;
                }
                if (connectionResult == null) {
                    connectionResult = new ConnectionResult(-1);
                }
                return connectionResult;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0818d
    protected final void e(H h5, ServiceConnection serviceConnection, String str) {
        AbstractC2546k.m(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.f12804g;
        synchronized (hashMap) {
            try {
                A a5 = (A) hashMap.get(h5);
                if (a5 == null) {
                    String obj = h5.toString();
                    StringBuilder sb = new StringBuilder(obj.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(obj);
                    throw new IllegalStateException(sb.toString());
                }
                if (!a5.f(serviceConnection)) {
                    String obj2 = h5.toString();
                    StringBuilder sb2 = new StringBuilder(obj2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(obj2);
                    throw new IllegalStateException(sb2.toString());
                }
                a5.c(serviceConnection, str);
                if (a5.g()) {
                    this.f12806i.sendMessageDelayed(this.f12806i.obtainMessage(0, h5), this.f12809l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ HashMap f() {
        return this.f12804g;
    }

    final /* synthetic */ Context g() {
        return this.f12805h;
    }

    final /* synthetic */ Handler h() {
        return this.f12806i;
    }

    final /* synthetic */ G3.a i() {
        return this.f12808k;
    }

    final /* synthetic */ long j() {
        return this.f12810m;
    }
}
