package V4;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f2989a;

    A() {
        this.f2989a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f2989a;
        if (taskCompletionSource != null) {
            taskCompletionSource.d(exc);
        }
    }

    protected abstract void b();

    final TaskCompletionSource c() {
        return this.f2989a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e5) {
            a(e5);
        }
    }

    public A(TaskCompletionSource taskCompletionSource) {
        this.f2989a = taskCompletionSource;
    }
}
