package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class O3 implements com.google.android.gms.internal.play_billing.C0 {

    /* renamed from: a, reason: collision with root package name */
    final java.lang.ref.WeakReference f18483a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.J3 f18484b = new com.google.android.gms.internal.play_billing.N3(this);

    O3(com.google.android.gms.internal.play_billing.K3 k32) {
        this.f18483a = new java.lang.ref.WeakReference(k32);
    }

    @Override // com.google.android.gms.internal.play_billing.C0
    public final void b(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        this.f18484b.b(runnable, executor);
    }

    final boolean c(java.lang.Object obj) {
        return this.f18484b.e(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        com.google.android.gms.internal.play_billing.K3 k32 = (com.google.android.gms.internal.play_billing.K3) this.f18483a.get();
        boolean cancel = this.f18484b.cancel(z9);
        if (!cancel || k32 == null) {
            return cancel;
        }
        k32.a();
        return true;
    }

    final boolean d(java.lang.Throwable th) {
        com.google.android.gms.internal.play_billing.R1 r12 = new com.google.android.gms.internal.play_billing.R1(th);
        com.google.android.gms.internal.play_billing.D0 d02 = com.google.android.gms.internal.play_billing.J3.f18308f;
        com.google.android.gms.internal.play_billing.J3 j32 = this.f18484b;
        if (!d02.d(j32, null, r12)) {
            return false;
        }
        com.google.android.gms.internal.play_billing.J3.d(j32);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
        return this.f18484b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f18484b.f18310a instanceof com.google.android.gms.internal.play_billing.C1498c1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f18484b.isDone();
    }

    public final java.lang.String toString() {
        return this.f18484b.toString();
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long j9, java.util.concurrent.TimeUnit timeUnit) {
        return this.f18484b.get(j9, timeUnit);
    }
}
