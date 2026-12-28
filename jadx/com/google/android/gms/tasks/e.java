package com.google.android.gms.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import v4.AbstractC2431e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    private final CountDownLatch f16805a = new CountDownLatch(1);

    /* synthetic */ e(AbstractC2431e abstractC2431e) {
    }

    public final void a() {
        this.f16805a.await();
    }

    public final boolean b(long j5, TimeUnit timeUnit) {
        return this.f16805a.await(j5, timeUnit);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.f16805a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.f16805a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f16805a.countDown();
    }
}
