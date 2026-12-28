package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class A0 implements com.google.android.gms.internal.play_billing.C0 {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.B0 f18221b = new com.google.android.gms.internal.play_billing.B0(com.google.android.gms.internal.play_billing.A0.class);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f18222a;

    A0(java.lang.Object obj) {
        this.f18222a = obj;
    }

    @Override // com.google.android.gms.internal.play_billing.C0
    public final void b(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.c(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (java.lang.Exception e9) {
            f18221b.a().logp(java.util.logging.Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + runnable.toString() + " with executor " + java.lang.String.valueOf(executor), (java.lang.Throwable) e9);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
        return this.f18222a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final java.lang.String toString() {
        java.lang.Object obj = this.f18222a;
        return super.toString() + "[status=SUCCESS, result=[" + obj.toString() + "]]";
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long j9, java.util.concurrent.TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f18222a;
    }
}
