package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f4382a;

    j() {
        this.f4382a = null;
    }

    protected abstract void a();

    final com.google.android.gms.tasks.TaskCompletionSource b() {
        return this.f4382a;
    }

    public final void c(java.lang.Exception exc) {
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = this.f4382a;
        if (taskCompletionSource != null) {
            taskCompletionSource.d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (java.lang.Exception e9) {
            c(e9);
        }
    }

    public j(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f4382a = taskCompletionSource;
    }
}
