package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class p implements com.google.android.gms.tasks.w {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f19914a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f19915b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.tasks.OnCompleteListener f19916c;

    public p(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnCompleteListener onCompleteListener) {
        this.f19914a = executor;
        this.f19916c = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f19915b) {
            this.f19916c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(com.google.android.gms.tasks.Task task) {
        synchronized (this.f19915b) {
            try {
                if (this.f19916c == null) {
                    return;
                }
                this.f19914a.execute(new com.google.android.gms.tasks.o(this, task));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
