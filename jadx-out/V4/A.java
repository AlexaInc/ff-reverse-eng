package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class A implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f5070a;

    A() {
        this.f5070a = null;
    }

    public void a(java.lang.Exception exc) {
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = this.f5070a;
        if (taskCompletionSource != null) {
            taskCompletionSource.d(exc);
        }
    }

    protected abstract void b();

    final com.google.android.gms.tasks.TaskCompletionSource c() {
        return this.f5070a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (java.lang.Exception e9) {
            a(e9);
        }
    }

    public A(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f5070a = taskCompletionSource;
    }
}
