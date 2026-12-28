package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class n implements com.google.android.gms.tasks.w {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f19909a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f19910b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.tasks.OnCanceledListener f19911c;

    public n(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnCanceledListener onCanceledListener) {
        this.f19909a = executor;
        this.f19911c = onCanceledListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f19910b) {
            this.f19911c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(com.google.android.gms.tasks.Task task) {
        if (task.isCanceled()) {
            synchronized (this.f19910b) {
                try {
                    if (this.f19911c == null) {
                        return;
                    }
                    this.f19909a.execute(new com.google.android.gms.tasks.m(this));
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }
}
