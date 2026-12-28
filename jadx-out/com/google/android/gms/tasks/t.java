package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class t implements com.google.android.gms.tasks.w {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f19924a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f19925b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.tasks.OnSuccessListener f19926c;

    public t(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnSuccessListener onSuccessListener) {
        this.f19924a = executor;
        this.f19926c = onSuccessListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f19925b) {
            this.f19926c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(com.google.android.gms.tasks.Task task) {
        if (task.isSuccessful()) {
            synchronized (this.f19925b) {
                try {
                    if (this.f19926c == null) {
                        return;
                    }
                    this.f19924a.execute(new com.google.android.gms.tasks.s(this, task));
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }
}
