package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC1079u0;
import z3.AbstractC2546k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.measurement.internal.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1392v {

    /* renamed from: d, reason: collision with root package name */
    private static volatile Handler f16620d;

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1403w3 f16621a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f16622b;

    /* renamed from: c, reason: collision with root package name */
    private volatile long f16623c;

    AbstractC1392v(InterfaceC1403w3 interfaceC1403w3) {
        AbstractC2546k.l(interfaceC1403w3);
        this.f16621a = interfaceC1403w3;
        this.f16622b = new RunnableC1385u(this, interfaceC1403w3);
    }

    private final Handler f() {
        Handler handler;
        if (f16620d != null) {
            return f16620d;
        }
        synchronized (AbstractC1392v.class) {
            try {
                if (f16620d == null) {
                    f16620d = new HandlerC1079u0(this.f16621a.c().getMainLooper());
                }
                handler = f16620d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    final void b() {
        this.f16623c = 0L;
        f().removeCallbacks(this.f16622b);
    }

    public abstract void c();

    public final void d(long j5) {
        b();
        if (j5 >= 0) {
            InterfaceC1403w3 interfaceC1403w3 = this.f16621a;
            this.f16623c = interfaceC1403w3.d().a();
            if (f().postDelayed(this.f16622b, j5)) {
                return;
            }
            interfaceC1403w3.b().r().b("Failed to schedule delayed post. time", Long.valueOf(j5));
        }
    }

    public final boolean e() {
        return this.f16623c != 0;
    }
}
