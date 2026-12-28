package h4;

import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f19116a;

    /* renamed from: b, reason: collision with root package name */
    private final C1561m f19117b;

    public I(C1561m c1561m, TaskCompletionSource taskCompletionSource) {
        this.f19117b = c1561m;
        this.f19116a = taskCompletionSource;
    }

    public final void a(GoogleApi googleApi) {
        this.f19117b.a(googleApi).addOnCompleteListener(U0.a(), new OnCompleteListener() { // from class: h4.H
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                I.this.b(task);
            }
        });
    }

    final /* synthetic */ void b(Task task) {
        if (task.isSuccessful()) {
            this.f19116a.c(task.getResult());
            return;
        }
        TaskCompletionSource taskCompletionSource = this.f19116a;
        Exception exception = task.getException();
        F0.a(exception);
        taskCompletionSource.b(exception);
    }

    public final void c(Exception exc) {
        this.f19116a.b(exc);
    }
}
