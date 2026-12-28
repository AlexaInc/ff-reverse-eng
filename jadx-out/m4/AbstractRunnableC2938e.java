package m4;

/* renamed from: m4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractRunnableC2938e implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f28797a;

    AbstractRunnableC2938e() {
        this.f28797a = null;
    }

    public void a(java.lang.Exception exc) {
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = this.f28797a;
        if (taskCompletionSource != null) {
            taskCompletionSource.d(exc);
        }
    }

    protected abstract void b();

    final com.google.android.gms.tasks.TaskCompletionSource c() {
        return this.f28797a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (java.lang.Exception e9) {
            a(e9);
        }
    }

    public AbstractRunnableC2938e(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f28797a = taskCompletionSource;
    }
}
