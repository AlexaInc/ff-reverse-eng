package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v implements OnCanceledListener, OnFailureListener, OnSuccessListener, w {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f16846a;

    /* renamed from: b, reason: collision with root package name */
    private final SuccessContinuation f16847b;

    /* renamed from: c, reason: collision with root package name */
    private final C f16848c;

    public v(Executor executor, SuccessContinuation successContinuation, C c5) {
        this.f16846a = executor;
        this.f16847b = successContinuation;
        this.f16848c = c5;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(Task task) {
        this.f16846a.execute(new u(this, task));
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.f16848c.c();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.f16848c.a(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f16848c.b(obj);
    }
}
