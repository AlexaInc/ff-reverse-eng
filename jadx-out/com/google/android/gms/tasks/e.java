package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class e implements com.google.android.gms.tasks.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.CountDownLatch f19888a = new java.util.concurrent.CountDownLatch(1);

    /* synthetic */ e(v4.AbstractC3343e abstractC3343e) {
    }

    public final void a() {
        this.f19888a.await();
    }

    public final boolean b(long j9, java.util.concurrent.TimeUnit timeUnit) {
        return this.f19888a.await(j9, timeUnit);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.f19888a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(java.lang.Exception exc) {
        this.f19888a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(java.lang.Object obj) {
        this.f19888a.countDown();
    }
}
