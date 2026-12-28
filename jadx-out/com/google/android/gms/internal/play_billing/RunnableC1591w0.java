package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1591w0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final java.util.concurrent.Future f18669a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.internal.play_billing.InterfaceC1587v0 f18670b;

    RunnableC1591w0(java.util.concurrent.Future future, com.google.android.gms.internal.play_billing.InterfaceC1587v0 interfaceC1587v0) {
        this.f18669a = future;
        this.f18670b = interfaceC1587v0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object obj;
        java.lang.Throwable a9;
        boolean z9 = false;
        java.util.concurrent.Future future = this.f18669a;
        if ((future instanceof com.google.android.gms.internal.play_billing.J0) && (a9 = com.google.android.gms.internal.play_billing.K0.a((com.google.android.gms.internal.play_billing.J0) future)) != null) {
            this.f18670b.a(a9);
            return;
        }
        try {
            if (!future.isDone()) {
                throw new java.lang.IllegalStateException(com.google.android.gms.internal.play_billing.AbstractC1602z.a("Future was expected to be done: %s", future));
            }
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z9 = true;
                } catch (java.lang.Throwable th) {
                    if (z9) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z9) {
                java.lang.Thread.currentThread().interrupt();
            }
            this.f18670b.c(obj);
        } catch (java.util.concurrent.ExecutionException e9) {
            this.f18670b.a(e9.getCause());
        } catch (java.lang.Throwable th2) {
            this.f18670b.a(th2);
        }
    }

    public final java.lang.String toString() {
        com.google.android.gms.internal.play_billing.C1574s a9 = com.google.android.gms.internal.play_billing.AbstractC1582u.a(this);
        a9.a(this.f18670b);
        return a9.toString();
    }
}
