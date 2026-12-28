package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class j implements com.google.android.gms.tasks.w {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f19900a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.Continuation f19901b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.C f19902c;

    public j(java.util.concurrent.Executor executor, com.google.android.gms.tasks.Continuation continuation, com.google.android.gms.tasks.C c9) {
        this.f19900a = executor;
        this.f19901b = continuation;
        this.f19902c = c9;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(com.google.android.gms.tasks.Task task) {
        this.f19900a.execute(new com.google.android.gms.tasks.i(this, task));
    }
}
