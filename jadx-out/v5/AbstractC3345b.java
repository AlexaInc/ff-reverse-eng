package v5;

/* renamed from: v5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3345b {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.Executor f31148a = new androidx.privacysandbox.ads.adservices.measurement.l();

    public static /* synthetic */ com.google.android.gms.tasks.Task a(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, java.util.concurrent.atomic.AtomicBoolean atomicBoolean, com.google.android.gms.tasks.C1787a c1787a, com.google.android.gms.tasks.Task task) {
        if (task.isSuccessful()) {
            taskCompletionSource.e(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.d(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            c1787a.a();
        }
        return com.google.android.gms.tasks.AbstractC1789c.f(null);
    }

    public static com.google.android.gms.tasks.Task b(com.google.android.gms.tasks.Task task, com.google.android.gms.tasks.Task task2) {
        final com.google.android.gms.tasks.C1787a c1787a = new com.google.android.gms.tasks.C1787a();
        final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource(c1787a.b());
        final java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        com.google.android.gms.tasks.Continuation continuation = new com.google.android.gms.tasks.Continuation() { // from class: v5.a
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task3) {
                return v5.AbstractC3345b.a(com.google.android.gms.tasks.TaskCompletionSource.this, atomicBoolean, c1787a, task3);
            }
        };
        java.util.concurrent.Executor executor = f31148a;
        task.continueWithTask(executor, continuation);
        task2.continueWithTask(executor, continuation);
        return taskCompletionSource.a();
    }
}
