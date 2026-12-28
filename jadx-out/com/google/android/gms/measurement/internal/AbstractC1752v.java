package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.measurement.internal.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1752v {

    /* renamed from: d, reason: collision with root package name */
    private static volatile android.os.Handler f19703d;

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.InterfaceC1763w3 f19704a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Runnable f19705b;

    /* renamed from: c, reason: collision with root package name */
    private volatile long f19706c;

    AbstractC1752v(com.google.android.gms.measurement.internal.InterfaceC1763w3 interfaceC1763w3) {
        z3.AbstractC3519k.l(interfaceC1763w3);
        this.f19704a = interfaceC1763w3;
        this.f19705b = new com.google.android.gms.measurement.internal.RunnableC1745u(this, interfaceC1763w3);
    }

    private final android.os.Handler f() {
        android.os.Handler handler;
        if (f19703d != null) {
            return f19703d;
        }
        synchronized (com.google.android.gms.measurement.internal.AbstractC1752v.class) {
            try {
                if (f19703d == null) {
                    f19703d = new com.google.android.gms.internal.measurement.HandlerC1439u0(this.f19704a.c().getMainLooper());
                }
                handler = f19703d;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    final void b() {
        this.f19706c = 0L;
        f().removeCallbacks(this.f19705b);
    }

    public abstract void c();

    public final void d(long j9) {
        b();
        if (j9 >= 0) {
            com.google.android.gms.measurement.internal.InterfaceC1763w3 interfaceC1763w3 = this.f19704a;
            this.f19706c = interfaceC1763w3.d().a();
            if (f().postDelayed(this.f19705b, j9)) {
                return;
            }
            interfaceC1763w3.b().r().b("Failed to schedule delayed post. time", java.lang.Long.valueOf(j9));
        }
    }

    public final boolean e() {
        return this.f19706c != 0;
    }
}
