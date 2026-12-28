package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class l implements com.google.android.gms.tasks.OnCanceledListener, com.google.android.gms.tasks.OnFailureListener, com.google.android.gms.tasks.OnSuccessListener, com.google.android.gms.tasks.w {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f19905a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.Continuation f19906b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.C f19907c;

    public l(java.util.concurrent.Executor executor, com.google.android.gms.tasks.Continuation continuation, com.google.android.gms.tasks.C c9) {
        this.f19905a = executor;
        this.f19906b = continuation;
        this.f19907c = c9;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(com.google.android.gms.tasks.Task task) {
        this.f19905a.execute(new com.google.android.gms.tasks.k(this, task));
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.f19907c.c();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(java.lang.Exception exc) {
        this.f19907c.a(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(java.lang.Object obj) {
        this.f19907c.b(obj);
    }
}
