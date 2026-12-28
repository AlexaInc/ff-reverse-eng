package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O3 implements C0 {

    /* renamed from: a, reason: collision with root package name */
    final WeakReference f15400a;

    /* renamed from: b, reason: collision with root package name */
    private final J3 f15401b = new N3(this);

    O3(K3 k32) {
        this.f15400a = new WeakReference(k32);
    }

    @Override // com.google.android.gms.internal.play_billing.C0
    public final void b(Runnable runnable, Executor executor) {
        this.f15401b.b(runnable, executor);
    }

    final boolean c(Object obj) {
        return this.f15401b.e(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        K3 k32 = (K3) this.f15400a.get();
        boolean cancel = this.f15401b.cancel(z5);
        if (!cancel || k32 == null) {
            return cancel;
        }
        k32.a();
        return true;
    }

    final boolean d(Throwable th) {
        R1 r12 = new R1(th);
        D0 d02 = J3.f15225f;
        J3 j32 = this.f15401b;
        if (!d02.d(j32, null, r12)) {
            return false;
        }
        J3.d(j32);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f15401b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f15401b.f15227a instanceof C1138c1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f15401b.isDone();
    }

    public final String toString() {
        return this.f15401b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j5, TimeUnit timeUnit) {
        return this.f15401b.get(j5, timeUnit);
    }
}
