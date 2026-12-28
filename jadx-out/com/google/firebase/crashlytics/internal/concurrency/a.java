package com.google.firebase.crashlytics.internal.concurrency;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a implements java.util.concurrent.Executor {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ExecutorService f22132a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f22133b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.tasks.Task f22134c = com.google.android.gms.tasks.AbstractC1789c.f(null);

    a(java.util.concurrent.ExecutorService executorService) {
        this.f22132a = executorService;
    }

    public static /* synthetic */ com.google.android.gms.tasks.Task a(java.lang.Runnable runnable, com.google.android.gms.tasks.Task task) {
        runnable.run();
        return com.google.android.gms.tasks.AbstractC1789c.f(null);
    }

    public static /* synthetic */ com.google.android.gms.tasks.Task b(java.util.concurrent.Callable callable, com.google.android.gms.tasks.Task task) {
        return (com.google.android.gms.tasks.Task) callable.call();
    }

    public java.util.concurrent.ExecutorService c() {
        return this.f22132a;
    }

    public com.google.android.gms.tasks.Task e(final java.lang.Runnable runnable) {
        com.google.android.gms.tasks.Task continueWithTask;
        synchronized (this.f22133b) {
            continueWithTask = this.f22134c.continueWithTask(this.f22132a, new com.google.android.gms.tasks.Continuation() { // from class: v5.c
                @Override // com.google.android.gms.tasks.Continuation
                public final java.lang.Object then(com.google.android.gms.tasks.Task task) {
                    return com.google.firebase.crashlytics.internal.concurrency.a.a(runnable, task);
                }
            });
            this.f22134c = continueWithTask;
        }
        return continueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable runnable) {
        this.f22132a.execute(runnable);
    }

    public com.google.android.gms.tasks.Task f(final java.util.concurrent.Callable callable) {
        com.google.android.gms.tasks.Task continueWithTask;
        synchronized (this.f22133b) {
            continueWithTask = this.f22134c.continueWithTask(this.f22132a, new com.google.android.gms.tasks.Continuation() { // from class: v5.d
                @Override // com.google.android.gms.tasks.Continuation
                public final java.lang.Object then(com.google.android.gms.tasks.Task task) {
                    return com.google.firebase.crashlytics.internal.concurrency.a.b(callable, task);
                }
            });
            this.f22134c = continueWithTask;
        }
        return continueWithTask;
    }
}
