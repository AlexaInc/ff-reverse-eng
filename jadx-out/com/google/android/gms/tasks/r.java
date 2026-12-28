package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class r implements com.google.android.gms.tasks.w {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f19919a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f19920b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.tasks.OnFailureListener f19921c;

    public r(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnFailureListener onFailureListener) {
        this.f19919a = executor;
        this.f19921c = onFailureListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f19920b) {
            this.f19921c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(com.google.android.gms.tasks.Task task) {
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        synchronized (this.f19920b) {
            try {
                if (this.f19921c == null) {
                    return;
                }
                this.f19919a.execute(new com.google.android.gms.tasks.q(this, task));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
