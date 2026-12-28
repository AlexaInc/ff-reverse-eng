package U3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import z3.AbstractC2536a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B extends AbstractBinderC0343a {

    /* renamed from: g, reason: collision with root package name */
    private final TaskCompletionSource f2860g;

    B(TaskCompletionSource taskCompletionSource) {
        this.f2860g = taskCompletionSource;
    }

    @Override // U3.AbstractBinderC0343a, U3.e
    public final void B0(Status status, String str) {
        if (status.N2()) {
            this.f2860g.c(str);
            return;
        }
        TaskCompletionSource taskCompletionSource = this.f2860g;
        int i5 = c.f2862T;
        taskCompletionSource.b(AbstractC2536a.a(status));
    }
}
