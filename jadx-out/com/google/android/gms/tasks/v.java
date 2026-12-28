package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class v implements com.google.android.gms.tasks.OnCanceledListener, com.google.android.gms.tasks.OnFailureListener, com.google.android.gms.tasks.OnSuccessListener, com.google.android.gms.tasks.w {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f19929a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.SuccessContinuation f19930b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.C f19931c;

    public v(java.util.concurrent.Executor executor, com.google.android.gms.tasks.SuccessContinuation successContinuation, com.google.android.gms.tasks.C c9) {
        this.f19929a = executor;
        this.f19930b = successContinuation;
        this.f19931c = c9;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(com.google.android.gms.tasks.Task task) {
        this.f19929a.execute(new com.google.android.gms.tasks.u(this, task));
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.f19931c.c();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(java.lang.Exception exc) {
        this.f19931c.a(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(java.lang.Object obj) {
        this.f19931c.b(obj);
    }
}
