package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: com.google.android.gms.internal.play_billing.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1231w0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final Future f15586a;

    /* renamed from: b, reason: collision with root package name */
    final InterfaceC1227v0 f15587b;

    RunnableC1231w0(Future future, InterfaceC1227v0 interfaceC1227v0) {
        this.f15586a = future;
        this.f15587b = interfaceC1227v0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable a5;
        boolean z5 = false;
        Future future = this.f15586a;
        if ((future instanceof J0) && (a5 = K0.a((J0) future)) != null) {
            this.f15587b.a(a5);
            return;
        }
        try {
            if (!future.isDone()) {
                throw new IllegalStateException(AbstractC1242z.a("Future was expected to be done: %s", future));
            }
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                } catch (Throwable th) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
            this.f15587b.c(obj);
        } catch (ExecutionException e5) {
            this.f15587b.a(e5.getCause());
        } catch (Throwable th2) {
            this.f15587b.a(th2);
        }
    }

    public final String toString() {
        C1214s a5 = AbstractC1222u.a(this);
        a5.a(this.f15587b);
        return a5.toString();
    }
}
