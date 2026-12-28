package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l implements OnCanceledListener, OnFailureListener, OnSuccessListener, w {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f16822a;

    /* renamed from: b, reason: collision with root package name */
    private final Continuation f16823b;

    /* renamed from: c, reason: collision with root package name */
    private final C f16824c;

    public l(Executor executor, Continuation continuation, C c5) {
        this.f16822a = executor;
        this.f16823b = continuation;
        this.f16824c = c5;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(Task task) {
        this.f16822a.execute(new k(this, task));
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.f16824c.c();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.f16824c.a(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f16824c.b(obj);
    }
}
