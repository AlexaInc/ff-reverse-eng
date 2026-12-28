package T4;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f2591a;

    j() {
        this.f2591a = null;
    }

    protected abstract void a();

    final TaskCompletionSource b() {
        return this.f2591a;
    }

    public final void c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f2591a;
        if (taskCompletionSource != null) {
            taskCompletionSource.d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e5) {
            c(e5);
        }
    }

    public j(TaskCompletionSource taskCompletionSource) {
        this.f2591a = taskCompletionSource;
    }
}
