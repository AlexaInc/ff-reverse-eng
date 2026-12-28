package m4;

import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: m4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractRunnableC2176e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f21879a;

    AbstractRunnableC2176e() {
        this.f21879a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f21879a;
        if (taskCompletionSource != null) {
            taskCompletionSource.d(exc);
        }
    }

    protected abstract void b();

    final TaskCompletionSource c() {
        return this.f21879a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e5) {
            a(e5);
        }
    }

    public AbstractRunnableC2176e(TaskCompletionSource taskCompletionSource) {
        this.f21879a = taskCompletionSource;
    }
}
